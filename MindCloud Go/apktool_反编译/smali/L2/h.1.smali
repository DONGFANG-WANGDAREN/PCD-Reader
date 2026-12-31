.class public final LL2/h;
.super Lio/flutter/plugin/platform/h;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LC1/l;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LL2/h;->b:I

    const-string v0, "messenger"

    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lh3/u;->a:Lh3/u;

    .line 6
    invoke-direct {p0, v0}, Lio/flutter/plugin/platform/h;-><init>(Lh3/l;)V

    .line 7
    new-instance v0, Lh3/p;

    const-string v1, "front-usb-camera-preview/stats"

    invoke-direct {v0, p1, v1}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    iput-object v0, p0, LL2/h;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lh3/f;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LL2/h;->b:I

    .line 1
    sget-object v0, Lh3/u;->a:Lh3/u;

    invoke-direct {p0, v0}, Lio/flutter/plugin/platform/h;-><init>(Lh3/l;)V

    .line 2
    iput-object p1, p0, LL2/h;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/util/b;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LL2/h;->b:I

    .line 8
    sget-object v0, Lr3/c;->f:Lr3/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lr3/b;->a()Lh3/l;

    move-result-object v0

    invoke-direct {p0, v0}, Lio/flutter/plugin/platform/h;-><init>(Lh3/l;)V

    .line 9
    iput-object p1, p0, LL2/h;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lu3/c;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LL2/h;->b:I

    .line 3
    sget-object v0, Lh3/u;->a:Lh3/u;

    invoke-direct {p0, v0}, Lio/flutter/plugin/platform/h;-><init>(Lh3/l;)V

    .line 4
    iput-object p1, p0, LL2/h;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;ILjava/lang/Object;)Lio/flutter/plugin/platform/g;
    .locals 2

    .line 1
    iget v0, p0, LL2/h;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object p1, p3

    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 8
    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    iget-object p2, p0, LL2/h;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p2, Lu3/c;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    int-to-long v0, p1

    .line 20
    invoke-virtual {p2, v0, v1}, Lu3/c;->e(J)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    instance-of p2, p1, Lio/flutter/plugin/platform/g;

    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    check-cast p1, Lio/flutter/plugin/platform/g;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    instance-of p2, p1, Landroid/view/View;

    .line 32
    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    new-instance p2, LL2/g;

    .line 36
    .line 37
    check-cast p1, Landroid/view/View;

    .line 38
    .line 39
    invoke-direct {p2, p1}, LL2/g;-><init>(Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    move-object p1, p2

    .line 43
    :goto_0
    return-object p1

    .line 44
    :cond_1
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    const-string v1, "Unable to find a PlatformView or View instance: "

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p3, ", "

    .line 57
    .line 58
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p2

    .line 72
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 73
    .line 74
    const-string p2, "An identifier is required to retrieve a View instance."

    .line 75
    .line 76
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p1

    .line 80
    :pswitch_0
    check-cast p3, Lr3/r;

    .line 81
    .line 82
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    iget-wide p2, p3, Lr3/r;->a:J

    .line 86
    .line 87
    iget-object v0, p0, LL2/h;->c:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v0, Lio/sentry/util/b;

    .line 90
    .line 91
    iget-object v0, v0, Lio/sentry/util/b;->l:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Landroid/util/LongSparseArray;

    .line 94
    .line 95
    invoke-virtual {v0, p2, p3}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    check-cast p2, Lr3/w;

    .line 100
    .line 101
    iget-object p2, p2, Lr3/w;->e:Lb0/o;

    .line 102
    .line 103
    new-instance p3, LL2/g;

    .line 104
    .line 105
    invoke-direct {p3, p1, p2}, LL2/g;-><init>(Landroid/content/Context;Lb0/o;)V

    .line 106
    .line 107
    .line 108
    return-object p3

    .line 109
    :pswitch_1
    check-cast p3, Ljava/util/Map;

    .line 110
    .line 111
    new-instance v0, LU2/b;

    .line 112
    .line 113
    iget-object v1, p0, LL2/h;->c:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v1, Lh3/f;

    .line 116
    .line 117
    invoke-direct {v0, p1, v1, p2, p3}, LU2/b;-><init>(Landroid/content/Context;Lh3/f;ILjava/util/Map;)V

    .line 118
    .line 119
    .line 120
    return-object v0

    .line 121
    :pswitch_2
    const-string p2, "context"

    .line 122
    .line 123
    invoke-static {p1, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    instance-of p2, p3, Ljava/util/Map;

    .line 127
    .line 128
    const/4 v0, 0x0

    .line 129
    if-eqz p2, :cond_3

    .line 130
    .line 131
    check-cast p3, Ljava/util/Map;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_3
    move-object p3, v0

    .line 135
    :goto_1
    if-eqz p3, :cond_4

    .line 136
    .line 137
    const-string p2, "port"

    .line 138
    .line 139
    invoke-interface {p3, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    goto :goto_2

    .line 144
    :cond_4
    move-object p2, v0

    .line 145
    :goto_2
    instance-of v1, p2, Ljava/lang/Number;

    .line 146
    .line 147
    if-eqz v1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/Number;

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_5
    move-object p2, v0

    .line 153
    :goto_3
    if-eqz p2, :cond_6

    .line 154
    .line 155
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    goto :goto_4

    .line 160
    :cond_6
    const/16 p2, 0x303a

    .line 161
    .line 162
    :goto_4
    if-eqz p3, :cond_7

    .line 163
    .line 164
    const-string v1, "codec"

    .line 165
    .line 166
    invoke-interface {p3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p3

    .line 170
    goto :goto_5

    .line 171
    :cond_7
    move-object p3, v0

    .line 172
    :goto_5
    instance-of v1, p3, Ljava/lang/String;

    .line 173
    .line 174
    if-eqz v1, :cond_8

    .line 175
    .line 176
    move-object v0, p3

    .line 177
    check-cast v0, Ljava/lang/String;

    .line 178
    .line 179
    :cond_8
    if-nez v0, :cond_9

    .line 180
    .line 181
    const-string v0, "h265"

    .line 182
    .line 183
    :cond_9
    new-instance p3, LL2/g;

    .line 184
    .line 185
    iget-object v1, p0, LL2/h;->c:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v1, Lh3/p;

    .line 188
    .line 189
    invoke-direct {p3, p1, p2, v0, v1}, LL2/g;-><init>(Landroid/content/Context;ILjava/lang/String;Lh3/p;)V

    .line 190
    .line 191
    .line 192
    return-object p3

    .line 193
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
