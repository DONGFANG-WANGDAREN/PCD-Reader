.class public final synthetic LL2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/a;


# instance fields
.field public final synthetic k:LL2/f;

.field public final synthetic l:Lk/W0;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(LL2/f;Lk/W0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/a;->k:LL2/f;

    iput-object p2, p0, LL2/a;->l:Lk/W0;

    iput p3, p0, LL2/a;->m:I

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, LL2/a;->k:LL2/f;

    .line 2
    .line 3
    iget-object v1, v0, LL2/f;->a:Ljava/net/Socket;

    .line 4
    .line 5
    iget-object v2, p0, LL2/a;->l:Lk/W0;

    .line 6
    .line 7
    iget v3, p0, LL2/a;->m:I

    .line 8
    .line 9
    const/16 v4, 0x1000

    .line 10
    .line 11
    new-array v4, v4, [B

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    :try_start_0
    invoke-virtual {v1, v5}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {v5}, Ljava/lang/Thread;->isInterrupted()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-nez v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/net/Socket;->isClosed()Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-nez v5, :cond_0

    .line 32
    .line 33
    iget-object v5, v0, LL2/f;->b:Ljava/io/InputStream;

    .line 34
    .line 35
    invoke-virtual {v5, v4}, Ljava/io/InputStream;->read([B)I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    const/4 v6, -0x1

    .line 40
    if-eq v5, v6, :cond_0

    .line 41
    .line 42
    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    const-string v6, "copyOf(...)"

    .line 47
    .line 48
    invoke-static {v5, v6}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v6, v2, Lk/W0;->p:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v6, Landroid/os/Handler;

    .line 54
    .line 55
    new-instance v7, LL2/b;

    .line 56
    .line 57
    const/4 v8, 0x0

    .line 58
    invoke-direct {v7, v2, v3, v5, v8}, LL2/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v6, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    goto :goto_4

    .line 67
    :catch_0
    move-exception v0

    .line 68
    goto :goto_2

    .line 69
    :cond_0
    iget-object v0, v2, Lk/W0;->p:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v0, Landroid/os/Handler;

    .line 72
    .line 73
    new-instance v1, LL2/c;

    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    invoke-direct {v1, v3, v4, v2}, LL2/c;-><init>(IILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :goto_1
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_3

    .line 83
    :goto_2
    :try_start_1
    invoke-virtual {v1}, Ljava/net/Socket;->isClosed()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_1

    .line 88
    .line 89
    const-string v1, "CellularSocketHelper"

    .line 90
    .line 91
    new-instance v4, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v5, "\u6301\u7eed\u8bfb\u53d6\u5f02\u5e38: socketId="

    .line 97
    .line 98
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-static {v1, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 109
    .line 110
    .line 111
    iget-object v1, v2, Lk/W0;->p:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v1, Landroid/os/Handler;

    .line 114
    .line 115
    new-instance v4, LL2/b;

    .line 116
    .line 117
    const/4 v5, 0x1

    .line 118
    invoke-direct {v4, v2, v3, v0, v5}, LL2/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    .line 123
    .line 124
    :cond_1
    iget-object v0, v2, Lk/W0;->p:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v0, Landroid/os/Handler;

    .line 127
    .line 128
    new-instance v1, LL2/c;

    .line 129
    .line 130
    const/4 v4, 0x0

    .line 131
    invoke-direct {v1, v3, v4, v2}, LL2/c;-><init>(IILjava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :goto_3
    sget-object v0, Lw3/h;->a:Lw3/h;

    .line 136
    .line 137
    return-object v0

    .line 138
    :goto_4
    iget-object v1, v2, Lk/W0;->p:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v1, Landroid/os/Handler;

    .line 141
    .line 142
    new-instance v4, LL2/c;

    .line 143
    .line 144
    const/4 v5, 0x0

    .line 145
    invoke-direct {v4, v3, v5, v2}, LL2/c;-><init>(IILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 149
    .line 150
    .line 151
    throw v0
.end method
