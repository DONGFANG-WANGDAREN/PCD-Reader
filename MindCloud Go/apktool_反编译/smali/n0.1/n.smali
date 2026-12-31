.class public final Ln0/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/q;
.implements Ld2/i;
.implements Lz1/h;


# instance fields
.field public k:Ljava/lang/Object;

.field public l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    packed-switch p1, :pswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ln0/n;->l:Ljava/lang/Object;

    return-void

    .line 4
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    iput-object p1, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 6
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Ln0/n;->l:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln0/n;->k:Ljava/lang/Object;

    iput-object p2, p0, Ln0/n;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ln1/s;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 9
    new-instance p1, LT0/i;

    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 11
    iput v0, p1, LT0/i;->a:I

    .line 12
    iput-object p1, p0, Ln0/n;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lu3/E;)V
    .locals 1

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 15
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Ln0/n;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(IIII)Landroid/view/View;
    .locals 11

    .line 1
    iget-object v0, p0, Ln0/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT0/i;

    .line 4
    .line 5
    iget-object v1, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ln1/s;

    .line 8
    .line 9
    iget v2, v1, Ln1/s;->a:I

    .line 10
    .line 11
    packed-switch v2, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v2, v1, Ln1/s;->b:Ln1/t;

    .line 15
    .line 16
    invoke-virtual {v2}, Ln1/t;->u()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    goto :goto_0

    .line 21
    :pswitch_0
    iget-object v2, v1, Ln1/s;->b:Ln1/t;

    .line 22
    .line 23
    invoke-virtual {v2}, Ln1/t;->s()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    :goto_0
    iget v3, v1, Ln1/s;->a:I

    .line 28
    .line 29
    packed-switch v3, :pswitch_data_1

    .line 30
    .line 31
    .line 32
    iget-object v3, v1, Ln1/s;->b:Ln1/t;

    .line 33
    .line 34
    iget v4, v3, Ln1/t;->g:I

    .line 35
    .line 36
    invoke-virtual {v3}, Ln1/t;->r()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    :goto_1
    sub-int/2addr v4, v3

    .line 41
    goto :goto_2

    .line 42
    :pswitch_1
    iget-object v3, v1, Ln1/s;->b:Ln1/t;

    .line 43
    .line 44
    iget v4, v3, Ln1/t;->f:I

    .line 45
    .line 46
    invoke-virtual {v3}, Ln1/t;->t()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    goto :goto_1

    .line 51
    :goto_2
    if-le p2, p1, :cond_0

    .line 52
    .line 53
    const/4 v3, 0x1

    .line 54
    goto :goto_3

    .line 55
    :cond_0
    const/4 v3, -0x1

    .line 56
    :goto_3
    const/4 v5, 0x0

    .line 57
    :goto_4
    if-eq p1, p2, :cond_3

    .line 58
    .line 59
    iget v6, v1, Ln1/s;->a:I

    .line 60
    .line 61
    packed-switch v6, :pswitch_data_2

    .line 62
    .line 63
    .line 64
    iget-object v6, v1, Ln1/s;->b:Ln1/t;

    .line 65
    .line 66
    invoke-virtual {v6, p1}, Ln1/t;->o(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    goto :goto_5

    .line 71
    :pswitch_2
    iget-object v6, v1, Ln1/s;->b:Ln1/t;

    .line 72
    .line 73
    invoke-virtual {v6, p1}, Ln1/t;->o(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    :goto_5
    iget v7, v1, Ln1/s;->a:I

    .line 78
    .line 79
    packed-switch v7, :pswitch_data_3

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    check-cast v7, Ln1/u;

    .line 87
    .line 88
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    check-cast v9, Ln1/u;

    .line 97
    .line 98
    iget-object v9, v9, Ln1/u;->a:Landroid/graphics/Rect;

    .line 99
    .line 100
    iget v9, v9, Landroid/graphics/Rect;->top:I

    .line 101
    .line 102
    sub-int/2addr v8, v9

    .line 103
    iget v7, v7, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 104
    .line 105
    :goto_6
    sub-int/2addr v8, v7

    .line 106
    goto :goto_7

    .line 107
    :pswitch_3
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    check-cast v7, Ln1/u;

    .line 112
    .line 113
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 118
    .line 119
    .line 120
    move-result-object v9

    .line 121
    check-cast v9, Ln1/u;

    .line 122
    .line 123
    iget-object v9, v9, Ln1/u;->a:Landroid/graphics/Rect;

    .line 124
    .line 125
    iget v9, v9, Landroid/graphics/Rect;->left:I

    .line 126
    .line 127
    sub-int/2addr v8, v9

    .line 128
    iget v7, v7, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :goto_7
    iget v7, v1, Ln1/s;->a:I

    .line 132
    .line 133
    packed-switch v7, :pswitch_data_4

    .line 134
    .line 135
    .line 136
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    check-cast v7, Ln1/u;

    .line 141
    .line 142
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    check-cast v10, Ln1/u;

    .line 151
    .line 152
    iget-object v10, v10, Ln1/u;->a:Landroid/graphics/Rect;

    .line 153
    .line 154
    iget v10, v10, Landroid/graphics/Rect;->bottom:I

    .line 155
    .line 156
    add-int/2addr v9, v10

    .line 157
    iget v7, v7, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 158
    .line 159
    :goto_8
    add-int/2addr v9, v7

    .line 160
    goto :goto_9

    .line 161
    :pswitch_4
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    check-cast v7, Ln1/u;

    .line 166
    .line 167
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 168
    .line 169
    .line 170
    move-result v9

    .line 171
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    check-cast v10, Ln1/u;

    .line 176
    .line 177
    iget-object v10, v10, Ln1/u;->a:Landroid/graphics/Rect;

    .line 178
    .line 179
    iget v10, v10, Landroid/graphics/Rect;->right:I

    .line 180
    .line 181
    add-int/2addr v9, v10

    .line 182
    iget v7, v7, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 183
    .line 184
    goto :goto_8

    .line 185
    :goto_9
    iput v2, v0, LT0/i;->b:I

    .line 186
    .line 187
    iput v4, v0, LT0/i;->c:I

    .line 188
    .line 189
    iput v8, v0, LT0/i;->d:I

    .line 190
    .line 191
    iput v9, v0, LT0/i;->e:I

    .line 192
    .line 193
    if-eqz p3, :cond_1

    .line 194
    .line 195
    iput p3, v0, LT0/i;->a:I

    .line 196
    .line 197
    invoke-virtual {v0}, LT0/i;->a()Z

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-eqz v7, :cond_1

    .line 202
    .line 203
    return-object v6

    .line 204
    :cond_1
    if-eqz p4, :cond_2

    .line 205
    .line 206
    iput p4, v0, LT0/i;->a:I

    .line 207
    .line 208
    invoke-virtual {v0}, LT0/i;->a()Z

    .line 209
    .line 210
    .line 211
    move-result v7

    .line 212
    if-eqz v7, :cond_2

    .line 213
    .line 214
    move-object v5, v6

    .line 215
    :cond_2
    add-int/2addr p1, v3

    .line 216
    goto/16 :goto_4

    .line 217
    .line 218
    :cond_3
    return-object v5

    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch

    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_2
    .end packed-switch

    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_3
    .end packed-switch

    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_4
    .end packed-switch
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    check-cast v0, Lt2/d;

    .line 6
    .line 7
    move-object/from16 v2, p1

    .line 8
    .line 9
    check-cast v2, Lo2/h;

    .line 10
    .line 11
    iget-object v3, v1, Ln0/n;->k:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Lh0/f;

    .line 14
    .line 15
    iget-object v4, v1, Ln0/n;->l:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v6, v4

    .line 18
    check-cast v6, Lcom/google/android/gms/location/LocationRequest;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Lh0/f;->e()LO/f;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v5, v4, LO/f;->c:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v14, v5

    .line 30
    check-cast v14, Ld2/g;

    .line 31
    .line 32
    invoke-static {v14}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/google/android/gms/common/internal/a;->g()[Lb2/c;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x0

    .line 41
    if-eqz v5, :cond_3

    .line 42
    .line 43
    move v9, v8

    .line 44
    :goto_0
    array-length v10, v5

    .line 45
    if-ge v9, v10, :cond_1

    .line 46
    .line 47
    aget-object v10, v5, v9

    .line 48
    .line 49
    const-string v11, "location_updates_with_callback"

    .line 50
    .line 51
    iget-object v12, v10, Lb2/c;->k:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v11

    .line 57
    if-eqz v11, :cond_0

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    add-int/lit8 v9, v9, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    move-object v10, v7

    .line 64
    :goto_1
    if-nez v10, :cond_2

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    invoke-virtual {v10}, Lb2/c;->a()J

    .line 68
    .line 69
    .line 70
    move-result-wide v9

    .line 71
    const-wide/16 v11, 0x1

    .line 72
    .line 73
    cmp-long v5, v9, v11

    .line 74
    .line 75
    if-ltz v5, :cond_3

    .line 76
    .line 77
    const/4 v8, 0x1

    .line 78
    :cond_3
    :goto_2
    iget-object v15, v2, Lo2/h;->J:Lo/j;

    .line 79
    .line 80
    monitor-enter v15

    .line 81
    :try_start_0
    iget-object v5, v2, Lo2/h;->J:Lo/j;

    .line 82
    .line 83
    invoke-virtual {v5, v14}, Lo/j;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    check-cast v5, Lo2/g;

    .line 88
    .line 89
    if-eqz v5, :cond_6

    .line 90
    .line 91
    if-eqz v8, :cond_4

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_4
    iget-object v3, v5, Lo2/g;->c:Lh0/f;

    .line 95
    .line 96
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 97
    :try_start_1
    iget-object v9, v3, Lh0/f;->l:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v9, LO/f;

    .line 100
    .line 101
    if-eq v9, v4, :cond_5

    .line 102
    .line 103
    iput-object v7, v9, LO/f;->b:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object v7, v9, LO/f;->c:Ljava/lang/Object;

    .line 106
    .line 107
    iput-object v4, v3, Lh0/f;->l:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    .line 109
    :cond_5
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 110
    goto :goto_3

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    goto :goto_4

    .line 113
    :goto_3
    move-object/from16 v19, v5

    .line 114
    .line 115
    move-object v5, v7

    .line 116
    goto :goto_6

    .line 117
    :goto_4
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 118
    :try_start_4
    throw v0

    .line 119
    :cond_6
    :goto_5
    new-instance v4, Lo2/g;

    .line 120
    .line 121
    invoke-direct {v4, v3}, Lo2/g;-><init>(Lh0/f;)V

    .line 122
    .line 123
    .line 124
    iget-object v3, v2, Lo2/h;->J:Lo/j;

    .line 125
    .line 126
    invoke-virtual {v3, v14, v4}, Lo/j;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-object/from16 v19, v4

    .line 130
    .line 131
    :goto_6
    if-eqz v8, :cond_8

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/google/android/gms/common/internal/a;->p()Landroid/os/IInterface;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    check-cast v2, Lo2/w;

    .line 138
    .line 139
    iget-object v3, v14, Ld2/g;->a:Ljava/lang/Object;

    .line 140
    .line 141
    invoke-static {v3}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    new-instance v4, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    iget-object v8, v14, Ld2/g;->b:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string v8, "@"

    .line 156
    .line 157
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v21

    .line 167
    new-instance v16, Lo2/j;

    .line 168
    .line 169
    if-nez v5, :cond_7

    .line 170
    .line 171
    move-object/from16 v18, v7

    .line 172
    .line 173
    goto :goto_7

    .line 174
    :cond_7
    move-object/from16 v18, v5

    .line 175
    .line 176
    :goto_7
    const/16 v17, 0x2

    .line 177
    .line 178
    const/16 v20, 0x0

    .line 179
    .line 180
    invoke-direct/range {v16 .. v21}, Lo2/j;-><init>(ILandroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    move-object/from16 v3, v16

    .line 184
    .line 185
    new-instance v4, Lo2/e;

    .line 186
    .line 187
    invoke-direct {v4, v7, v0}, Lo2/e;-><init>(Ljava/lang/Boolean;Lt2/d;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v2}, Lm2/a;->a()Landroid/os/Parcel;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-static {v0, v3}, Lo2/b;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v0, v6}, Lo2/b;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v4}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 201
    .line 202
    .line 203
    const/16 v3, 0x58

    .line 204
    .line 205
    invoke-virtual {v2, v0, v3}, Lm2/a;->b(Landroid/os/Parcel;I)V

    .line 206
    .line 207
    .line 208
    goto :goto_8

    .line 209
    :catchall_1
    move-exception v0

    .line 210
    goto :goto_9

    .line 211
    :cond_8
    move-object/from16 v4, v19

    .line 212
    .line 213
    invoke-virtual {v2}, Lcom/google/android/gms/common/internal/a;->p()Landroid/os/IInterface;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    check-cast v2, Lo2/w;

    .line 218
    .line 219
    new-instance v18, Lo2/k;

    .line 220
    .line 221
    const/4 v11, 0x0

    .line 222
    const-wide v12, 0x7fffffffffffffffL

    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    const/4 v7, 0x0

    .line 228
    const/4 v8, 0x0

    .line 229
    const/4 v9, 0x0

    .line 230
    const/4 v10, 0x0

    .line 231
    move-object/from16 v5, v18

    .line 232
    .line 233
    invoke-direct/range {v5 .. v13}, Lo2/k;-><init>(Lcom/google/android/gms/location/LocationRequest;Ljava/util/ArrayList;ZZZZJ)V

    .line 234
    .line 235
    .line 236
    new-instance v3, Lo2/c;

    .line 237
    .line 238
    invoke-direct {v3, v0, v4}, Lo2/c;-><init>(Lt2/d;Lo2/g;)V

    .line 239
    .line 240
    .line 241
    iget-object v0, v14, Ld2/g;->a:Ljava/lang/Object;

    .line 242
    .line 243
    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    new-instance v5, Ljava/lang/StringBuilder;

    .line 248
    .line 249
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 250
    .line 251
    .line 252
    iget-object v6, v14, Ld2/g;->b:Ljava/lang/String;

    .line 253
    .line 254
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    const-string v6, "@"

    .line 258
    .line 259
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v23

    .line 269
    new-instance v16, Lo2/l;

    .line 270
    .line 271
    const/16 v19, 0x0

    .line 272
    .line 273
    const/16 v21, 0x0

    .line 274
    .line 275
    const/16 v17, 0x1

    .line 276
    .line 277
    move-object/from16 v22, v3

    .line 278
    .line 279
    move-object/from16 v20, v4

    .line 280
    .line 281
    invoke-direct/range {v16 .. v23}, Lo2/l;-><init>(ILo2/k;Landroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    move-object/from16 v0, v16

    .line 285
    .line 286
    invoke-virtual {v2}, Lm2/a;->a()Landroid/os/Parcel;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-static {v3, v0}, Lo2/b;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 291
    .line 292
    .line 293
    const/16 v0, 0x3b

    .line 294
    .line 295
    invoke-virtual {v2, v3, v0}, Lm2/a;->b(Landroid/os/Parcel;I)V

    .line 296
    .line 297
    .line 298
    :goto_8
    monitor-exit v15

    .line 299
    return-void

    .line 300
    :goto_9
    monitor-exit v15
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 301
    throw v0
.end method

.method public varargs b([Ljava/lang/Object;)Lz0/o;
    .locals 4

    .line 1
    iget-object v0, p0, Ln0/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Ln0/n;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    :goto_0
    move-object v1, v2

    .line 19
    goto :goto_1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    :try_start_1
    iget-object v1, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lu3/E;

    .line 25
    .line 26
    invoke-virtual {v1}, Lu3/E;->d()Ljava/lang/reflect/Constructor;

    .line 27
    .line 28
    .line 29
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    :try_start_2
    monitor-exit v0

    .line 31
    goto :goto_1

    .line 32
    :catch_0
    move-exception p1

    .line 33
    new-instance v1, Ljava/lang/RuntimeException;

    .line 34
    .line 35
    const-string v2, "Error instantiating extension"

    .line 36
    .line 37
    invoke-direct {v1, v2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :catch_1
    iget-object v1, p0, Ln0/n;->l:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    invoke-virtual {v1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 47
    .line 48
    .line 49
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    goto :goto_0

    .line 51
    :goto_1
    if-nez v1, :cond_1

    .line 52
    .line 53
    return-object v2

    .line 54
    :cond_1
    :try_start_3
    invoke-virtual {v1, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Lz0/o;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 59
    .line 60
    return-object p1

    .line 61
    :catch_2
    move-exception p1

    .line 62
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v1, "Unexpected error creating extractor"

    .line 65
    .line 66
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :goto_2
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 71
    throw p1
.end method

.method public c()V
    .locals 6

    .line 1
    iget-object v0, p0, Ln0/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lg3/n;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    instance-of v3, v2, Lr3/u;

    .line 27
    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    check-cast v2, Lr3/u;

    .line 31
    .line 32
    iget-object v3, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, Lg3/n;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    iget-object v2, v2, Lr3/u;->a:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    iget-object v3, v3, Lg3/n;->l:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v3, Lh3/g;

    .line 47
    .line 48
    const-string v4, "VideoError"

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    invoke-virtual {v3, v4, v2, v5}, Lh3/g;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object v3, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v3, Lg3/n;

    .line 58
    .line 59
    check-cast v2, Lr3/p;

    .line 60
    .line 61
    iget-object v3, v3, Lg3/n;->l:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v3, Lh3/g;

    .line 64
    .line 65
    invoke-virtual {v3, v2}, Lh3/g;->c(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public d(I)Lz0/F;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, [I

    .line 5
    .line 6
    array-length v2, v1

    .line 7
    if-ge v0, v2, :cond_1

    .line 8
    .line 9
    aget v1, v1, v0

    .line 10
    .line 11
    if-ne p1, v1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Ln0/n;->l:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, [Lr0/b0;

    .line 16
    .line 17
    aget-object p1, p1, v0

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v1, "Unmatched track of type: "

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string v0, "BaseMediaChunkOutput"

    .line 38
    .line 39
    invoke-static {v0, p1}, LX/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance p1, Lz0/n;

    .line 43
    .line 44
    invoke-direct {p1}, Lz0/n;-><init>()V

    .line 45
    .line 46
    .line 47
    return-object p1
.end method

.method public f()V
    .locals 4

    .line 1
    iget-object v0, p0, Ln0/n;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln0/s;

    .line 4
    .line 5
    iget-object v1, v0, Ln0/s;->l:Landroid/os/Handler;

    .line 6
    .line 7
    new-instance v2, Ln0/p;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, v0, v3}, Ln0/p;-><init>(Ln0/s;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public o(Lz0/y;)V
    .locals 0

    .line 1
    return-void
.end method

.method public u(II)Lz0/F;
    .locals 0

    .line 1
    iget-object p1, p0, Ln0/n;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lr0/b0;

    .line 4
    .line 5
    return-object p1
.end method
