.class public final synthetic LL2/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LM2/f;

.field public final synthetic m:LL2/d;


# direct methods
.method public synthetic constructor <init>(LM2/f;LL2/d;I)V
    .locals 0

    .line 1
    iput p3, p0, LL2/M;->k:I

    iput-object p1, p0, LL2/M;->l:LM2/f;

    iput-object p2, p0, LL2/M;->m:LL2/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, LL2/M;->k:I

    .line 2
    .line 3
    const-string v1, "body"

    .line 4
    .line 5
    const-string v2, "error"

    .line 6
    .line 7
    const-string v3, "statusCode"

    .line 8
    .line 9
    const-string v4, "success"

    .line 10
    .line 11
    iget-object v5, p0, LL2/M;->m:LL2/d;

    .line 12
    .line 13
    iget-object v6, p0, LL2/M;->l:LM2/f;

    .line 14
    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 19
    .line 20
    iget-boolean v0, v5, LL2/d;->a:Z

    .line 21
    .line 22
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v7, Lw3/c;

    .line 27
    .line 28
    invoke-direct {v7, v4, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget v0, v5, LL2/d;->b:I

    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v4, Lw3/c;

    .line 38
    .line 39
    invoke-direct {v4, v3, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, v5, LL2/d;->c:Ljava/lang/String;

    .line 43
    .line 44
    new-instance v3, Lw3/c;

    .line 45
    .line 46
    invoke-direct {v3, v1, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, v5, LL2/d;->d:Ljava/lang/String;

    .line 50
    .line 51
    new-instance v1, Lw3/c;

    .line 52
    .line 53
    invoke-direct {v1, v2, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    filled-new-array {v7, v4, v3, v1}, [Lw3/c;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v6, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :pswitch_0
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 69
    .line 70
    iget-boolean v0, v5, LL2/d;->a:Z

    .line 71
    .line 72
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    new-instance v7, Lw3/c;

    .line 77
    .line 78
    invoke-direct {v7, v4, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget v0, v5, LL2/d;->b:I

    .line 82
    .line 83
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    new-instance v4, Lw3/c;

    .line 88
    .line 89
    invoke-direct {v4, v3, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, v5, LL2/d;->c:Ljava/lang/String;

    .line 93
    .line 94
    new-instance v3, Lw3/c;

    .line 95
    .line 96
    invoke-direct {v3, v1, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, v5, LL2/d;->d:Ljava/lang/String;

    .line 100
    .line 101
    new-instance v1, Lw3/c;

    .line 102
    .line 103
    invoke-direct {v1, v2, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    filled-new-array {v7, v4, v3, v1}, [Lw3/c;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-static {v0}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v6, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :pswitch_1
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 119
    .line 120
    iget-boolean v0, v5, LL2/d;->a:Z

    .line 121
    .line 122
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    new-instance v1, Lw3/c;

    .line 127
    .line 128
    invoke-direct {v1, v4, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    iget v0, v5, LL2/d;->b:I

    .line 132
    .line 133
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    new-instance v4, Lw3/c;

    .line 138
    .line 139
    invoke-direct {v4, v3, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object v0, v5, LL2/d;->d:Ljava/lang/String;

    .line 143
    .line 144
    new-instance v3, Lw3/c;

    .line 145
    .line 146
    invoke-direct {v3, v2, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    filled-new-array {v1, v4, v3}, [Lw3/c;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-static {v0}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {v6, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_2
    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 162
    .line 163
    iget-boolean v0, v5, LL2/d;->a:Z

    .line 164
    .line 165
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    new-instance v7, Lw3/c;

    .line 170
    .line 171
    invoke-direct {v7, v4, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    iget v0, v5, LL2/d;->b:I

    .line 175
    .line 176
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    new-instance v4, Lw3/c;

    .line 181
    .line 182
    invoke-direct {v4, v3, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    iget-object v0, v5, LL2/d;->c:Ljava/lang/String;

    .line 186
    .line 187
    new-instance v3, Lw3/c;

    .line 188
    .line 189
    invoke-direct {v3, v1, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iget-object v0, v5, LL2/d;->d:Ljava/lang/String;

    .line 193
    .line 194
    new-instance v1, Lw3/c;

    .line 195
    .line 196
    invoke-direct {v1, v2, v0}, Lw3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    filled-new-array {v7, v4, v3, v1}, [Lw3/c;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-static {v0}, Lx3/r;->q([Lw3/c;)Ljava/util/Map;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {v6, v0}, LM2/f;->c(Ljava/lang/Object;)V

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
