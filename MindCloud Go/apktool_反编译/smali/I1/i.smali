.class public final LI1/i;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lh3/m;

.field public final synthetic m:LI1/j;

.field public final synthetic n:Lh3/o;


# direct methods
.method public synthetic constructor <init>(LI1/j;Lh3/m;Lh3/o;I)V
    .locals 0

    .line 1
    iput p4, p0, LI1/i;->k:I

    iput-object p1, p0, LI1/i;->m:LI1/j;

    iput-object p2, p0, LI1/i;->l:Lh3/m;

    iput-object p3, p0, LI1/i;->n:Lh3/o;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget v0, p0, LI1/i;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "ssid"

    .line 7
    .line 8
    iget-object v1, p0, LI1/i;->l:Lh3/m;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    move-object v4, v0

    .line 15
    check-cast v4, Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "bssid"

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/String;

    .line 24
    .line 25
    const-string v2, "password"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    move-object v6, v2

    .line 32
    check-cast v6, Ljava/lang/String;

    .line 33
    .line 34
    const-string v2, "join_once"

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    move-object v8, v2

    .line 41
    check-cast v8, Ljava/lang/Boolean;

    .line 42
    .line 43
    const-string v2, "with_internet"

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    move-object v9, v2

    .line 50
    check-cast v9, Ljava/lang/Boolean;

    .line 51
    .line 52
    const-string v2, "timeout_in_seconds"

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    move-object v11, v1

    .line 59
    check-cast v11, Ljava/lang/Integer;

    .line 60
    .line 61
    iget-object v1, p0, LI1/i;->m:LI1/j;

    .line 62
    .line 63
    iget-object v1, v1, LI1/j;->n:Landroid/net/wifi/WifiManager;

    .line 64
    .line 65
    invoke-virtual {v1}, Landroid/net/wifi/WifiManager;->getScanResults()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    const/4 v2, 0x0

    .line 74
    move-object v5, v0

    .line 75
    move-object v7, v2

    .line 76
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Landroid/net/wifi/ScanResult;

    .line 87
    .line 88
    new-instance v3, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v10, ""

    .line 91
    .line 92
    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object v10, v0, Landroid/net/wifi/ScanResult;->SSID:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_0

    .line 109
    .line 110
    iget-object v3, v0, Landroid/net/wifi/ScanResult;->BSSID:Ljava/lang/String;

    .line 111
    .line 112
    if-eqz v3, :cond_1

    .line 113
    .line 114
    if-eqz v5, :cond_1

    .line 115
    .line 116
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-eqz v3, :cond_0

    .line 121
    .line 122
    :cond_1
    iget-object v3, v0, Landroid/net/wifi/ScanResult;->capabilities:Ljava/lang/String;

    .line 123
    .line 124
    const-string v7, "WPA"

    .line 125
    .line 126
    invoke-virtual {v3, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-nez v10, :cond_4

    .line 131
    .line 132
    const-string v10, "WPA2"

    .line 133
    .line 134
    invoke-virtual {v3, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result v10

    .line 138
    if-nez v10, :cond_4

    .line 139
    .line 140
    const-string v10, "WPA/WPA2 PSK"

    .line 141
    .line 142
    invoke-virtual {v3, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    if-eqz v10, :cond_2

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_2
    const-string v7, "WEP"

    .line 150
    .line 151
    invoke-virtual {v3, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    if-eqz v3, :cond_3

    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_3
    move-object v7, v2

    .line 159
    :cond_4
    :goto_1
    if-nez v5, :cond_0

    .line 160
    .line 161
    iget-object v0, v0, Landroid/net/wifi/ScanResult;->BSSID:Ljava/lang/String;

    .line 162
    .line 163
    move-object v5, v0

    .line 164
    goto :goto_0

    .line 165
    :cond_5
    iget-object v3, p0, LI1/i;->n:Lh3/o;

    .line 166
    .line 167
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 168
    .line 169
    iget-object v2, p0, LI1/i;->m:LI1/j;

    .line 170
    .line 171
    invoke-static/range {v2 .. v11}, LI1/j;->d(LI1/j;Lh3/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :pswitch_0
    const-string v0, "ssid"

    .line 176
    .line 177
    iget-object v1, p0, LI1/i;->l:Lh3/m;

    .line 178
    .line 179
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    move-object v4, v0

    .line 184
    check-cast v4, Ljava/lang/String;

    .line 185
    .line 186
    const-string v0, "bssid"

    .line 187
    .line 188
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    move-object v5, v0

    .line 193
    check-cast v5, Ljava/lang/String;

    .line 194
    .line 195
    const-string v0, "password"

    .line 196
    .line 197
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    move-object v6, v0

    .line 202
    check-cast v6, Ljava/lang/String;

    .line 203
    .line 204
    const-string v0, "security"

    .line 205
    .line 206
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    move-object v7, v0

    .line 211
    check-cast v7, Ljava/lang/String;

    .line 212
    .line 213
    const-string v0, "join_once"

    .line 214
    .line 215
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    move-object v8, v0

    .line 220
    check-cast v8, Ljava/lang/Boolean;

    .line 221
    .line 222
    const-string v0, "with_internet"

    .line 223
    .line 224
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    move-object v9, v0

    .line 229
    check-cast v9, Ljava/lang/Boolean;

    .line 230
    .line 231
    const-string v0, "is_hidden"

    .line 232
    .line 233
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    move-object v10, v0

    .line 238
    check-cast v10, Ljava/lang/Boolean;

    .line 239
    .line 240
    const-string v0, "timeout_in_seconds"

    .line 241
    .line 242
    invoke-virtual {v1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    move-object v11, v0

    .line 247
    check-cast v11, Ljava/lang/Integer;

    .line 248
    .line 249
    iget-object v0, p0, LI1/i;->n:Lh3/o;

    .line 250
    .line 251
    move-object v3, v0

    .line 252
    check-cast v3, LM2/f;

    .line 253
    .line 254
    iget-object v2, p0, LI1/i;->m:LI1/j;

    .line 255
    .line 256
    invoke-static/range {v2 .. v11}, LI1/j;->d(LI1/j;Lh3/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    nop

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
