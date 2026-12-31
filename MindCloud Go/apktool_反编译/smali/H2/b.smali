.class public final LH2/b;
.super Ld4/a;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final c:[I


# direct methods
.method public constructor <init>(I)V
    .locals 4

    .line 1
    iput p1, p0, LH2/b;->b:I

    .line 2
    .line 3
    const v0, 0xbb80

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x1f40

    .line 7
    .line 8
    packed-switch p1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    const/16 p1, 0x8

    .line 15
    .line 16
    new-array p1, p1, [I

    .line 17
    .line 18
    fill-array-data p1, :array_0

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LH2/b;->c:[I

    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    const/16 p1, 0x3e80

    .line 28
    .line 29
    const/16 v2, 0x5dc0

    .line 30
    .line 31
    const/16 v3, 0x2ee0

    .line 32
    .line 33
    filled-new-array {v1, v3, p1, v2, v0}, [I

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, LH2/b;->c:[I

    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    const/16 p1, 0x5622

    .line 44
    .line 45
    const v2, 0xac44

    .line 46
    .line 47
    .line 48
    const/16 v3, 0x2b11

    .line 49
    .line 50
    filled-new-array {v1, v3, p1, v2, v0}, [I

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, LH2/b;->c:[I

    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 58
    .line 59
    .line 60
    const/16 p1, 0x9

    .line 61
    .line 62
    new-array p1, p1, [I

    .line 63
    .line 64
    fill-array-data p1, :array_1

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, LH2/b;->c:[I

    .line 68
    .line 69
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    :array_0
    .array-data 4
        0x128e
        0x141e
        0x170c
        0x1a2c
        0x1ce8
        0x1f0e
        0x27d8
        0x2fa8
    .end array-data

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    :array_1
    .array-data 4
        0x19c8
        0x2292
        0x316a
        0x37aa
        0x3dea
        0x474a
        0x4d8a
        0x5a0a
        0x5d2a
    .end array-data
.end method


# virtual methods
.method public final i(Landroid/media/MediaFormat;Ljava/lang/String;)LF2/c;
    .locals 2

    .line 1
    iget v0, p0, LH2/b;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "mediaFormat"

    .line 7
    .line 8
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v0, 0x1d

    .line 16
    .line 17
    if-lt p1, v0, :cond_0

    .line 18
    .line 19
    new-instance p1, LF2/d;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    const/4 v1, 0x4

    .line 23
    invoke-direct {p1, v1, p2, v0}, LF2/d;-><init>(ILjava/lang/String;Z)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalAccessException;

    .line 28
    .line 29
    const-string p2, "Opus requires min API version: 29"

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalAccessException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    const-string p2, "Path not provided. Stream is not supported."

    .line 38
    .line 39
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :pswitch_0
    const-string v0, "mediaFormat"

    .line 44
    .line 45
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    if-eqz p2, :cond_2

    .line 49
    .line 50
    new-instance p1, LF2/b;

    .line 51
    .line 52
    invoke-direct {p1, p2}, LF2/b;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 57
    .line 58
    const-string p2, "Path not provided. Stream is not supported."

    .line 59
    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :pswitch_1
    const-string v0, "mediaFormat"

    .line 65
    .line 66
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    if-eqz p2, :cond_4

    .line 70
    .line 71
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 72
    .line 73
    const/16 v0, 0x1a

    .line 74
    .line 75
    if-lt p1, v0, :cond_3

    .line 76
    .line 77
    new-instance p1, LF2/d;

    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    const/4 v1, 0x2

    .line 81
    invoke-direct {p1, v1, p2, v0}, LF2/d;-><init>(ILjava/lang/String;Z)V

    .line 82
    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_3
    new-instance p1, Ljava/lang/IllegalAccessException;

    .line 86
    .line 87
    const-string p2, "AmrWb requires min API version: 26"

    .line 88
    .line 89
    invoke-direct {p1, p2}, Ljava/lang/IllegalAccessException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 94
    .line 95
    const-string p2, "Path not provided. Stream is not supported."

    .line 96
    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :pswitch_2
    const-string v0, "mediaFormat"

    .line 102
    .line 103
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    if-eqz p2, :cond_6

    .line 107
    .line 108
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 109
    .line 110
    const/16 v0, 0x1a

    .line 111
    .line 112
    if-lt p1, v0, :cond_5

    .line 113
    .line 114
    new-instance p1, LF2/d;

    .line 115
    .line 116
    const/4 v0, 0x0

    .line 117
    const/4 v1, 0x2

    .line 118
    invoke-direct {p1, v1, p2, v0}, LF2/d;-><init>(ILjava/lang/String;Z)V

    .line 119
    .line 120
    .line 121
    return-object p1

    .line 122
    :cond_5
    new-instance p1, Ljava/lang/IllegalAccessException;

    .line 123
    .line 124
    const-string p2, "AmrNb requires min API version: 26"

    .line 125
    .line 126
    invoke-direct {p1, p2}, Ljava/lang/IllegalAccessException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p1

    .line 130
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 131
    .line 132
    const-string p2, "Path not provided. Stream is not supported."

    .line 133
    .line 134
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw p1

    .line 138
    nop

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final x(LI2/c;)Landroid/media/MediaFormat;
    .locals 3

    .line 1
    iget v0, p0, LH2/b;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/media/MediaFormat;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/media/MediaFormat;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "mime"

    .line 12
    .line 13
    const-string v2, "audio/opus"

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LH2/b;->c:[I

    .line 19
    .line 20
    iget v2, p1, LI2/c;->c:I

    .line 21
    .line 22
    invoke-static {v1, v2}, LV/i;->w([II)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const-string v2, "sample-rate"

    .line 27
    .line 28
    invoke-virtual {v0, v2, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    const-string v1, "channel-count"

    .line 32
    .line 33
    iget v2, p1, LI2/c;->d:I

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    const-string v1, "bitrate"

    .line 39
    .line 40
    iget p1, p1, LI2/c;->b:I

    .line 41
    .line 42
    invoke-virtual {v0, v1, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    return-object v0

    .line 46
    :pswitch_0
    new-instance v0, Landroid/media/MediaFormat;

    .line 47
    .line 48
    invoke-direct {v0}, Landroid/media/MediaFormat;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v1, "mime"

    .line 52
    .line 53
    const-string v2, "audio/flac"

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, LH2/b;->c:[I

    .line 59
    .line 60
    iget v2, p1, LI2/c;->c:I

    .line 61
    .line 62
    invoke-static {v1, v2}, LV/i;->w([II)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    const-string v2, "sample-rate"

    .line 67
    .line 68
    invoke-virtual {v0, v2, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    const-string v1, "channel-count"

    .line 72
    .line 73
    iget p1, p1, LI2/c;->d:I

    .line 74
    .line 75
    invoke-virtual {v0, v1, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    const-string p1, "bitrate"

    .line 79
    .line 80
    const/4 v1, 0x0

    .line 81
    invoke-virtual {v0, p1, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 82
    .line 83
    .line 84
    const-string p1, "flac-compression-level"

    .line 85
    .line 86
    const/16 v1, 0x8

    .line 87
    .line 88
    invoke-virtual {v0, p1, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 89
    .line 90
    .line 91
    return-object v0

    .line 92
    :pswitch_1
    new-instance v0, Landroid/media/MediaFormat;

    .line 93
    .line 94
    invoke-direct {v0}, Landroid/media/MediaFormat;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v1, "mime"

    .line 98
    .line 99
    const-string v2, "audio/amr-wb"

    .line 100
    .line 101
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const-string v1, "sample-rate"

    .line 105
    .line 106
    const/16 v2, 0x3e80

    .line 107
    .line 108
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    const-string v1, "channel-count"

    .line 112
    .line 113
    const/4 v2, 0x1

    .line 114
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    iget-object v1, p0, LH2/b;->c:[I

    .line 118
    .line 119
    iget p1, p1, LI2/c;->b:I

    .line 120
    .line 121
    invoke-static {v1, p1}, LV/i;->w([II)I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    const-string v1, "bitrate"

    .line 126
    .line 127
    invoke-virtual {v0, v1, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    return-object v0

    .line 131
    :pswitch_2
    new-instance v0, Landroid/media/MediaFormat;

    .line 132
    .line 133
    invoke-direct {v0}, Landroid/media/MediaFormat;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v1, "mime"

    .line 137
    .line 138
    const-string v2, "audio/3gpp"

    .line 139
    .line 140
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    const-string v1, "sample-rate"

    .line 144
    .line 145
    const/16 v2, 0x1f40

    .line 146
    .line 147
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 148
    .line 149
    .line 150
    const-string v1, "channel-count"

    .line 151
    .line 152
    const/4 v2, 0x1

    .line 153
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 154
    .line 155
    .line 156
    iget-object v1, p0, LH2/b;->c:[I

    .line 157
    .line 158
    iget p1, p1, LI2/c;->b:I

    .line 159
    .line 160
    invoke-static {v1, p1}, LV/i;->w([II)I

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    const-string v1, "bitrate"

    .line 165
    .line 166
    invoke-virtual {v0, v1, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 167
    .line 168
    .line 169
    return-object v0

    .line 170
    nop

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final y()Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, LH2/b;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "audio/opus"

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    const-string v0, "audio/flac"

    .line 10
    .line 11
    return-object v0

    .line 12
    :pswitch_1
    const-string v0, "audio/amr-wb"

    .line 13
    .line 14
    return-object v0

    .line 15
    :pswitch_2
    const-string v0, "audio/3gpp"

    .line 16
    .line 17
    return-object v0

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
