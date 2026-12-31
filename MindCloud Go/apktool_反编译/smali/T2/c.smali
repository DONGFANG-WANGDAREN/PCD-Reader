.class public final LT2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:LT2/d;

.field public final synthetic n:LT2/d;


# direct methods
.method public constructor <init>(LT2/d;IZLT2/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT2/c;->n:LT2/d;

    .line 5
    .line 6
    iput p2, p0, LT2/c;->k:I

    .line 7
    .line 8
    iput-boolean p3, p0, LT2/c;->l:Z

    .line 9
    .line 10
    iput-object p4, p0, LT2/c;->m:LT2/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    const-class v0, LT2/c;

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    :try_start_0
    new-instance v3, Ljava/io/BufferedReader;

    .line 10
    .line 11
    new-instance v4, Ljava/io/FileReader;

    .line 12
    .line 13
    const-string v5, "/proc/net/arp"

    .line 14
    .line 15
    invoke-direct {v4, v5}, Ljava/io/FileReader;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    .line 20
    .line 21
    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    const-string v4, " +"

    .line 28
    .line 29
    invoke-virtual {v2, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    array-length v4, v2

    .line 36
    const/4 v5, 0x4

    .line 37
    if-lt v4, v5, :cond_0

    .line 38
    .line 39
    const/4 v4, 0x3

    .line 40
    aget-object v5, v2, v4

    .line 41
    .line 42
    const-string v6, "..:..:..:..:..:.."

    .line 43
    .line 44
    invoke-virtual {v5, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_0

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    aget-object v6, v2, v5

    .line 52
    .line 53
    invoke-static {v6}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    iget v7, p0, LT2/c;->k:I

    .line 58
    .line 59
    invoke-virtual {v6, v7}, Ljava/net/InetAddress;->isReachable(I)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    iget-boolean v7, p0, LT2/c;->l:Z

    .line 64
    .line 65
    if-eqz v7, :cond_1

    .line 66
    .line 67
    if-eqz v6, :cond_0

    .line 68
    .line 69
    :cond_1
    new-instance v7, LT2/a;

    .line 70
    .line 71
    aget-object v5, v2, v5

    .line 72
    .line 73
    aget-object v4, v2, v4

    .line 74
    .line 75
    const/4 v8, 0x5

    .line 76
    aget-object v2, v2, v8

    .line 77
    .line 78
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object v5, v7, LT2/a;->a:Ljava/lang/String;

    .line 82
    .line 83
    iput-object v4, v7, LT2/a;->b:Ljava/lang/String;

    .line 84
    .line 85
    iput-object v2, v7, LT2/a;->c:Ljava/lang/String;

    .line 86
    .line 87
    iput-boolean v6, v7, LT2/a;->d:Z

    .line 88
    .line 89
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :catchall_0
    move-exception v1

    .line 94
    move-object v2, v3

    .line 95
    goto :goto_4

    .line 96
    :catch_0
    move-exception v2

    .line 97
    goto :goto_2

    .line 98
    :cond_2
    :goto_1
    :try_start_2
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :catch_1
    move-exception v2

    .line 103
    invoke-virtual {v0}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :catchall_1
    move-exception v1

    .line 116
    goto :goto_4

    .line 117
    :catch_2
    move-exception v3

    .line 118
    move-object v9, v3

    .line 119
    move-object v3, v2

    .line 120
    move-object v2, v9

    .line 121
    :goto_2
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-static {v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :goto_3
    new-instance v0, Landroid/os/Handler;

    .line 134
    .line 135
    iget-object v2, p0, LT2/c;->n:LT2/d;

    .line 136
    .line 137
    iget-object v2, v2, LT2/d;->m:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v2, Landroid/content/Context;

    .line 140
    .line 141
    invoke-virtual {v2}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 146
    .line 147
    .line 148
    new-instance v2, LB/a;

    .line 149
    .line 150
    const/4 v3, 0x6

    .line 151
    const/4 v4, 0x0

    .line 152
    invoke-direct {v2, p0, v1, v3, v4}, LB/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :goto_4
    :try_start_4
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 160
    .line 161
    .line 162
    goto :goto_5

    .line 163
    :catch_3
    move-exception v2

    .line 164
    invoke-virtual {v0}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 173
    .line 174
    .line 175
    :goto_5
    throw v1
.end method
