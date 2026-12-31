.class public final synthetic LS2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LS2/a;->k:I

    iput-object p2, p0, LS2/a;->l:Ljava/lang/Object;

    iput-object p3, p0, LS2/a;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LS2/a;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS2/a;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lu3/K;

    .line 9
    .line 10
    iget-object v1, p0, LS2/a;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroid/webkit/JsPromptResult;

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
    goto :goto_0

    .line 36
    :cond_0
    iget-object p1, p1, Lu3/F;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Ljava/lang/String;

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1, p1}, Landroid/webkit/JsPromptResult;->confirm(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v1}, Landroid/webkit/JsResult;->cancel()V

    .line 47
    .line 48
    .line 49
    :goto_0
    const/4 p1, 0x0

    .line 50
    return-object p1

    .line 51
    :pswitch_0
    iget-object v0, p0, LS2/a;->l:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, LM2/f;

    .line 54
    .line 55
    iget-object v1, p0, LS2/a;->m:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, LS2/e;

    .line 58
    .line 59
    check-cast p1, LS2/c;

    .line 60
    .line 61
    const-string v2, "askResult"

    .line 62
    .line 63
    invoke-static {p1, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    const/4 v2, 0x2

    .line 71
    const/4 v3, 0x1

    .line 72
    if-eqz p1, :cond_5

    .line 73
    .line 74
    if-eq p1, v3, :cond_4

    .line 75
    .line 76
    const/4 v1, 0x3

    .line 77
    if-eq p1, v2, :cond_3

    .line 78
    .line 79
    if-ne p1, v1, :cond_2

    .line 80
    .line 81
    const-string p1, "Cannot ask for location permission."

    .line 82
    .line 83
    const-string v1, "Looks like called from non-Activity."

    .line 84
    .line 85
    const-string v2, "NullActivity"

    .line 86
    .line 87
    invoke-virtual {v0, v2, p1, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    new-instance p1, LQ1/a;

    .line 92
    .line 93
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 94
    .line 95
    .line 96
    throw p1

    .line 97
    :cond_3
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    const/4 p1, 0x4

    .line 106
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_5
    invoke-virtual {v1}, LS2/e;->e()Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    invoke-virtual {v1}, LS2/e;->f()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz p1, :cond_6

    .line 123
    .line 124
    if-eqz v1, :cond_6

    .line 125
    .line 126
    move v2, v3

    .line 127
    goto :goto_1

    .line 128
    :cond_6
    if-eqz p1, :cond_7

    .line 129
    .line 130
    const/4 v2, 0x5

    .line 131
    :cond_7
    :goto_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :goto_2
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 139
    .line 140
    return-object p1

    .line 141
    :pswitch_1
    iget-object v0, p0, LS2/a;->l:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v0, LM2/f;

    .line 144
    .line 145
    iget-object v1, p0, LS2/a;->m:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v1, LS2/e;

    .line 148
    .line 149
    check-cast p1, LS2/c;

    .line 150
    .line 151
    const-string v2, "askResult"

    .line 152
    .line 153
    invoke-static {p1, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_b

    .line 161
    .line 162
    const/4 v1, 0x1

    .line 163
    if-eq p1, v1, :cond_a

    .line 164
    .line 165
    const/4 v1, 0x2

    .line 166
    const/4 v2, 0x3

    .line 167
    if-eq p1, v1, :cond_9

    .line 168
    .line 169
    if-ne p1, v2, :cond_8

    .line 170
    .line 171
    const-string p1, "Cannot ask for location permission."

    .line 172
    .line 173
    const-string v1, "Looks like called from non-Activity."

    .line 174
    .line 175
    const-string v2, "NullActivity"

    .line 176
    .line 177
    invoke-virtual {v0, v2, p1, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_8
    new-instance p1, LQ1/a;

    .line 182
    .line 183
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 184
    .line 185
    .line 186
    throw p1

    .line 187
    :cond_9
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_a
    const/4 p1, 0x4

    .line 196
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_b
    const/4 p1, 0x0

    .line 205
    invoke-virtual {v1, p1}, LS2/e;->c(Z)I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    :goto_3
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 217
    .line 218
    return-object p1

    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
