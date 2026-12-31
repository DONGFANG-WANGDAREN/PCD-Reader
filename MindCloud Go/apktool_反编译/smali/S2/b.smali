.class public final synthetic LS2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LS2/e;Lkotlin/jvm/functions/Function1;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LS2/b;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS2/b;->m:Ljava/lang/Object;

    iput-object p2, p0, LS2/b;->n:Ljava/lang/Object;

    iput-boolean p3, p0, LS2/b;->l:Z

    return-void
.end method

.method public synthetic constructor <init>(Lu3/K;ZLandroid/webkit/ValueCallback;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LS2/b;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS2/b;->m:Ljava/lang/Object;

    iput-boolean p2, p0, LS2/b;->l:Z

    iput-object p3, p0, LS2/b;->n:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LS2/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS2/b;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lu3/K;

    .line 9
    .line 10
    iget-object v1, p0, LS2/b;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroid/webkit/ValueCallback;

    .line 13
    .line 14
    check-cast p1, Lu3/F;

    .line 15
    .line 16
    iget-boolean v2, p1, Lu3/F;->d:Z

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iget-object v0, v0, Lu3/K;->b:Lu3/i;

    .line 21
    .line 22
    iget-object v0, v0, Lu3/i;->a:LQ2/b;

    .line 23
    .line 24
    iget-object p1, p1, Lu3/F;->c:Ljava/lang/Throwable;

    .line 25
    .line 26
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, LQ2/b;->e(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget-object p1, p1, Lu3/F;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Ljava/util/List;

    .line 39
    .line 40
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    iget-boolean v0, p0, LS2/b;->l:Z

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    new-array v0, v0, [Landroid/net/Uri;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-ge v2, v3, :cond_1

    .line 59
    .line 60
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    aput-object v3, v0, v2

    .line 71
    .line 72
    add-int/lit8 v2, v2, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-interface {v1, v0}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    :goto_1
    const/4 p1, 0x0

    .line 79
    return-object p1

    .line 80
    :pswitch_0
    iget-object v0, p0, LS2/b;->m:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, LS2/e;

    .line 83
    .line 84
    iget-object v1, p0, LS2/b;->n:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 87
    .line 88
    check-cast p1, [I

    .line 89
    .line 90
    const-string v2, "grantArray"

    .line 91
    .line 92
    invoke-static {p1, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, v0, LS2/e;->k:Ljava/lang/String;

    .line 96
    .line 97
    new-instance v2, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    const-string v3, "permissionResultCallback: args("

    .line 100
    .line 101
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const/16 v3, 0x29

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-static {v0, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    array-length v0, p1

    .line 120
    const/4 v2, 0x0

    .line 121
    move v3, v2

    .line 122
    :goto_2
    if-ge v3, v0, :cond_6

    .line 123
    .line 124
    aget v4, p1, v3

    .line 125
    .line 126
    if-nez v4, :cond_3

    .line 127
    .line 128
    add-int/lit8 v3, v3, 0x1

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_3
    iget-boolean v0, p0, LS2/b;->l:Z

    .line 132
    .line 133
    if-eqz v0, :cond_5

    .line 134
    .line 135
    array-length v0, p1

    .line 136
    if-eqz v0, :cond_4

    .line 137
    .line 138
    aget p1, p1, v2

    .line 139
    .line 140
    if-nez p1, :cond_5

    .line 141
    .line 142
    sget-object p1, LS2/c;->l:LS2/c;

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_4
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 146
    .line 147
    const-string v0, "Array is empty."

    .line 148
    .line 149
    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p1

    .line 153
    :cond_5
    sget-object p1, LS2/c;->m:LS2/c;

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_6
    sget-object p1, LS2/c;->k:LS2/c;

    .line 157
    .line 158
    :goto_3
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 162
    .line 163
    return-object p1

    .line 164
    nop

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
