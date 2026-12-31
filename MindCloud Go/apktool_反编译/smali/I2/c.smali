.class public final LI2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public b:I

.field public c:I

.field public d:I

.field public final e:Landroid/media/AudioDeviceInfo;

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final i:Z

.field public final j:Z

.field public final k:Z

.field public final l:I

.field public final m:Z

.field public final n:I

.field public final o:Ljava/lang/Integer;

.field public final p:Ljava/util/LinkedHashMap;

.field public final q:LI2/b;

.field public final r:LI2/a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IIILandroid/media/AudioDeviceInfo;ZZZZZZIZIILjava/lang/Integer;Ljava/util/LinkedHashMap;)V
    .locals 1

    .line 1
    move/from16 v0, p16

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LI2/c;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, LI2/c;->b:I

    .line 9
    .line 10
    iput p4, p0, LI2/c;->c:I

    .line 11
    .line 12
    iput p5, p0, LI2/c;->d:I

    .line 13
    .line 14
    iput-object p6, p0, LI2/c;->e:Landroid/media/AudioDeviceInfo;

    .line 15
    .line 16
    iput-boolean p7, p0, LI2/c;->f:Z

    .line 17
    .line 18
    iput-boolean p8, p0, LI2/c;->g:Z

    .line 19
    .line 20
    iput-boolean p9, p0, LI2/c;->h:Z

    .line 21
    .line 22
    iput-boolean p10, p0, LI2/c;->i:Z

    .line 23
    .line 24
    iput-boolean p11, p0, LI2/c;->j:Z

    .line 25
    .line 26
    iput-boolean p12, p0, LI2/c;->k:Z

    .line 27
    .line 28
    iput p13, p0, LI2/c;->l:I

    .line 29
    .line 30
    iput-boolean p14, p0, LI2/c;->m:Z

    .line 31
    .line 32
    move/from16 p1, p15

    .line 33
    .line 34
    iput p1, p0, LI2/c;->n:I

    .line 35
    .line 36
    move-object/from16 p1, p17

    .line 37
    .line 38
    iput-object p1, p0, LI2/c;->o:Ljava/lang/Integer;

    .line 39
    .line 40
    move-object/from16 p1, p18

    .line 41
    .line 42
    iput-object p1, p0, LI2/c;->p:Ljava/util/LinkedHashMap;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    if-eq v0, p1, :cond_1

    .line 48
    .line 49
    const/4 p1, 0x2

    .line 50
    if-eq v0, p1, :cond_0

    .line 51
    .line 52
    sget-object p1, LI2/b;->l:LI2/b;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    sget-object p1, LI2/b;->m:LI2/b;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    sget-object p1, LI2/b;->l:LI2/b;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    sget-object p1, LI2/b;->k:LI2/b;

    .line 62
    .line 63
    :goto_0
    iput-object p1, p0, LI2/c;->q:LI2/b;

    .line 64
    .line 65
    sget-object p1, LI2/a;->l:LL1/g;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    sget-object p1, LI2/a;->q:LC3/b;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    new-instance p3, LK3/a;

    .line 76
    .line 77
    const/4 p4, 0x1

    .line 78
    invoke-direct {p3, p4, p1}, LK3/a;-><init>(ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_3
    invoke-virtual {p3}, LK3/a;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    invoke-virtual {p3}, LK3/a;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    move-object p4, p1

    .line 92
    check-cast p4, LI2/a;

    .line 93
    .line 94
    iget-object p4, p4, LI2/a;->k:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {p4, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p4

    .line 100
    if-eqz p4, :cond_3

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    const/4 p1, 0x0

    .line 104
    :goto_1
    check-cast p1, LI2/a;

    .line 105
    .line 106
    if-nez p1, :cond_5

    .line 107
    .line 108
    sget-object p1, LI2/a;->m:LI2/a;

    .line 109
    .line 110
    :cond_5
    iput-object p1, p0, LI2/c;->r:LI2/a;

    .line 111
    .line 112
    return-void
.end method


# virtual methods
.method public final a()LI2/c;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, LI2/c;

    .line 4
    .line 5
    iget-object v2, v0, LI2/c;->r:LI2/a;

    .line 6
    .line 7
    iget-object v3, v2, LI2/a;->k:Ljava/lang/String;

    .line 8
    .line 9
    iget v4, v0, LI2/c;->b:I

    .line 10
    .line 11
    iget v5, v0, LI2/c;->c:I

    .line 12
    .line 13
    iget v6, v0, LI2/c;->d:I

    .line 14
    .line 15
    iget-object v2, v0, LI2/c;->q:LI2/b;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result v17

    .line 21
    iget-object v2, v0, LI2/c;->o:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v7, v0, LI2/c;->p:Ljava/util/LinkedHashMap;

    .line 24
    .line 25
    move-object/from16 v18, v2

    .line 26
    .line 27
    iget-object v2, v0, LI2/c;->a:Ljava/lang/String;

    .line 28
    .line 29
    move-object/from16 v19, v7

    .line 30
    .line 31
    iget-object v7, v0, LI2/c;->e:Landroid/media/AudioDeviceInfo;

    .line 32
    .line 33
    iget-boolean v8, v0, LI2/c;->f:Z

    .line 34
    .line 35
    iget-boolean v9, v0, LI2/c;->g:Z

    .line 36
    .line 37
    iget-boolean v10, v0, LI2/c;->h:Z

    .line 38
    .line 39
    iget-boolean v11, v0, LI2/c;->i:Z

    .line 40
    .line 41
    iget-boolean v12, v0, LI2/c;->j:Z

    .line 42
    .line 43
    iget-boolean v13, v0, LI2/c;->k:Z

    .line 44
    .line 45
    iget v14, v0, LI2/c;->l:I

    .line 46
    .line 47
    iget-boolean v15, v0, LI2/c;->m:Z

    .line 48
    .line 49
    move-object/from16 v16, v1

    .line 50
    .line 51
    iget v1, v0, LI2/c;->n:I

    .line 52
    .line 53
    move-object/from16 v20, v16

    .line 54
    .line 55
    move/from16 v16, v1

    .line 56
    .line 57
    move-object/from16 v1, v20

    .line 58
    .line 59
    invoke-direct/range {v1 .. v19}, LI2/c;-><init>(Ljava/lang/String;Ljava/lang/String;IIILandroid/media/AudioDeviceInfo;ZZZZZZIZIILjava/lang/Integer;Ljava/util/LinkedHashMap;)V

    .line 60
    .line 61
    .line 62
    move-object/from16 v16, v1

    .line 63
    .line 64
    return-object v16
.end method
