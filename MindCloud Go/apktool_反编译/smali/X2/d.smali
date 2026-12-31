.class public final LX2/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;LX2/c;Lb3/c;)V
    .locals 7

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LX2/d;->b:Ljava/lang/Object;

    .line 16
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LX2/d;->c:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, LX2/d;->a:Z

    .line 18
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 19
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 20
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    iput-object p2, p0, LX2/d;->d:Ljava/lang/Object;

    .line 22
    iput-object p3, p0, LX2/d;->e:Ljava/lang/Object;

    .line 23
    new-instance v1, Ld3/a;

    .line 24
    iget-object v3, p2, LX2/c;->c:LY2/b;

    .line 25
    iget-object v4, p2, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 26
    iget-object p2, p2, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 27
    iget-object v5, p2, Lio/flutter/plugin/platform/s;->k:Lio/flutter/plugin/platform/o;

    .line 28
    new-instance v6, LC1/l;

    const/16 p2, 0x1a

    invoke-direct {v6, p2, p3}, LC1/l;-><init>(ILjava/lang/Object;)V

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Ld3/a;-><init>(Landroid/content/Context;Lh3/f;Lio/flutter/embedding/engine/renderer/j;Lio/flutter/plugin/platform/o;LC1/l;)V

    iput-object v1, p0, LX2/d;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/res/AssetManager;Ljava/util/concurrent/Executor;Ll1/c;Ljava/lang/String;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, LX2/d;->a:Z

    .line 3
    iput-object p2, p0, LX2/d;->b:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, LX2/d;->c:Ljava/lang/Object;

    .line 5
    iput-object p4, p0, LX2/d;->f:Ljava/lang/Object;

    .line 6
    iput-object p5, p0, LX2/d;->e:Ljava/lang/Object;

    .line 7
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1f

    if-lt p1, p2, :cond_0

    .line 8
    sget-object p1, Ll1/d;->d:[B

    goto :goto_0

    :cond_0
    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    goto :goto_0

    .line 9
    :pswitch_0
    sget-object p1, Ll1/d;->e:[B

    goto :goto_0

    .line 10
    :pswitch_1
    sget-object p1, Ll1/d;->f:[B

    goto :goto_0

    .line 11
    :pswitch_2
    sget-object p1, Ll1/d;->g:[B

    goto :goto_0

    .line 12
    :pswitch_3
    sget-object p1, Ll1/d;->h:[B

    .line 13
    :goto_0
    iput-object p1, p0, LX2/d;->d:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(Ld3/b;)V
    .locals 4

    .line 1
    iget-object v0, p0, LX2/d;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashMap;

    .line 4
    .line 5
    const-string v1, "Attempted to register plugin ("

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v3, "FlutterEngineConnectionRegistry#add "

    .line 16
    .line 17
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Lv3/a;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const-string v0, "FlutterEngineCxnRegstry"

    .line 35
    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, ") but it was already registered with this FlutterEngine ("

    .line 45
    .line 46
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LX2/d;->d:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, LX2/c;

    .line 52
    .line 53
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p1, ")."

    .line 57
    .line 58
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, LX2/d;->f:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, Ld3/a;

    .line 87
    .line 88
    invoke-interface {p1, v0}, Ld3/b;->onAttachedToEngine(Ld3/a;)V

    .line 89
    .line 90
    .line 91
    instance-of v0, p1, Le3/a;

    .line 92
    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    move-object v0, p1

    .line 96
    check-cast v0, Le3/a;

    .line 97
    .line 98
    iget-object v1, p0, LX2/d;->c:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Ljava/util/HashMap;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, LX2/d;->f()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_1

    .line 114
    .line 115
    iget-object p1, p0, LX2/d;->h:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p1, Lk/W0;

    .line 118
    .line 119
    invoke-interface {v0, p1}, Le3/a;->onAttachedToActivity(Le3/b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 120
    .line 121
    .line 122
    :cond_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :goto_0
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :catchall_1
    move-exception v0

    .line 131
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    :goto_1
    throw p1
.end method

.method public b(LW2/d;Landroidx/lifecycle/s;)V
    .locals 6

    .line 1
    new-instance v0, Lk/W0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v1, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 12
    .line 13
    new-instance v1, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 19
    .line 20
    new-instance v1, Ljava/util/HashSet;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, v0, Lk/W0;->o:Ljava/lang/Object;

    .line 26
    .line 27
    new-instance v1, Ljava/util/HashSet;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v1, v0, Lk/W0;->p:Ljava/lang/Object;

    .line 33
    .line 34
    new-instance v1, Ljava/util/HashSet;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v1, Ljava/util/HashSet;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 45
    .line 46
    iput-object p1, v0, Lk/W0;->k:Landroid/content/Context;

    .line 47
    .line 48
    new-instance v1, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;

    .line 49
    .line 50
    invoke-direct {v1, p2}, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;-><init>(Landroidx/lifecycle/l;)V

    .line 51
    .line 52
    .line 53
    iput-object v1, v0, Lk/W0;->l:Ljava/lang/Object;

    .line 54
    .line 55
    iput-object v0, p0, LX2/d;->h:Ljava/lang/Object;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    const/4 v0, 0x0

    .line 62
    if-eqz p2, :cond_0

    .line 63
    .line 64
    const-string v1, "enable-software-rendering"

    .line 65
    .line 66
    invoke-virtual {p2, v1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    move p2, v0

    .line 72
    :goto_0
    if-eqz p2, :cond_1

    .line 73
    .line 74
    sget-object v1, LX2/f;->h:LX2/e;

    .line 75
    .line 76
    iget-object v1, v1, LX2/e;->b:Ljava/lang/String;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    iget-object p2, p0, LX2/d;->e:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p2, Lb3/c;

    .line 82
    .line 83
    iget-boolean p2, p2, Lb3/c;->a:Z

    .line 84
    .line 85
    :goto_1
    iget-object v1, p0, LX2/d;->d:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v1, LX2/c;

    .line 88
    .line 89
    iget-object v2, v1, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 90
    .line 91
    iput-boolean p2, v2, Lio/flutter/plugin/platform/s;->F:Z

    .line 92
    .line 93
    iget-object p2, v1, LX2/c;->u:Ld2/j;

    .line 94
    .line 95
    iget-object v2, v1, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 96
    .line 97
    iget-object v1, v1, LX2/c;->c:LY2/b;

    .line 98
    .line 99
    iget-object v3, p2, Ld2/j;->l:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v3, Lio/flutter/plugin/platform/s;

    .line 102
    .line 103
    iget-object v4, v3, Lio/flutter/plugin/platform/s;->m:LW2/d;

    .line 104
    .line 105
    const-string v5, "A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached."

    .line 106
    .line 107
    if-nez v4, :cond_5

    .line 108
    .line 109
    iput-object p1, v3, Lio/flutter/plugin/platform/s;->m:LW2/d;

    .line 110
    .line 111
    iput-object v2, v3, Lio/flutter/plugin/platform/s;->p:Lio/flutter/embedding/engine/renderer/j;

    .line 112
    .line 113
    new-instance v2, Ld2/j;

    .line 114
    .line 115
    const/16 v4, 0xd

    .line 116
    .line 117
    invoke-direct {v2, v1, v4}, Ld2/j;-><init>(LY2/b;I)V

    .line 118
    .line 119
    .line 120
    iput-object v2, v3, Lio/flutter/plugin/platform/s;->r:Ld2/j;

    .line 121
    .line 122
    iget-object v2, p2, Ld2/j;->m:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v2, Lio/flutter/plugin/platform/r;

    .line 125
    .line 126
    iget-object v4, v2, Lio/flutter/plugin/platform/r;->m:LW2/d;

    .line 127
    .line 128
    if-nez v4, :cond_4

    .line 129
    .line 130
    iput-object p1, v2, Lio/flutter/plugin/platform/r;->m:LW2/d;

    .line 131
    .line 132
    new-instance p1, Ld2/j;

    .line 133
    .line 134
    const/16 v4, 0xc

    .line 135
    .line 136
    invoke-direct {p1, v1, v4}, Ld2/j;-><init>(LY2/b;I)V

    .line 137
    .line 138
    .line 139
    iput-object p1, v2, Lio/flutter/plugin/platform/r;->q:Ld2/j;

    .line 140
    .line 141
    iget-object v1, v2, Lio/flutter/plugin/platform/r;->A:Lio/flutter/plugin/platform/o;

    .line 142
    .line 143
    iput-object v1, p1, Ld2/j;->m:Ljava/lang/Object;

    .line 144
    .line 145
    iget-object p1, v3, Lio/flutter/plugin/platform/s;->r:Ld2/j;

    .line 146
    .line 147
    iput-object p2, p1, Ld2/j;->m:Ljava/lang/Object;

    .line 148
    .line 149
    iget-object p1, p0, LX2/d;->c:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast p1, Ljava/util/HashMap;

    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result p2

    .line 165
    if-eqz p2, :cond_3

    .line 166
    .line 167
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    check-cast p2, Le3/a;

    .line 172
    .line 173
    iget-boolean v1, p0, LX2/d;->a:Z

    .line 174
    .line 175
    if-eqz v1, :cond_2

    .line 176
    .line 177
    iget-object v1, p0, LX2/d;->h:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v1, Lk/W0;

    .line 180
    .line 181
    invoke-interface {p2, v1}, Le3/a;->onReattachedToActivityForConfigChanges(Le3/b;)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_2
    iget-object v1, p0, LX2/d;->h:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v1, Lk/W0;

    .line 188
    .line 189
    invoke-interface {p2, v1}, Le3/a;->onAttachedToActivity(Le3/b;)V

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_3
    iput-boolean v0, p0, LX2/d;->a:Z

    .line 194
    .line 195
    return-void

    .line 196
    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    .line 197
    .line 198
    invoke-direct {p1, v5}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    throw p1

    .line 202
    :cond_5
    new-instance p1, Ljava/lang/AssertionError;

    .line 203
    .line 204
    invoke-direct {p1, v5}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    throw p1
.end method

.method public c()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LX2/d;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v0, "FlutterEngineConnectionRegistry#detachFromActivity"

    .line 8
    .line 9
    invoke-static {v0}, Lv3/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v0, p0, LX2/d;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Le3/a;

    .line 35
    .line 36
    invoke-interface {v1}, Le3/a;->onDetachedFromActivity()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-virtual {p0}, LX2/d;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :goto_1
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :catchall_1
    move-exception v1

    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :goto_2
    throw v0

    .line 58
    :cond_1
    const-string v0, "FlutterEngineCxnRegstry"

    .line 59
    .line 60
    const-string v1, "Attempted to detach plugins from an Activity when no Activity was attached."

    .line 61
    .line 62
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public d()V
    .locals 4

    .line 1
    iget-object v0, p0, LX2/d;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LX2/c;

    .line 4
    .line 5
    iget-object v1, v0, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 6
    .line 7
    iget-object v2, v1, Lio/flutter/plugin/platform/s;->r:Ld2/j;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iput-object v3, v2, Ld2/j;->m:Ljava/lang/Object;

    .line 13
    .line 14
    :cond_0
    invoke-virtual {v1}, Lio/flutter/plugin/platform/s;->c()V

    .line 15
    .line 16
    .line 17
    iput-object v3, v1, Lio/flutter/plugin/platform/s;->r:Ld2/j;

    .line 18
    .line 19
    iput-object v3, v1, Lio/flutter/plugin/platform/s;->m:LW2/d;

    .line 20
    .line 21
    iput-object v3, v1, Lio/flutter/plugin/platform/s;->p:Lio/flutter/embedding/engine/renderer/j;

    .line 22
    .line 23
    iget-object v0, v0, LX2/c;->t:Lio/flutter/plugin/platform/r;

    .line 24
    .line 25
    iget-object v1, v0, Lio/flutter/plugin/platform/r;->q:Ld2/j;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iput-object v3, v1, Ld2/j;->m:Ljava/lang/Object;

    .line 30
    .line 31
    :cond_1
    iget-object v1, v0, Lio/flutter/plugin/platform/r;->x:Landroid/view/Surface;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/Surface;->release()V

    .line 36
    .line 37
    .line 38
    iput-object v3, v0, Lio/flutter/plugin/platform/r;->x:Landroid/view/Surface;

    .line 39
    .line 40
    iput-object v3, v0, Lio/flutter/plugin/platform/r;->y:Landroid/view/SurfaceControl;

    .line 41
    .line 42
    :cond_2
    iput-object v3, v0, Lio/flutter/plugin/platform/r;->q:Ld2/j;

    .line 43
    .line 44
    iput-object v3, v0, Lio/flutter/plugin/platform/r;->m:LW2/d;

    .line 45
    .line 46
    iput-object v3, p0, LX2/d;->g:Ljava/lang/Object;

    .line 47
    .line 48
    iput-object v3, p0, LX2/d;->h:Ljava/lang/Object;

    .line 49
    .line 50
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LX2/d;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LX2/d;->c()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, LX2/d;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LW2/g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public g(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/FileInputStream;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->createInputStream()Ljava/io/FileInputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p1

    .line 10
    :catch_0
    move-exception p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const-string p2, "compressed"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, LX2/d;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Ll1/c;

    .line 28
    .line 29
    invoke-interface {p1}, Ll1/c;->k()V

    .line 30
    .line 31
    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method

.method public h(ILjava/io/Serializable;)V
    .locals 3

    .line 1
    iget-object v0, p0, LX2/d;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v1, LL2/b;

    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    invoke-direct {v1, p0, p1, p2, v2}, LL2/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
