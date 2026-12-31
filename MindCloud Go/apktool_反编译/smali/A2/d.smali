.class public final synthetic LA2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA2/k;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LA2/l;

.field public final synthetic c:LM2/f;


# direct methods
.method public synthetic constructor <init>(LA2/l;LM2/f;I)V
    .locals 0

    .line 1
    iput p3, p0, LA2/d;->a:I

    iput-object p1, p0, LA2/d;->b:LA2/l;

    iput-object p2, p0, LA2/d;->c:LM2/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget v0, p0, LA2/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA2/d;->c:LM2/f;

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    const-string p2, "Permission "

    .line 11
    .line 12
    const-string v1, " required to get system devices"

    .line 13
    .line 14
    invoke-static {p2, p1, v1}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 p2, 0x0

    .line 19
    const-string v1, "getSystemDevices"

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1, p2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object p1, p0, LA2/d;->b:LA2/l;

    .line 26
    .line 27
    iget-object p1, p1, LA2/l;->m:Landroid/bluetooth/BluetoothManager;

    .line 28
    .line 29
    const/4 p2, 0x7

    .line 30
    invoke-virtual {p1, p2}, Landroid/bluetooth/BluetoothManager;->getConnectedDevices(I)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance p2, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroid/bluetooth/BluetoothDevice;

    .line 54
    .line 55
    invoke-static {v1}, LA2/l;->h(Landroid/bluetooth/BluetoothDevice;)Ljava/util/HashMap;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    new-instance p1, Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v1, "devices"

    .line 69
    .line 70
    invoke-virtual {p1, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :goto_1
    return-void

    .line 77
    :pswitch_0
    iget-object v0, p0, LA2/d;->c:LM2/f;

    .line 78
    .line 79
    if-nez p2, :cond_2

    .line 80
    .line 81
    const-string p2, "Permission "

    .line 82
    .line 83
    const-string v1, " required to turn Bluetooth off"

    .line 84
    .line 85
    invoke-static {p2, p1, v1}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const/4 p2, 0x0

    .line 90
    const-string v1, "turnOff"

    .line 91
    .line 92
    invoke-virtual {v0, v1, p1, p2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_2
    iget-object p1, p0, LA2/d;->b:LA2/l;

    .line 97
    .line 98
    iget-object p2, p1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 99
    .line 100
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-nez p2, :cond_3

    .line 105
    .line 106
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    iget-object p1, p1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 113
    .line 114
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->disable()Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :goto_2
    return-void

    .line 126
    :pswitch_1
    iget-object v0, p0, LA2/d;->c:LM2/f;

    .line 127
    .line 128
    if-nez p2, :cond_4

    .line 129
    .line 130
    const-string p2, "Permission "

    .line 131
    .line 132
    const-string v1, " required to turn Bluetooth on"

    .line 133
    .line 134
    invoke-static {p2, p1, v1}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    const/4 p2, 0x0

    .line 139
    const-string v1, "turnOn"

    .line 140
    .line 141
    invoke-virtual {v0, v1, p1, p2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_4
    iget-object p1, p0, LA2/d;->b:LA2/l;

    .line 146
    .line 147
    iget-object p2, p1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 148
    .line 149
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    if-eqz p2, :cond_5

    .line 154
    .line 155
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 156
    .line 157
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_5
    new-instance p2, Landroid/content/Intent;

    .line 162
    .line 163
    const-string v1, "android.bluetooth.adapter.action.REQUEST_ENABLE"

    .line 164
    .line 165
    invoke-direct {p2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget-object p1, p1, LA2/l;->q:Le3/b;

    .line 169
    .line 170
    check-cast p1, Lk/W0;

    .line 171
    .line 172
    iget-object p1, p1, Lk/W0;->k:Landroid/content/Context;

    .line 173
    .line 174
    check-cast p1, Landroid/app/Activity;

    .line 175
    .line 176
    const/16 v1, 0x3332

    .line 177
    .line 178
    invoke-virtual {p1, p2, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 179
    .line 180
    .line 181
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 182
    .line 183
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    :goto_3
    return-void

    .line 187
    :pswitch_2
    iget-object p1, p0, LA2/d;->b:LA2/l;

    .line 188
    .line 189
    iget-object p1, p1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 190
    .line 191
    if-eqz p1, :cond_6

    .line 192
    .line 193
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getName()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    goto :goto_4

    .line 198
    :cond_6
    const-string p1, "N/A"

    .line 199
    .line 200
    :goto_4
    if-eqz p1, :cond_7

    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_7
    const-string p1, ""

    .line 204
    .line 205
    :goto_5
    iget-object p2, p0, LA2/d;->c:LM2/f;

    .line 206
    .line 207
    invoke-virtual {p2, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
