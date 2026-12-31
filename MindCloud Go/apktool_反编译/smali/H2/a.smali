.class public final LH2/a;
.super Ld4/a;
.source "SourceFile"


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LH2/a;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public T(LI2/c;)Z
    .locals 1

    .line 1
    iget v0, p0, LH2/a;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Ld4/a;->T(LI2/c;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :pswitch_1
    iget-object p1, p1, LI2/c;->r:LI2/a;

    .line 14
    .line 15
    sget-object v0, LI2/a;->m:LI2/a;

    .line 16
    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    return p1

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final i(Landroid/media/MediaFormat;Ljava/lang/String;)LF2/c;
    .locals 3

    .line 1
    iget v0, p0, LH2/a;->b:I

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
    if-eqz p2, :cond_0

    .line 12
    .line 13
    new-instance v0, LF2/f;

    .line 14
    .line 15
    const-string v1, "x-frame-size-in-bytes"

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-direct {v0, p2, p1}, LF2/f;-><init>(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    const-string p2, "Path not provided. Stream is not supported."

    .line 28
    .line 29
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :pswitch_0
    const-string v0, "mediaFormat"

    .line 34
    .line 35
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, LF2/e;

    .line 39
    .line 40
    invoke-direct {p1, p2}, LF2/e;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object p1

    .line 44
    :pswitch_1
    const-string v0, "mediaFormat"

    .line 45
    .line 46
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    if-nez p2, :cond_2

    .line 50
    .line 51
    const-string p2, "aac-profile"

    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    const/4 v0, 0x2

    .line 58
    if-ne p2, v0, :cond_1

    .line 59
    .line 60
    new-instance v0, LF2/a;

    .line 61
    .line 62
    const-string v1, "sample-rate"

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const-string v2, "channel-count"

    .line 69
    .line 70
    invoke-virtual {p1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    invoke-direct {v0, v1, p1, p2}, LF2/a;-><init>(III)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 79
    .line 80
    const-string p2, "Stream is not supported."

    .line 81
    .line 82
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p1

    .line 86
    :cond_2
    new-instance v0, LF2/d;

    .line 87
    .line 88
    const/4 p1, 0x1

    .line 89
    const/4 v1, 0x0

    .line 90
    invoke-direct {v0, v1, p2, p1}, LF2/d;-><init>(ILjava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    :goto_0
    return-object v0

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final x(LI2/c;)Landroid/media/MediaFormat;
    .locals 4

    .line 1
    iget v0, p0, LH2/a;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p1, LI2/c;->d:I

    .line 7
    .line 8
    mul-int/lit8 v0, v0, 0x10

    .line 9
    .line 10
    div-int/lit8 v0, v0, 0x8

    .line 11
    .line 12
    new-instance v1, Landroid/media/MediaFormat;

    .line 13
    .line 14
    invoke-direct {v1}, Landroid/media/MediaFormat;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "mime"

    .line 18
    .line 19
    const-string v3, "audio/raw"

    .line 20
    .line 21
    invoke-virtual {v1, v2, v3}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v2, "sample-rate"

    .line 25
    .line 26
    iget v3, p1, LI2/c;->c:I

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    const-string v2, "channel-count"

    .line 32
    .line 33
    iget p1, p1, LI2/c;->d:I

    .line 34
    .line 35
    invoke-virtual {v1, v2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    const-string p1, "x-frame-size-in-bytes"

    .line 39
    .line 40
    invoke-virtual {v1, p1, v0}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    return-object v1

    .line 44
    :pswitch_0
    iget v0, p1, LI2/c;->d:I

    .line 45
    .line 46
    mul-int/lit8 v0, v0, 0x10

    .line 47
    .line 48
    div-int/lit8 v0, v0, 0x8

    .line 49
    .line 50
    new-instance v1, Landroid/media/MediaFormat;

    .line 51
    .line 52
    invoke-direct {v1}, Landroid/media/MediaFormat;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v2, "mime"

    .line 56
    .line 57
    const-string v3, "audio/raw"

    .line 58
    .line 59
    invoke-virtual {v1, v2, v3}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string v2, "sample-rate"

    .line 63
    .line 64
    iget v3, p1, LI2/c;->c:I

    .line 65
    .line 66
    invoke-virtual {v1, v2, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    const-string v2, "channel-count"

    .line 70
    .line 71
    iget p1, p1, LI2/c;->d:I

    .line 72
    .line 73
    invoke-virtual {v1, v2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    const-string p1, "x-frame-size-in-bytes"

    .line 77
    .line 78
    invoke-virtual {v1, p1, v0}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    return-object v1

    .line 82
    :pswitch_1
    new-instance v0, Landroid/media/MediaFormat;

    .line 83
    .line 84
    invoke-direct {v0}, Landroid/media/MediaFormat;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v1, "mime"

    .line 88
    .line 89
    const-string v2, "audio/mp4a-latm"

    .line 90
    .line 91
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string v1, "sample-rate"

    .line 95
    .line 96
    iget v2, p1, LI2/c;->c:I

    .line 97
    .line 98
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    const-string v1, "channel-count"

    .line 102
    .line 103
    iget v2, p1, LI2/c;->d:I

    .line 104
    .line 105
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    const-string v1, "bitrate"

    .line 109
    .line 110
    iget v2, p1, LI2/c;->b:I

    .line 111
    .line 112
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p1, LI2/c;->r:LI2/a;

    .line 116
    .line 117
    sget-object v1, LI2/a;->m:LI2/a;

    .line 118
    .line 119
    const-string v2, "aac-profile"

    .line 120
    .line 121
    if-ne p1, v1, :cond_0

    .line 122
    .line 123
    const/4 p1, 0x2

    .line 124
    invoke-virtual {v0, v2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_0
    sget-object v1, LI2/a;->n:LI2/a;

    .line 129
    .line 130
    if-ne p1, v1, :cond_1

    .line 131
    .line 132
    const/16 p1, 0x27

    .line 133
    .line 134
    invoke-virtual {v0, v2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_1
    sget-object v1, LI2/a;->o:LI2/a;

    .line 139
    .line 140
    if-ne p1, v1, :cond_2

    .line 141
    .line 142
    const/4 p1, 0x5

    .line 143
    invoke-virtual {v0, v2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 144
    .line 145
    .line 146
    :cond_2
    :goto_0
    return-object v0

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final y()Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, LH2/a;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "audio/raw"

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    const-string v0, "audio/raw"

    .line 10
    .line 11
    return-object v0

    .line 12
    :pswitch_1
    const-string v0, "audio/mp4a-latm"

    .line 13
    .line 14
    return-object v0

    .line 15
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
