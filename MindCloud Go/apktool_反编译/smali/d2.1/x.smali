.class public final Ld2/x;
.super Ld2/q;
.source "SourceFile"


# instance fields
.field public final b:Lt2/d;

.field public final synthetic c:I

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILt2/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ld2/q;-><init>(I)V

    iput-object p2, p0, Ld2/x;->b:Lt2/d;

    return-void
.end method

.method public constructor <init>(Ld2/g;Lt2/d;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ld2/x;->c:I

    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0, p2}, Ld2/x;-><init>(ILt2/d;)V

    iput-object p1, p0, Ld2/x;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ld2/u;Lt2/d;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ld2/x;->c:I

    const/4 v0, 0x3

    .line 3
    invoke-direct {p0, v0, p2}, Ld2/x;-><init>(ILt2/d;)V

    iput-object p1, p0, Ld2/x;->d:Ljava/lang/Object;

    return-void
.end method

.method private final bridge synthetic i(Ld2/j;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method private final bridge synthetic j(Ld2/j;Z)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final a(Ld2/m;)Z
    .locals 1

    .line 1
    iget v0, p0, Ld2/x;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Ld2/m;->g:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v0, p0, Ld2/x;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ld2/g;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ld2/u;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    return p1

    .line 24
    :pswitch_0
    iget-object p1, p0, Ld2/x;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Ld2/u;

    .line 27
    .line 28
    iget-object p1, p1, Ld2/u;->a:Ld2/j;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ld2/m;)[Lb2/c;
    .locals 1

    .line 1
    iget v0, p0, Ld2/x;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Ld2/m;->g:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v0, p0, Ld2/x;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ld2/g;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ld2/u;

    .line 17
    .line 18
    :goto_0
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :pswitch_0
    iget-object p1, p0, Ld2/x;->d:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Ld2/u;

    .line 23
    .line 24
    iget-object p1, p1, Ld2/u;->a:Ld2/j;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Lcom/google/android/gms/common/api/Status;)V
    .locals 1

    .line 1
    new-instance v0, Lc2/d;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lc2/d;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ld2/x;->b:Lt2/d;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lt2/d;->b(Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final d(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld2/x;->b:Lt2/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lt2/d;->b(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(Ld2/m;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ld2/x;->h(Ld2/m;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p1

    .line 6
    iget-object v0, p0, Ld2/x;->b:Lt2/d;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lt2/d;->b(Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_1
    move-exception p1

    .line 13
    invoke-static {p1}, Ld2/q;->g(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Ld2/x;->c(Lcom/google/android/gms/common/api/Status;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_2
    move-exception p1

    .line 22
    invoke-static {p1}, Ld2/q;->g(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Ld2/x;->c(Lcom/google/android/gms/common/api/Status;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public final bridge synthetic f(Ld2/j;Z)V
    .locals 0

    .line 1
    iget p1, p0, Ld2/x;->c:I

    return-void
.end method

.method public final h(Ld2/m;)V
    .locals 3

    .line 1
    iget v0, p0, Ld2/x;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Ld2/m;->g:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v1, p0, Ld2/x;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Ld2/g;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ld2/u;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p1, p1, Ld2/m;->c:Lc2/c;

    .line 21
    .line 22
    iget-object v1, p0, Ld2/x;->b:Lt2/d;

    .line 23
    .line 24
    iget-object v2, v0, Ld2/u;->b:La3/b;

    .line 25
    .line 26
    iget-object v2, v2, La3/b;->l:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Lb0/f0;

    .line 29
    .line 30
    iget-object v2, v2, Lb0/f0;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, Lh0/f;

    .line 33
    .line 34
    invoke-virtual {v2, p1, v1}, Lh0/f;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, v0, Ld2/u;->a:Ld2/j;

    .line 38
    .line 39
    iget-object p1, p1, Ld2/j;->l:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, LO/f;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    iput-object v0, p1, LO/f;->b:Ljava/lang/Object;

    .line 45
    .line 46
    iput-object v0, p1, LO/f;->c:Ljava/lang/Object;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object p1, p0, Ld2/x;->b:Lt2/d;

    .line 50
    .line 51
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 52
    .line 53
    iget-object p1, p1, Lt2/d;->a:Lt2/i;

    .line 54
    .line 55
    iget-object v1, p1, Lt2/i;->a:Ljava/lang/Object;

    .line 56
    .line 57
    monitor-enter v1

    .line 58
    :try_start_0
    iget-boolean v2, p1, Lt2/i;->c:Z

    .line 59
    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    monitor-exit v1

    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    const/4 v2, 0x1

    .line 67
    iput-boolean v2, p1, Lt2/i;->c:Z

    .line 68
    .line 69
    iput-object v0, p1, Lt2/i;->e:Ljava/lang/Object;

    .line 70
    .line 71
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    iget-object v0, p1, Lt2/i;->b:Lh0/f;

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Lh0/f;->g(Lt2/i;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void

    .line 78
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    throw p1

    .line 80
    :pswitch_0
    iget-object v0, p0, Ld2/x;->d:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Ld2/u;

    .line 83
    .line 84
    iget-object v0, v0, Ld2/u;->a:Ld2/j;

    .line 85
    .line 86
    iget-object v1, p1, Ld2/m;->c:Lc2/c;

    .line 87
    .line 88
    iget-object v2, p0, Ld2/x;->b:Lt2/d;

    .line 89
    .line 90
    iget-object v0, v0, Ld2/j;->m:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, Lb0/f0;

    .line 93
    .line 94
    iget-object v0, v0, Lb0/f0;->b:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, Ln0/n;

    .line 97
    .line 98
    invoke-virtual {v0, v1, v2}, Ln0/n;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Ld2/x;->d:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Ld2/u;

    .line 104
    .line 105
    iget-object v0, v0, Ld2/u;->a:Ld2/j;

    .line 106
    .line 107
    iget-object v0, v0, Ld2/j;->l:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v0, LO/f;

    .line 110
    .line 111
    iget-object v0, v0, LO/f;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Ld2/g;

    .line 114
    .line 115
    if-eqz v0, :cond_2

    .line 116
    .line 117
    iget-object p1, p1, Ld2/m;->g:Ljava/util/HashMap;

    .line 118
    .line 119
    iget-object v1, p0, Ld2/x;->d:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v1, Ld2/u;

    .line 122
    .line 123
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    :cond_2
    return-void

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
