.class public final LV/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lu2/m;

.field public final b:Landroid/os/Handler;

.field public c:Lb0/L;

.field public d:LU/d;

.field public e:I

.field public f:I

.field public g:F

.field public h:LV/h;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lb0/L;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, LV/e;->g:F

    .line 7
    .line 8
    new-instance v0, LV/d;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p1, v1}, LV/d;-><init>(Landroid/content/Context;I)V

    .line 12
    .line 13
    .line 14
    instance-of p1, v0, Ljava/io/Serializable;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    new-instance p1, Lu2/n;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Lu2/n;-><init>(Lu2/m;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Lu2/o;

    .line 25
    .line 26
    invoke-direct {p1, v0}, Lu2/o;-><init>(Lu2/m;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iput-object p1, p0, LV/e;->a:Lu2/m;

    .line 30
    .line 31
    iput-object p3, p0, LV/e;->c:Lb0/L;

    .line 32
    .line 33
    new-instance p1, Landroid/os/Handler;

    .line 34
    .line 35
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LV/e;->b:Landroid/os/Handler;

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    iput p1, p0, LV/e;->e:I

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget v0, p0, LV/e;->e:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, LV/e;->h:LV/h;

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, LV/e;->a:Lu2/m;

    .line 14
    .line 15
    invoke-interface {v0}, Lu2/m;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/media/AudioManager;

    .line 20
    .line 21
    iget-object v1, p0, LV/e;->h:LV/h;

    .line 22
    .line 23
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v3, 0x1a

    .line 26
    .line 27
    if-lt v2, v3, :cond_1

    .line 28
    .line 29
    iget-object v1, v1, LV/h;->f:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, LL2/l;->m(Ljava/lang/Object;)Landroid/media/AudioFocusRequest;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v0, v1}, LL2/l;->b(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)I

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    iget-object v1, v1, LV/h;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method public final b(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LV/e;->c:Lb0/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lb0/L;->r:LX/D;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, LX/D;->b()LX/C;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v0, v0, LX/D;->a:Landroid/os/Handler;

    .line 15
    .line 16
    const/16 v2, 0x21

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v0, v2, p1, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, v1, LX/C;->a:Landroid/os/Message;

    .line 24
    .line 25
    invoke-virtual {v1}, LX/C;->b()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final c(I)V
    .locals 1

    .line 1
    iget v0, p0, LV/e;->e:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iput p1, p0, LV/e;->e:I

    .line 7
    .line 8
    const/4 v0, 0x4

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    const p1, 0x3e4ccccd    # 0.2f

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 16
    .line 17
    :goto_0
    iget v0, p0, LV/e;->g:F

    .line 18
    .line 19
    cmpl-float v0, v0, p1

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    iput p1, p0, LV/e;->g:F

    .line 25
    .line 26
    iget-object p1, p0, LV/e;->c:Lb0/L;

    .line 27
    .line 28
    if-eqz p1, :cond_3

    .line 29
    .line 30
    iget-object p1, p1, Lb0/L;->r:LX/D;

    .line 31
    .line 32
    const/16 v0, 0x22

    .line 33
    .line 34
    invoke-virtual {p1, v0}, LX/D;->e(I)Z

    .line 35
    .line 36
    .line 37
    :cond_3
    :goto_1
    return-void
.end method

.method public final d(IZ)I
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p1, v1, :cond_9

    .line 4
    .line 5
    iget p1, p0, LV/e;->f:I

    .line 6
    .line 7
    if-ne p1, v1, :cond_9

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    const/4 v3, -0x1

    .line 11
    if-eqz p2, :cond_6

    .line 12
    .line 13
    iget p2, p0, LV/e;->e:I

    .line 14
    .line 15
    const/4 v4, 0x2

    .line 16
    if-ne p2, v4, :cond_0

    .line 17
    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :cond_0
    iget-object p2, p0, LV/e;->h:LV/h;

    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    if-nez p2, :cond_2

    .line 26
    .line 27
    new-instance p2, LV/f;

    .line 28
    .line 29
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    sget-object v5, LU/d;->c:LU/d;

    .line 33
    .line 34
    iput-object v5, p2, LV/f;->b:LU/d;

    .line 35
    .line 36
    iput p1, p2, LV/f;->a:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    new-instance p1, LV/f;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    iget v5, p2, LV/h;->a:I

    .line 45
    .line 46
    iput v5, p1, LV/f;->a:I

    .line 47
    .line 48
    iget-object v5, p2, LV/h;->d:LU/d;

    .line 49
    .line 50
    iput-object v5, p1, LV/f;->b:LU/d;

    .line 51
    .line 52
    iget-boolean p2, p2, LV/h;->e:Z

    .line 53
    .line 54
    iput-boolean p2, p1, LV/f;->c:Z

    .line 55
    .line 56
    move-object p2, p1

    .line 57
    :goto_0
    iget-object p1, p0, LV/e;->d:LU/d;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    iget v5, p1, LU/d;->a:I

    .line 62
    .line 63
    if-ne v5, v1, :cond_3

    .line 64
    .line 65
    move v0, v1

    .line 66
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iput-object p1, p2, LV/f;->b:LU/d;

    .line 70
    .line 71
    iput-boolean v0, p2, LV/f;->c:Z

    .line 72
    .line 73
    new-instance v7, LV/c;

    .line 74
    .line 75
    const/4 p1, 0x0

    .line 76
    invoke-direct {v7, p1, p0}, LV/c;-><init>(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v8, p0, LV/e;->b:Landroid/os/Handler;

    .line 80
    .line 81
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    new-instance v5, LV/h;

    .line 85
    .line 86
    iget v6, p2, LV/f;->a:I

    .line 87
    .line 88
    iget-object v9, p2, LV/f;->b:LU/d;

    .line 89
    .line 90
    iget-boolean v10, p2, LV/f;->c:Z

    .line 91
    .line 92
    invoke-direct/range {v5 .. v10}, LV/h;-><init>(ILandroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;LU/d;Z)V

    .line 93
    .line 94
    .line 95
    iput-object v5, p0, LV/e;->h:LV/h;

    .line 96
    .line 97
    :goto_1
    iget-object p1, p0, LV/e;->a:Lu2/m;

    .line 98
    .line 99
    invoke-interface {p1}, Lu2/m;->get()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Landroid/media/AudioManager;

    .line 104
    .line 105
    iget-object p2, p0, LV/e;->h:LV/h;

    .line 106
    .line 107
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 108
    .line 109
    const/16 v5, 0x1a

    .line 110
    .line 111
    if-lt v0, v5, :cond_4

    .line 112
    .line 113
    iget-object p2, p2, LV/h;->f:Ljava/lang/Object;

    .line 114
    .line 115
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    invoke-static {p2}, LL2/l;->m(Ljava/lang/Object;)Landroid/media/AudioFocusRequest;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-static {p1, p2}, LL2/l;->B(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    goto :goto_2

    .line 127
    :cond_4
    iget-object v0, p2, LV/h;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 128
    .line 129
    iget-object v5, p2, LV/h;->d:LU/d;

    .line 130
    .line 131
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    iget p2, p2, LV/h;->a:I

    .line 135
    .line 136
    invoke-virtual {p1, v0, v2, p2}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    :goto_2
    if-ne p1, v1, :cond_5

    .line 141
    .line 142
    invoke-virtual {p0, v4}, LV/e;->c(I)V

    .line 143
    .line 144
    .line 145
    return v1

    .line 146
    :cond_5
    invoke-virtual {p0, v1}, LV/e;->c(I)V

    .line 147
    .line 148
    .line 149
    return v3

    .line 150
    :cond_6
    iget p1, p0, LV/e;->e:I

    .line 151
    .line 152
    if-eq p1, v1, :cond_8

    .line 153
    .line 154
    if-eq p1, v2, :cond_7

    .line 155
    .line 156
    :goto_3
    return v1

    .line 157
    :cond_7
    return v0

    .line 158
    :cond_8
    return v3

    .line 159
    :cond_9
    invoke-virtual {p0}, LV/e;->a()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0}, LV/e;->c(I)V

    .line 163
    .line 164
    .line 165
    return v1
.end method
