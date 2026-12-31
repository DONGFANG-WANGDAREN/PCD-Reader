.class public final LX2/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LW2/d;[Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LX2/i;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-static {}, LC1/i;->O()LC1/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, LC1/i;->l:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lb3/c;

    .line 18
    .line 19
    iget-boolean v1, v0, Lb3/c;->b:Z

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lb3/c;->e(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1, p2}, Lb3/c;->a(Landroid/content/Context;[Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(LX2/h;)LX2/c;
    .locals 12

    .line 1
    iget-object v0, p1, LX2/h;->m:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v2, v0

    .line 4
    check-cast v2, Landroid/content/Context;

    .line 5
    .line 6
    iget-object v0, p1, LX2/h;->n:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LY2/a;

    .line 9
    .line 10
    iget-object v1, p1, LX2/h;->o:Ljava/lang/Object;

    .line 11
    .line 12
    move-object v7, v1

    .line 13
    check-cast v7, Ljava/lang/String;

    .line 14
    .line 15
    iget-object v1, p1, LX2/h;->p:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v8, v1

    .line 18
    check-cast v8, Ljava/util/List;

    .line 19
    .line 20
    new-instance v4, Lio/flutter/plugin/platform/s;

    .line 21
    .line 22
    invoke-direct {v4}, Lio/flutter/plugin/platform/s;-><init>()V

    .line 23
    .line 24
    .line 25
    iget-boolean v5, p1, LX2/h;->k:Z

    .line 26
    .line 27
    iget-boolean v6, p1, LX2/h;->l:Z

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-static {}, LC1/i;->O()LC1/i;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object p1, p1, LC1/i;->l:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, Lb3/c;

    .line 38
    .line 39
    iget-boolean v0, p1, Lb3/c;->b:Z

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    new-instance v0, LY2/a;

    .line 44
    .line 45
    iget-object p1, p1, Lb3/c;->e:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, LC1/i;

    .line 48
    .line 49
    iget-object p1, p1, LC1/i;->m:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Ljava/lang/String;

    .line 52
    .line 53
    const-string v1, "main"

    .line 54
    .line 55
    invoke-direct {v0, p1, v1}, LY2/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 60
    .line 61
    const-string v0, "DartEntrypoints can only be created once a FlutterEngine is created."

    .line 62
    .line 63
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_1
    :goto_0
    iget-object p1, p0, LX2/i;->a:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-nez v1, :cond_3

    .line 74
    .line 75
    new-instance v1, LX2/c;

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-direct/range {v1 .. v6}, LX2/c;-><init>(Landroid/content/Context;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/s;ZZ)V

    .line 79
    .line 80
    .line 81
    if-eqz v7, :cond_2

    .line 82
    .line 83
    iget-object v2, v1, LX2/c;->i:Lg3/a;

    .line 84
    .line 85
    iget-object v2, v2, Lg3/a;->a:Lh3/p;

    .line 86
    .line 87
    const-string v3, "setInitialRoute"

    .line 88
    .line 89
    const/4 v4, 0x0

    .line 90
    invoke-virtual {v2, v3, v7, v4}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    iget-object v2, v1, LX2/c;->c:LY2/b;

    .line 94
    .line 95
    invoke-virtual {v2, v0, v8}, LY2/b;->a(LY2/a;Ljava/util/List;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    move-object v1, v4

    .line 100
    move v10, v5

    .line 101
    move v11, v6

    .line 102
    const/4 v3, 0x0

    .line 103
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    check-cast v3, LX2/c;

    .line 108
    .line 109
    iget-object v4, v3, LX2/c;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 110
    .line 111
    invoke-virtual {v4}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_4

    .line 116
    .line 117
    iget-object v3, v3, LX2/c;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 118
    .line 119
    iget-object v4, v0, LY2/a;->c:Ljava/lang/String;

    .line 120
    .line 121
    iget-object v5, v0, LY2/a;->b:Ljava/lang/String;

    .line 122
    .line 123
    move-object v6, v7

    .line 124
    move-object v7, v8

    .line 125
    sget-wide v8, LX2/c;->y:J

    .line 126
    .line 127
    invoke-virtual/range {v3 .. v9}, Lio/flutter/embedding/engine/FlutterJNI;->spawn(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;J)Lio/flutter/embedding/engine/FlutterJNI;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    move-object v4, v1

    .line 132
    new-instance v1, LX2/c;

    .line 133
    .line 134
    move v5, v10

    .line 135
    move v6, v11

    .line 136
    invoke-direct/range {v1 .. v6}, LX2/c;-><init>(Landroid/content/Context;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/s;ZZ)V

    .line 137
    .line 138
    .line 139
    :goto_1
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    new-instance p1, LX2/g;

    .line 143
    .line 144
    invoke-direct {p1, p0, v1}, LX2/g;-><init>(LX2/i;LX2/c;)V

    .line 145
    .line 146
    .line 147
    iget-object v0, v1, LX2/c;->v:Ljava/util/HashSet;

    .line 148
    .line 149
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    return-object v1

    .line 153
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    const-string v0, "Spawn can only be called on a fully constructed FlutterEngine"

    .line 156
    .line 157
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw p1
.end method
