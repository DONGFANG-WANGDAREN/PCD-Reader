.class public final Le0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/z;
.implements Lr0/d0;
.implements Ls0/h;


# static fields
.field public static final J:Ljava/util/regex/Pattern;

.field public static final K:Ljava/util/regex/Pattern;


# instance fields
.field public A:Lr0/y;

.field public B:[Ls0/i;

.field public C:[Le0/m;

.field public D:Lr0/n;

.field public E:Lf0/c;

.field public F:I

.field public G:Ljava/util/List;

.field public H:Z

.field public I:J

.field public final k:I

.field public final l:Lc0/k;

.field public final m:LZ/z;

.field public final n:Lg0/i;

.field public final o:Ln0/K;

.field public final p:LB2/b;

.field public final q:J

.field public final r:Lv0/o;

.field public final s:LC1/i;

.field public final t:Lr0/k0;

.field public final u:[Le0/a;

.field public final v:Ln1/k;

.field public final w:Le0/p;

.field public final x:Ljava/util/IdentityHashMap;

.field public final y:Lg0/e;

.field public final z:Lg0/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "CC([1-4])=(.+)"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Le0/b;->J:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "([1-4])=lang:(\\w+)(,.+)?"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Le0/b;->K:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(ILf0/c;LB2/b;ILc0/k;LZ/z;Lg0/i;Lg0/e;Ln0/K;Lg0/e;JLv0/o;LC1/i;Ln1/k;Le0/d;Lc0/m;)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p7

    move-object/from16 v5, p14

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move/from16 v6, p1

    .line 2
    iput v6, v0, Le0/b;->k:I

    .line 3
    iput-object v1, v0, Le0/b;->E:Lf0/c;

    move-object/from16 v6, p3

    .line 4
    iput-object v6, v0, Le0/b;->p:LB2/b;

    .line 5
    iput v2, v0, Le0/b;->F:I

    .line 6
    iput-object v3, v0, Le0/b;->l:Lc0/k;

    move-object/from16 v6, p6

    .line 7
    iput-object v6, v0, Le0/b;->m:LZ/z;

    .line 8
    iput-object v4, v0, Le0/b;->n:Lg0/i;

    move-object/from16 v6, p8

    .line 9
    iput-object v6, v0, Le0/b;->z:Lg0/e;

    move-object/from16 v6, p9

    .line 10
    iput-object v6, v0, Le0/b;->o:Ln0/K;

    move-object/from16 v6, p10

    .line 11
    iput-object v6, v0, Le0/b;->y:Lg0/e;

    move-wide/from16 v6, p11

    .line 12
    iput-wide v6, v0, Le0/b;->q:J

    move-object/from16 v6, p13

    .line 13
    iput-object v6, v0, Le0/b;->r:Lv0/o;

    .line 14
    iput-object v5, v0, Le0/b;->s:LC1/i;

    move-object/from16 v6, p15

    .line 15
    iput-object v6, v0, Le0/b;->v:Ln1/k;

    const/4 v7, 0x1

    .line 16
    iput-boolean v7, v0, Le0/b;->H:Z

    .line 17
    new-instance v8, Le0/p;

    move-object/from16 v9, p16

    invoke-direct {v8, v1, v9, v5}, Le0/p;-><init>(Lf0/c;Le0/d;LC1/i;)V

    iput-object v8, v0, Le0/b;->w:Le0/p;

    const/4 v5, 0x0

    .line 18
    new-array v8, v5, [Ls0/i;

    .line 19
    iput-object v8, v0, Le0/b;->B:[Ls0/i;

    .line 20
    new-array v8, v5, [Le0/m;

    iput-object v8, v0, Le0/b;->C:[Le0/m;

    .line 21
    new-instance v8, Ljava/util/IdentityHashMap;

    invoke-direct {v8}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object v8, v0, Le0/b;->x:Ljava/util/IdentityHashMap;

    .line 22
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    new-instance v6, Lr0/n;

    sget-object v8, Lv2/I;->l:Lv2/G;

    .line 24
    sget-object v8, Lv2/a0;->o:Lv2/a0;

    .line 25
    invoke-direct {v6, v8, v8}, Lr0/n;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 26
    iput-object v6, v0, Le0/b;->D:Lr0/n;

    .line 27
    invoke-virtual {v1, v2}, Lf0/c;->b(I)Lf0/h;

    move-result-object v1

    .line 28
    iget-object v2, v1, Lf0/h;->d:Ljava/util/List;

    iput-object v2, v0, Le0/b;->G:Ljava/util/List;

    .line 29
    iget-object v1, v1, Lf0/h;->c:Ljava/util/List;

    .line 30
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v6

    .line 31
    new-instance v8, Ljava/util/HashMap;

    invoke-static {v6}, Lv2/r;->a(I)I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/HashMap;-><init>(I)V

    .line 32
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    new-instance v10, Landroid/util/SparseArray;

    invoke-direct {v10, v6}, Landroid/util/SparseArray;-><init>(I)V

    move v11, v5

    :goto_0
    if-ge v11, v6, :cond_0

    .line 34
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lf0/a;

    iget-wide v12, v12, Lf0/a;->a:J

    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v8, v12, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 36
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    invoke-virtual {v10, v11, v12}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_0

    :cond_0
    move v11, v5

    :goto_1
    const/4 v12, -0x1

    if-ge v11, v6, :cond_6

    .line 39
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lf0/a;

    .line 40
    iget-object v14, v13, Lf0/a;->e:Ljava/util/List;

    iget-object v15, v13, Lf0/a;->f:Ljava/util/List;

    move/from16 p1, v7

    .line 41
    const-string v7, "http://dashif.org/guidelines/trickmode"

    invoke-static {v7, v14}, Le0/b;->d(Ljava/lang/String;Ljava/util/List;)Lf0/f;

    move-result-object v14

    if-nez v14, :cond_1

    .line 42
    invoke-static {v7, v15}, Le0/b;->d(Ljava/lang/String;Ljava/util/List;)Lf0/f;

    move-result-object v14

    :cond_1
    if-eqz v14, :cond_2

    .line 43
    iget-object v7, v14, Lf0/f;->b:Ljava/lang/String;

    invoke-static {v7}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v16

    .line 44
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    if-eqz v7, :cond_2

    .line 45
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v14

    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lf0/a;

    invoke-static {v13, v14}, Le0/b;->a(Lf0/a;Lf0/a;)Z

    move-result v14

    if-eqz v14, :cond_2

    .line 46
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_2

    :cond_2
    move v7, v11

    :goto_2
    if-ne v7, v11, :cond_4

    .line 47
    const-string v14, "urn:mpeg:dash:adaptation-set-switching:2016"

    invoke-static {v14, v15}, Le0/b;->d(Ljava/lang/String;Ljava/util/List;)Lf0/f;

    move-result-object v14

    if-eqz v14, :cond_4

    .line 48
    iget-object v14, v14, Lf0/f;->b:Ljava/lang/String;

    sget-object v15, LX/G;->a:Ljava/lang/String;

    .line 49
    const-string v15, ","

    invoke-virtual {v14, v15, v12}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v12

    .line 50
    array-length v14, v12

    move v15, v5

    :goto_3
    if-ge v15, v14, :cond_4

    aget-object v16, v12, v15

    .line 51
    invoke-static/range {v16 .. v16}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v8, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    if-eqz v5, :cond_3

    move-object/from16 p2, v5

    .line 52
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lf0/a;

    .line 53
    invoke-static {v13, v5}, Le0/b;->a(Lf0/a;Lf0/a;)Z

    move-result v5

    if-eqz v5, :cond_3

    .line 54
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static {v7, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    move v7, v5

    :cond_3
    add-int/lit8 v15, v15, 0x1

    const/4 v5, 0x0

    goto :goto_3

    :cond_4
    if-eq v7, v11, :cond_5

    .line 55
    invoke-virtual {v10, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 56
    invoke-virtual {v10, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    .line 57
    invoke-interface {v7, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 58
    invoke-virtual {v10, v11, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 59
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v11, v11, 0x1

    move/from16 v7, p1

    const/4 v5, 0x0

    goto/16 :goto_1

    :cond_6
    move/from16 p1, v7

    .line 60
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v5

    new-array v6, v5, [[I

    const/4 v7, 0x0

    :goto_4
    if-ge v7, v5, :cond_7

    .line 61
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Collection;

    invoke-static {v8}, Lw1/g;->o(Ljava/util/Collection;)[I

    move-result-object v8

    aput-object v8, v6, v7

    .line 62
    invoke-static {v8}, Ljava/util/Arrays;->sort([I)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_4

    .line 63
    :cond_7
    new-array v7, v5, [Z

    .line 64
    new-array v8, v5, [[LU/p;

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_5
    if-ge v9, v5, :cond_10

    .line 65
    aget-object v11, v6, v9

    .line 66
    array-length v13, v11

    const/4 v14, 0x0

    :goto_6
    if-ge v14, v13, :cond_a

    aget v15, v11, v14

    .line 67
    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lf0/a;

    iget-object v15, v15, Lf0/a;->c:Ljava/util/List;

    move-object/from16 v16, v6

    const/4 v12, 0x0

    .line 68
    :goto_7
    invoke-interface {v15}, Ljava/util/List;->size()I

    move-result v6

    if-ge v12, v6, :cond_9

    .line 69
    invoke-interface {v15, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lf0/m;

    .line 70
    iget-object v6, v6, Lf0/m;->n:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_8

    .line 71
    aput-boolean p1, v7, v9

    add-int/lit8 v10, v10, 0x1

    goto :goto_8

    :cond_8
    add-int/lit8 v12, v12, 0x1

    goto :goto_7

    :cond_9
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v6, v16

    const/4 v12, -0x1

    goto :goto_6

    :cond_a
    move-object/from16 v16, v6

    .line 72
    :goto_8
    aget-object v6, v16, v9

    .line 73
    array-length v11, v6

    const/4 v12, 0x0

    :goto_9
    if-ge v12, v11, :cond_e

    aget v13, v6, v12

    .line 74
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lf0/a;

    .line 75
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lf0/a;

    iget-object v13, v13, Lf0/a;->d:Ljava/util/List;

    move-object/from16 p4, v6

    const/4 v15, 0x0

    .line 76
    :goto_a
    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v6

    if-ge v15, v6, :cond_d

    .line 77
    invoke-interface {v13, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lf0/f;

    move-object/from16 v17, v7

    .line 78
    const-string v7, "urn:scte:dash:cc:cea-608:2015"

    move-object/from16 p6, v8

    iget-object v8, v6, Lf0/f;->a:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_b

    .line 79
    new-instance v7, LU/o;

    invoke-direct {v7}, LU/o;-><init>()V

    const-string v8, "application/cea-608"

    .line 80
    invoke-static {v8}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v7, LU/o;->m:Ljava/lang/String;

    .line 81
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v11, v14, Lf0/a;->a:J

    invoke-virtual {v8, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v11, ":cea608"

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 82
    iput-object v8, v7, LU/o;->a:Ljava/lang/String;

    .line 83
    new-instance v8, LU/p;

    invoke-direct {v8, v7}, LU/p;-><init>(LU/o;)V

    .line 84
    sget-object v7, Le0/b;->J:Ljava/util/regex/Pattern;

    invoke-static {v6, v7, v8}, Le0/b;->h(Lf0/f;Ljava/util/regex/Pattern;LU/p;)[LU/p;

    move-result-object v6

    goto :goto_b

    .line 85
    :cond_b
    const-string v7, "urn:scte:dash:cc:cea-708:2015"

    iget-object v8, v6, Lf0/f;->a:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_c

    .line 86
    new-instance v7, LU/o;

    invoke-direct {v7}, LU/o;-><init>()V

    const-string v8, "application/cea-708"

    .line 87
    invoke-static {v8}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v7, LU/o;->m:Ljava/lang/String;

    .line 88
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v11, v14, Lf0/a;->a:J

    invoke-virtual {v8, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v11, ":cea708"

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 89
    iput-object v8, v7, LU/o;->a:Ljava/lang/String;

    .line 90
    new-instance v8, LU/p;

    invoke-direct {v8, v7}, LU/p;-><init>(LU/o;)V

    .line 91
    sget-object v7, Le0/b;->K:Ljava/util/regex/Pattern;

    invoke-static {v6, v7, v8}, Le0/b;->h(Lf0/f;Ljava/util/regex/Pattern;LU/p;)[LU/p;

    move-result-object v6

    goto :goto_b

    :cond_c
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v8, p6

    move-object/from16 v7, v17

    goto/16 :goto_a

    :cond_d
    move-object/from16 v17, v7

    move-object/from16 p6, v8

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v6, p4

    goto/16 :goto_9

    :cond_e
    move-object/from16 v17, v7

    move-object/from16 p6, v8

    const/4 v6, 0x0

    .line 92
    new-array v7, v6, [LU/p;

    move-object v6, v7

    .line 93
    :goto_b
    aput-object v6, p6, v9

    .line 94
    array-length v6, v6

    if-eqz v6, :cond_f

    add-int/lit8 v10, v10, 0x1

    :cond_f
    add-int/lit8 v9, v9, 0x1

    move-object/from16 v8, p6

    move-object/from16 v6, v16

    move-object/from16 v7, v17

    const/4 v12, -0x1

    goto/16 :goto_5

    :cond_10
    move-object/from16 v16, v6

    move-object/from16 v17, v7

    move-object/from16 p6, v8

    add-int/2addr v10, v5

    .line 95
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    add-int/2addr v6, v10

    .line 96
    new-array v7, v6, [LU/U;

    .line 97
    new-array v6, v6, [Le0/a;

    const/4 v8, 0x0

    const/4 v9, 0x0

    .line 98
    :goto_c
    const-string v10, "application/x-emsg"

    if-ge v8, v5, :cond_18

    .line 99
    aget-object v11, v16, v8

    .line 100
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 101
    array-length v13, v11

    const/4 v14, 0x0

    :goto_d
    if-ge v14, v13, :cond_11

    aget v15, v11, v14

    .line 102
    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lf0/a;

    iget-object v15, v15, Lf0/a;->c:Ljava/util/List;

    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    add-int/lit8 v14, v14, 0x1

    goto :goto_d

    .line 103
    :cond_11
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-result v13

    new-array v14, v13, [LU/p;

    const/4 v15, 0x0

    :goto_e
    if-ge v15, v13, :cond_12

    .line 104
    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v18

    move/from16 p1, v5

    move-object/from16 v5, v18

    check-cast v5, Lf0/m;

    iget-object v5, v5, Lf0/m;->k:LU/p;

    move/from16 p12, v9

    .line 105
    invoke-virtual {v5}, LU/p;->a()LU/o;

    move-result-object v9

    .line 106
    invoke-interface {v4, v5}, Lg0/i;->c(LU/p;)I

    move-result v5

    .line 107
    iput v5, v9, LU/o;->N:I

    .line 108
    new-instance v5, LU/p;

    invoke-direct {v5, v9}, LU/p;-><init>(LU/o;)V

    .line 109
    aput-object v5, v14, v15

    add-int/lit8 v15, v15, 0x1

    move/from16 v5, p1

    move/from16 v9, p12

    goto :goto_e

    :cond_12
    move/from16 p1, v5

    move/from16 p12, v9

    const/4 v5, 0x0

    .line 110
    aget v9, v11, v5

    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lf0/a;

    .line 111
    iget-wide v12, v5, Lf0/a;->a:J

    const-wide/16 v18, -0x1

    cmp-long v9, v12, v18

    if-eqz v9, :cond_13

    .line 112
    invoke-static {v12, v13}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v9

    goto :goto_f

    .line 113
    :cond_13
    const-string v9, "unset:"

    .line 114
    invoke-static {v8, v9}, LA2/j;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v9

    :goto_f
    add-int/lit8 v12, p12, 0x1

    .line 115
    aget-boolean v13, v17, v8

    if-eqz v13, :cond_14

    add-int/lit8 v13, p12, 0x2

    goto :goto_10

    :cond_14
    move v13, v12

    const/4 v12, -0x1

    .line 116
    :goto_10
    aget-object v15, p6, v8

    array-length v15, v15

    if-eqz v15, :cond_15

    add-int/lit8 v15, v13, 0x1

    goto :goto_11

    :cond_15
    move v15, v13

    const/4 v13, -0x1

    .line 117
    :goto_11
    invoke-static {v3, v14}, Le0/b;->g(Lc0/k;[LU/p;)V

    move-object/from16 v18, v1

    .line 118
    new-instance v1, LU/U;

    invoke-direct {v1, v9, v14}, LU/U;-><init>(Ljava/lang/String;[LU/p;)V

    aput-object v1, v7, p12

    .line 119
    iget v1, v5, Lf0/a;->b:I

    .line 120
    new-instance v5, Le0/a;

    .line 121
    sget-object v14, Lv2/I;->l:Lv2/G;

    .line 122
    sget-object v14, Lv2/a0;->o:Lv2/a0;

    const/16 v19, 0x0

    const/16 v20, -0x1

    move/from16 p9, v1

    move-object/from16 p8, v5

    move-object/from16 p11, v11

    move/from16 p13, v12

    move/from16 p14, v13

    move-object/from16 p16, v14

    move/from16 p10, v19

    move/from16 p15, v20

    .line 123
    invoke-direct/range {p8 .. p16}, Le0/a;-><init>(II[IIIIILv2/I;)V

    move-object/from16 v11, p8

    move-object/from16 v5, p11

    move/from16 v1, p12

    .line 124
    aput-object v11, v6, v1

    const/4 v11, -0x1

    if-eq v12, v11, :cond_16

    .line 125
    const-string v11, ":emsg"

    .line 126
    invoke-static {v9, v11}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    move/from16 p12, v1

    .line 127
    new-instance v1, LU/o;

    invoke-direct {v1}, LU/o;-><init>()V

    .line 128
    iput-object v11, v1, LU/o;->a:Ljava/lang/String;

    .line 129
    invoke-static {v10}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    iput-object v10, v1, LU/o;->m:Ljava/lang/String;

    .line 130
    new-instance v10, LU/p;

    invoke-direct {v10, v1}, LU/p;-><init>(LU/o;)V

    .line 131
    new-instance v1, LU/U;

    filled-new-array {v10}, [LU/p;

    move-result-object v10

    invoke-direct {v1, v11, v10}, LU/U;-><init>(Ljava/lang/String;[LU/p;)V

    aput-object v1, v7, v12

    .line 132
    new-instance v1, Le0/a;

    const/4 v10, -0x1

    const/4 v11, -0x1

    const/16 v19, 0x5

    const/16 v20, 0x1

    const/16 v21, -0x1

    move-object/from16 p8, v1

    move-object/from16 p11, v5

    move/from16 p14, v10

    move/from16 p15, v11

    move-object/from16 p16, v14

    move/from16 p9, v19

    move/from16 p10, v20

    move/from16 p13, v21

    .line 133
    invoke-direct/range {p8 .. p16}, Le0/a;-><init>(II[IIIIILv2/I;)V

    move-object/from16 v10, p8

    move/from16 v1, p12

    .line 134
    aput-object v10, v6, v12

    const/4 v11, -0x1

    :cond_16
    if-eq v13, v11, :cond_17

    .line 135
    const-string v10, ":cc"

    .line 136
    invoke-static {v9, v10}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 137
    aget-object v10, p6, v8

    .line 138
    invoke-static {v10}, Lv2/I;->k([Ljava/lang/Object;)Lv2/a0;

    move-result-object v10

    .line 139
    new-instance v12, Le0/a;

    const/4 v14, -0x1

    const/16 v19, -0x1

    const/16 v20, 0x3

    const/16 v21, 0x1

    const/16 v22, -0x1

    move/from16 p12, v1

    move-object/from16 p11, v5

    move-object/from16 p16, v10

    move-object/from16 p8, v12

    move/from16 p14, v14

    move/from16 p15, v19

    move/from16 p9, v20

    move/from16 p10, v21

    move/from16 p13, v22

    invoke-direct/range {p8 .. p16}, Le0/a;-><init>(II[IIIIILv2/I;)V

    move-object/from16 v1, p8

    .line 140
    aput-object v1, v6, v13

    .line 141
    aget-object v1, p6, v8

    invoke-static {v3, v1}, Le0/b;->g(Lc0/k;[LU/p;)V

    .line 142
    new-instance v1, LU/U;

    aget-object v5, p6, v8

    invoke-direct {v1, v9, v5}, LU/U;-><init>(Ljava/lang/String;[LU/p;)V

    aput-object v1, v7, v13

    :cond_17
    add-int/lit8 v8, v8, 0x1

    move/from16 v5, p1

    move v9, v15

    move-object/from16 v1, v18

    goto/16 :goto_c

    :cond_18
    move v1, v9

    const/4 v1, 0x0

    .line 143
    :goto_12
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_19

    .line 144
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf0/g;

    .line 145
    new-instance v4, LU/o;

    invoke-direct {v4}, LU/o;-><init>()V

    .line 146
    invoke-virtual {v3}, Lf0/g;->a()Ljava/lang/String;

    move-result-object v5

    .line 147
    iput-object v5, v4, LU/o;->a:Ljava/lang/String;

    .line 148
    invoke-static {v10}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, LU/o;->m:Ljava/lang/String;

    .line 149
    new-instance v5, LU/p;

    invoke-direct {v5, v4}, LU/p;-><init>(LU/o;)V

    .line 150
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Lf0/g;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ":"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 151
    new-instance v4, LU/U;

    filled-new-array {v5}, [LU/p;

    move-result-object v5

    invoke-direct {v4, v3, v5}, LU/U;-><init>(Ljava/lang/String;[LU/p;)V

    aput-object v4, v7, v9

    add-int/lit8 v3, v9, 0x1

    .line 152
    new-instance v4, Le0/a;

    const/4 v5, 0x0

    new-array v8, v5, [I

    .line 153
    sget-object v11, Lv2/I;->l:Lv2/G;

    .line 154
    sget-object v11, Lv2/a0;->o:Lv2/a0;

    const/4 v12, 0x5

    const/4 v13, 0x2

    const/4 v14, -0x1

    const/4 v15, -0x1

    const/16 v16, -0x1

    move/from16 p14, v1

    move-object/from16 p7, v4

    move-object/from16 p10, v8

    move-object/from16 p15, v11

    move/from16 p8, v12

    move/from16 p9, v13

    move/from16 p11, v14

    move/from16 p12, v15

    move/from16 p13, v16

    .line 155
    invoke-direct/range {p7 .. p15}, Le0/a;-><init>(II[IIIIILv2/I;)V

    .line 156
    aput-object v4, v6, v9

    add-int/lit8 v1, v1, 0x1

    move v9, v3

    goto :goto_12

    .line 157
    :cond_19
    new-instance v1, Lr0/k0;

    invoke-direct {v1, v7}, Lr0/k0;-><init>([LU/U;)V

    invoke-static {v1, v6}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v1

    .line 158
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Lr0/k0;

    iput-object v2, v0, Le0/b;->t:Lr0/k0;

    .line 159
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, [Le0/a;

    iput-object v1, v0, Le0/b;->u:[Le0/a;

    return-void
.end method

.method public static a(Lf0/a;Lf0/a;)Z
    .locals 3

    .line 1
    iget v0, p0, Lf0/a;->b:I

    .line 2
    .line 3
    iget-object p0, p0, Lf0/a;->c:Ljava/util/List;

    .line 4
    .line 5
    iget v1, p1, Lf0/a;->b:I

    .line 6
    .line 7
    iget-object p1, p1, Lf0/a;->c:Ljava/util/List;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lf0/m;

    .line 31
    .line 32
    iget-object p0, p0, Lf0/m;->k:LU/p;

    .line 33
    .line 34
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lf0/m;

    .line 39
    .line 40
    iget-object p1, p1, Lf0/m;->k:LU/p;

    .line 41
    .line 42
    iget v0, p0, LU/p;->f:I

    .line 43
    .line 44
    and-int/lit16 v0, v0, -0x4001

    .line 45
    .line 46
    iget v1, p1, LU/p;->f:I

    .line 47
    .line 48
    and-int/lit16 v1, v1, -0x4001

    .line 49
    .line 50
    iget-object p0, p0, LU/p;->d:Ljava/lang/String;

    .line 51
    .line 52
    iget-object p1, p1, LU/p;->d:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_2

    .line 59
    .line 60
    if-ne v0, v1, :cond_2

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    :goto_0
    return v2

    .line 64
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 65
    return p0
.end method

.method public static d(Ljava/lang/String;Ljava/util/List;)Lf0/f;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lf0/f;

    .line 13
    .line 14
    iget-object v2, v1, Lf0/f;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method public static g(Lc0/k;[LU/p;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_2

    .line 4
    .line 5
    aget-object v1, p1, v0

    .line 6
    .line 7
    iget-object v2, p0, Lc0/k;->m:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LU/m;

    .line 10
    .line 11
    iget-boolean v3, v2, LU/m;->a:Z

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    iget-object v3, v2, LU/m;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v3, LL1/g;

    .line 18
    .line 19
    invoke-virtual {v3, v1}, LL1/g;->b(LU/p;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, LU/p;->a()LU/o;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-object v4, v1, LU/p;->k:Ljava/lang/String;

    .line 30
    .line 31
    const-string v5, "application/x-media3-cues"

    .line 32
    .line 33
    invoke-static {v5}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    iput-object v5, v3, LU/o;->m:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v2, v2, LU/m;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, LL1/g;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, LL1/g;->c(LU/p;)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    iput v2, v3, LU/o;->K:I

    .line 48
    .line 49
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    iget-object v1, v1, LU/p;->n:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    if-eqz v4, :cond_0

    .line 60
    .line 61
    const-string v1, " "

    .line 62
    .line 63
    invoke-virtual {v1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    const-string v1, ""

    .line 69
    .line 70
    :goto_1
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iput-object v1, v3, LU/o;->j:Ljava/lang/String;

    .line 78
    .line 79
    const-wide v1, 0x7fffffffffffffffL

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    iput-wide v1, v3, LU/o;->r:J

    .line 85
    .line 86
    new-instance v1, LU/p;

    .line 87
    .line 88
    invoke-direct {v1, v3}, LU/p;-><init>(LU/o;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    aput-object v1, p1, v0

    .line 92
    .line 93
    add-int/lit8 v0, v0, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    return-void
.end method

.method public static h(Lf0/f;Ljava/util/regex/Pattern;LU/p;)[LU/p;
    .locals 7

    .line 1
    iget-object p0, p0, Lf0/f;->b:Ljava/lang/String;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    filled-new-array {p2}, [LU/p;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    const-string v1, ";"

    .line 14
    .line 15
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    array-length v0, p0

    .line 20
    new-array v0, v0, [LU/p;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    array-length v2, p0

    .line 24
    if-ge v1, v2, :cond_2

    .line 25
    .line 26
    aget-object v2, p0, v1

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    filled-new-array {p2}, [LU/p;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_1
    const/4 v3, 0x1

    .line 44
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-virtual {p2}, LU/p;->a()LU/o;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    new-instance v5, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    iget-object v6, p2, LU/p;->a:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v6, ":"

    .line 67
    .line 68
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    iput-object v5, v4, LU/o;->a:Ljava/lang/String;

    .line 79
    .line 80
    iput v3, v4, LU/o;->J:I

    .line 81
    .line 82
    const/4 v3, 0x2

    .line 83
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iput-object v2, v4, LU/o;->d:Ljava/lang/String;

    .line 88
    .line 89
    new-instance v2, LU/p;

    .line 90
    .line 91
    invoke-direct {v2, v4}, LU/p;-><init>(LU/o;)V

    .line 92
    .line 93
    .line 94
    aput-object v2, v0, v1

    .line 95
    .line 96
    add-int/lit8 v1, v1, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_2
    return-object v0
.end method


# virtual methods
.method public final b(JLb0/o0;)J
    .locals 6

    .line 1
    iget-object v0, p0, Le0/b;->B:[Ls0/i;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    iget v4, v3, Ls0/i;->k:I

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    if-ne v4, v5, :cond_0

    .line 13
    .line 14
    iget-object v0, v3, Ls0/i;->o:Ls0/j;

    .line 15
    .line 16
    invoke-interface {v0, p1, p2, p3}, Ls0/j;->b(JLb0/o0;)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    return-wide p1

    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-wide p1
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Le0/b;->D:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/n;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final f([II)I
    .locals 4

    .line 1
    aget p2, p1, p2

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-object v1, p0, Le0/b;->u:[Le0/a;

    .line 8
    .line 9
    aget-object p2, v1, p2

    .line 10
    .line 11
    iget p2, p2, Le0/a;->e:I

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    array-length v3, p1

    .line 15
    if-ge v2, v3, :cond_2

    .line 16
    .line 17
    aget v3, p1, v2

    .line 18
    .line 19
    if-ne v3, p2, :cond_1

    .line 20
    .line 21
    aget-object v3, v1, v3

    .line 22
    .line 23
    iget v3, v3, Le0/a;->c:I

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    return v2

    .line 28
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    :goto_1
    return v0
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-object v0, p0, Le0/b;->D:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/n;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final j()J
    .locals 6

    .line 1
    iget-object v0, p0, Le0/b;->B:[Ls0/i;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    :try_start_0
    iget-boolean v5, v4, Ls0/i;->H:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    iput-boolean v2, v4, Ls0/i;->H:Z

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    iget-wide v0, p0, Le0/b;->I:J

    .line 20
    .line 21
    return-wide v0

    .line 22
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    iput-boolean v2, v4, Ls0/i;->H:Z

    .line 27
    .line 28
    throw v0

    .line 29
    :cond_1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    return-wide v0
.end method

.method public final l()Lr0/k0;
    .locals 1

    .line 1
    iget-object v0, p0, Le0/b;->t:Lr0/k0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m(Lr0/y;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Le0/b;->A:Lr0/y;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lr0/y;->e(Lr0/z;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n([Lu0/r;[Z[Lr0/c0;[ZJ)J
    .locals 34

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    array-length v0, v15

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    array-length v3, v15

    .line 11
    const/4 v4, -0x1

    .line 12
    if-ge v2, v3, :cond_1

    .line 13
    .line 14
    aget-object v3, v15, v2

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    iget-object v4, v5, Le0/b;->t:Lr0/k0;

    .line 19
    .line 20
    invoke-interface {v3}, Lu0/r;->j()LU/U;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v4, v3}, Lr0/k0;->b(LU/U;)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    aput v3, v0, v2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    aput v4, v0, v2

    .line 32
    .line 33
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move v2, v1

    .line 37
    :goto_2
    array-length v3, v15

    .line 38
    const/4 v14, 0x0

    .line 39
    if-ge v2, v3, :cond_6

    .line 40
    .line 41
    aget-object v3, v15, v2

    .line 42
    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    aget-boolean v3, p2, v2

    .line 46
    .line 47
    if-nez v3, :cond_5

    .line 48
    .line 49
    :cond_2
    aget-object v3, p3, v2

    .line 50
    .line 51
    instance-of v6, v3, Ls0/i;

    .line 52
    .line 53
    if-eqz v6, :cond_3

    .line 54
    .line 55
    check-cast v3, Ls0/i;

    .line 56
    .line 57
    invoke-virtual {v3, v5}, Ls0/i;->C(Le0/b;)V

    .line 58
    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    instance-of v6, v3, Ls0/g;

    .line 62
    .line 63
    if-eqz v6, :cond_4

    .line 64
    .line 65
    check-cast v3, Ls0/g;

    .line 66
    .line 67
    iget-object v6, v3, Ls0/g;->o:Ls0/i;

    .line 68
    .line 69
    iget-object v7, v6, Ls0/i;->n:[Z

    .line 70
    .line 71
    iget v3, v3, Ls0/g;->m:I

    .line 72
    .line 73
    aget-boolean v7, v7, v3

    .line 74
    .line 75
    invoke-static {v7}, La/a;->u(Z)V

    .line 76
    .line 77
    .line 78
    iget-object v6, v6, Ls0/i;->n:[Z

    .line 79
    .line 80
    aput-boolean v1, v6, v3

    .line 81
    .line 82
    :cond_4
    :goto_3
    aput-object v14, p3, v2

    .line 83
    .line 84
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_6
    move v2, v1

    .line 88
    :goto_4
    array-length v3, v15

    .line 89
    const/4 v6, 0x1

    .line 90
    if-ge v2, v3, :cond_c

    .line 91
    .line 92
    aget-object v3, p3, v2

    .line 93
    .line 94
    instance-of v7, v3, Lr0/q;

    .line 95
    .line 96
    if-nez v7, :cond_7

    .line 97
    .line 98
    instance-of v3, v3, Ls0/g;

    .line 99
    .line 100
    if-eqz v3, :cond_b

    .line 101
    .line 102
    :cond_7
    invoke-virtual {v5, v0, v2}, Le0/b;->f([II)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-ne v3, v4, :cond_8

    .line 107
    .line 108
    aget-object v3, p3, v2

    .line 109
    .line 110
    instance-of v3, v3, Lr0/q;

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_8
    aget-object v7, p3, v2

    .line 114
    .line 115
    instance-of v8, v7, Ls0/g;

    .line 116
    .line 117
    if-eqz v8, :cond_9

    .line 118
    .line 119
    check-cast v7, Ls0/g;

    .line 120
    .line 121
    iget-object v7, v7, Ls0/g;->k:Ls0/i;

    .line 122
    .line 123
    aget-object v3, p3, v3

    .line 124
    .line 125
    if-ne v7, v3, :cond_9

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_9
    move v6, v1

    .line 129
    :goto_5
    move v3, v6

    .line 130
    :goto_6
    if-nez v3, :cond_b

    .line 131
    .line 132
    aget-object v3, p3, v2

    .line 133
    .line 134
    instance-of v6, v3, Ls0/g;

    .line 135
    .line 136
    if-eqz v6, :cond_a

    .line 137
    .line 138
    check-cast v3, Ls0/g;

    .line 139
    .line 140
    iget-object v6, v3, Ls0/g;->o:Ls0/i;

    .line 141
    .line 142
    iget-object v7, v6, Ls0/i;->n:[Z

    .line 143
    .line 144
    iget v3, v3, Ls0/g;->m:I

    .line 145
    .line 146
    aget-boolean v7, v7, v3

    .line 147
    .line 148
    invoke-static {v7}, La/a;->u(Z)V

    .line 149
    .line 150
    .line 151
    iget-object v6, v6, Ls0/i;->n:[Z

    .line 152
    .line 153
    aput-boolean v1, v6, v3

    .line 154
    .line 155
    :cond_a
    aput-object v14, p3, v2

    .line 156
    .line 157
    :cond_b
    add-int/lit8 v2, v2, 0x1

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_c
    move v2, v1

    .line 161
    :goto_7
    array-length v3, v15

    .line 162
    if-ge v2, v3, :cond_19

    .line 163
    .line 164
    aget-object v23, v15, v2

    .line 165
    .line 166
    if-nez v23, :cond_d

    .line 167
    .line 168
    move-object/from16 v4, p3

    .line 169
    .line 170
    move-object/from16 v33, v0

    .line 171
    .line 172
    move v6, v1

    .line 173
    move/from16 v16, v2

    .line 174
    .line 175
    move-wide/from16 v0, p5

    .line 176
    .line 177
    goto/16 :goto_e

    .line 178
    .line 179
    :cond_d
    aget-object v3, p3, v2

    .line 180
    .line 181
    if-nez v3, :cond_17

    .line 182
    .line 183
    aput-boolean v6, p4, v2

    .line 184
    .line 185
    aget v3, v0, v2

    .line 186
    .line 187
    iget-object v7, v5, Le0/b;->u:[Le0/a;

    .line 188
    .line 189
    aget-object v3, v7, v3

    .line 190
    .line 191
    iget v7, v3, Le0/a;->c:I

    .line 192
    .line 193
    if-nez v7, :cond_16

    .line 194
    .line 195
    iget v7, v3, Le0/a;->f:I

    .line 196
    .line 197
    if-eq v7, v4, :cond_e

    .line 198
    .line 199
    move/from16 v29, v6

    .line 200
    .line 201
    goto :goto_8

    .line 202
    :cond_e
    move/from16 v29, v1

    .line 203
    .line 204
    :goto_8
    if-eqz v29, :cond_f

    .line 205
    .line 206
    iget-object v8, v5, Le0/b;->t:Lr0/k0;

    .line 207
    .line 208
    invoke-virtual {v8, v7}, Lr0/k0;->a(I)LU/U;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    move v8, v6

    .line 213
    goto :goto_9

    .line 214
    :cond_f
    move v8, v1

    .line 215
    move-object v7, v14

    .line 216
    :goto_9
    iget v9, v3, Le0/a;->g:I

    .line 217
    .line 218
    if-eq v9, v4, :cond_10

    .line 219
    .line 220
    iget-object v10, v5, Le0/b;->u:[Le0/a;

    .line 221
    .line 222
    aget-object v9, v10, v9

    .line 223
    .line 224
    iget-object v9, v9, Le0/a;->h:Lv2/I;

    .line 225
    .line 226
    goto :goto_a

    .line 227
    :cond_10
    sget-object v9, Lv2/I;->l:Lv2/G;

    .line 228
    .line 229
    sget-object v9, Lv2/a0;->o:Lv2/a0;

    .line 230
    .line 231
    :goto_a
    invoke-virtual {v9}, Ljava/util/AbstractCollection;->size()I

    .line 232
    .line 233
    .line 234
    move-result v10

    .line 235
    add-int/2addr v10, v8

    .line 236
    new-array v8, v10, [LU/p;

    .line 237
    .line 238
    new-array v10, v10, [I

    .line 239
    .line 240
    if-eqz v29, :cond_11

    .line 241
    .line 242
    iget-object v7, v7, LU/U;->d:[LU/p;

    .line 243
    .line 244
    aget-object v7, v7, v1

    .line 245
    .line 246
    aput-object v7, v8, v1

    .line 247
    .line 248
    const/4 v7, 0x5

    .line 249
    aput v7, v10, v1

    .line 250
    .line 251
    move v7, v6

    .line 252
    goto :goto_b

    .line 253
    :cond_11
    move v7, v1

    .line 254
    :goto_b
    new-instance v11, Ljava/util/ArrayList;

    .line 255
    .line 256
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 257
    .line 258
    .line 259
    move v12, v1

    .line 260
    :goto_c
    invoke-virtual {v9}, Ljava/util/AbstractCollection;->size()I

    .line 261
    .line 262
    .line 263
    move-result v13

    .line 264
    if-ge v12, v13, :cond_12

    .line 265
    .line 266
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v13

    .line 270
    check-cast v13, LU/p;

    .line 271
    .line 272
    aput-object v13, v8, v7

    .line 273
    .line 274
    const/16 v16, 0x3

    .line 275
    .line 276
    aput v16, v10, v7

    .line 277
    .line 278
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    add-int/2addr v7, v6

    .line 282
    add-int/lit8 v12, v12, 0x1

    .line 283
    .line 284
    goto :goto_c

    .line 285
    :cond_12
    iget-object v7, v5, Le0/b;->E:Lf0/c;

    .line 286
    .line 287
    iget-boolean v7, v7, Lf0/c;->d:Z

    .line 288
    .line 289
    if-eqz v7, :cond_13

    .line 290
    .line 291
    if-eqz v29, :cond_13

    .line 292
    .line 293
    iget-object v7, v5, Le0/b;->w:Le0/p;

    .line 294
    .line 295
    new-instance v9, Le0/o;

    .line 296
    .line 297
    iget-object v12, v7, Le0/p;->k:LC1/i;

    .line 298
    .line 299
    invoke-direct {v9, v7, v12}, Le0/o;-><init>(Le0/p;LC1/i;)V

    .line 300
    .line 301
    .line 302
    move-object/from16 v31, v9

    .line 303
    .line 304
    goto :goto_d

    .line 305
    :cond_13
    move-object/from16 v31, v14

    .line 306
    .line 307
    :goto_d
    iget-object v7, v5, Le0/b;->l:Lc0/k;

    .line 308
    .line 309
    iget-object v9, v5, Le0/b;->r:Lv0/o;

    .line 310
    .line 311
    iget-object v12, v5, Le0/b;->E:Lf0/c;

    .line 312
    .line 313
    iget-object v13, v5, Le0/b;->p:LB2/b;

    .line 314
    .line 315
    iget v1, v5, Le0/b;->F:I

    .line 316
    .line 317
    iget-object v4, v3, Le0/a;->a:[I

    .line 318
    .line 319
    iget v6, v3, Le0/a;->b:I

    .line 320
    .line 321
    iget-wide v14, v5, Le0/b;->q:J

    .line 322
    .line 323
    move-object/from16 v32, v0

    .line 324
    .line 325
    iget-object v0, v5, Le0/b;->m:LZ/z;

    .line 326
    .line 327
    move/from16 v21, v1

    .line 328
    .line 329
    iget-object v1, v7, Lc0/k;->l:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v1, LZ/g;

    .line 332
    .line 333
    invoke-interface {v1}, LZ/g;->b()LZ/h;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    if-eqz v0, :cond_14

    .line 338
    .line 339
    invoke-interface {v1, v0}, LZ/h;->r(LZ/z;)V

    .line 340
    .line 341
    .line 342
    :cond_14
    new-instance v16, Le0/l;

    .line 343
    .line 344
    iget-object v0, v7, Lc0/k;->m:Ljava/lang/Object;

    .line 345
    .line 346
    move-object/from16 v17, v0

    .line 347
    .line 348
    check-cast v17, LU/m;

    .line 349
    .line 350
    iget v0, v7, Lc0/k;->k:I

    .line 351
    .line 352
    move/from16 v28, v0

    .line 353
    .line 354
    move-object/from16 v25, v1

    .line 355
    .line 356
    move-object/from16 v22, v4

    .line 357
    .line 358
    move/from16 v24, v6

    .line 359
    .line 360
    move-object/from16 v18, v9

    .line 361
    .line 362
    move-object/from16 v30, v11

    .line 363
    .line 364
    move-object/from16 v19, v12

    .line 365
    .line 366
    move-object/from16 v20, v13

    .line 367
    .line 368
    move-wide/from16 v26, v14

    .line 369
    .line 370
    invoke-direct/range {v16 .. v31}, Le0/l;-><init>(LU/m;Lv0/o;Lf0/c;LB2/b;I[ILu0/r;ILZ/h;JIZLjava/util/ArrayList;Le0/o;)V

    .line 371
    .line 372
    .line 373
    move-object/from16 v15, v31

    .line 374
    .line 375
    new-instance v0, Ls0/i;

    .line 376
    .line 377
    iget v1, v3, Le0/a;->b:I

    .line 378
    .line 379
    iget-object v6, v5, Le0/b;->s:LC1/i;

    .line 380
    .line 381
    iget-object v9, v5, Le0/b;->n:Lg0/i;

    .line 382
    .line 383
    move v3, v2

    .line 384
    move-object v2, v10

    .line 385
    iget-object v10, v5, Le0/b;->z:Lg0/e;

    .line 386
    .line 387
    iget-object v11, v5, Le0/b;->o:Ln0/K;

    .line 388
    .line 389
    iget-object v12, v5, Le0/b;->y:Lg0/e;

    .line 390
    .line 391
    iget-boolean v13, v5, Le0/b;->H:Z

    .line 392
    .line 393
    move-object/from16 v4, v16

    .line 394
    .line 395
    move-object/from16 v33, v32

    .line 396
    .line 397
    const/4 v14, 0x0

    .line 398
    move/from16 v16, v3

    .line 399
    .line 400
    move-object v3, v8

    .line 401
    move-wide/from16 v7, p5

    .line 402
    .line 403
    invoke-direct/range {v0 .. v14}, Ls0/i;-><init>(I[I[LU/p;Ls0/j;Lr0/d0;LC1/i;JLg0/i;Lg0/e;Ln0/K;Lg0/e;ZLw0/a;)V

    .line 404
    .line 405
    .line 406
    move-object v2, v0

    .line 407
    move-wide v0, v7

    .line 408
    monitor-enter p0

    .line 409
    :try_start_0
    iget-object v3, v5, Le0/b;->x:Ljava/util/IdentityHashMap;

    .line 410
    .line 411
    invoke-virtual {v3, v2, v15}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 415
    move-object/from16 v4, p3

    .line 416
    .line 417
    aput-object v2, v4, v16

    .line 418
    .line 419
    :cond_15
    const/4 v6, 0x0

    .line 420
    goto :goto_e

    .line 421
    :catchall_0
    move-exception v0

    .line 422
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 423
    throw v0

    .line 424
    :cond_16
    move-object/from16 v4, p3

    .line 425
    .line 426
    move-object/from16 v33, v0

    .line 427
    .line 428
    move/from16 v16, v2

    .line 429
    .line 430
    move-object/from16 v2, v23

    .line 431
    .line 432
    move-wide/from16 v0, p5

    .line 433
    .line 434
    const/4 v6, 0x2

    .line 435
    if-ne v7, v6, :cond_15

    .line 436
    .line 437
    iget-object v6, v5, Le0/b;->G:Ljava/util/List;

    .line 438
    .line 439
    iget v3, v3, Le0/a;->d:I

    .line 440
    .line 441
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    check-cast v3, Lf0/g;

    .line 446
    .line 447
    invoke-interface {v2}, Lu0/r;->j()LU/U;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    iget-object v2, v2, LU/U;->d:[LU/p;

    .line 452
    .line 453
    const/4 v6, 0x0

    .line 454
    aget-object v2, v2, v6

    .line 455
    .line 456
    new-instance v7, Le0/m;

    .line 457
    .line 458
    iget-object v8, v5, Le0/b;->E:Lf0/c;

    .line 459
    .line 460
    iget-boolean v8, v8, Lf0/c;->d:Z

    .line 461
    .line 462
    invoke-direct {v7, v3, v2, v8}, Le0/m;-><init>(Lf0/g;LU/p;Z)V

    .line 463
    .line 464
    .line 465
    aput-object v7, v4, v16

    .line 466
    .line 467
    goto :goto_e

    .line 468
    :cond_17
    move-object/from16 v4, p3

    .line 469
    .line 470
    move-object/from16 v33, v0

    .line 471
    .line 472
    move v6, v1

    .line 473
    move/from16 v16, v2

    .line 474
    .line 475
    move-object/from16 v2, v23

    .line 476
    .line 477
    move-wide/from16 v0, p5

    .line 478
    .line 479
    instance-of v7, v3, Ls0/i;

    .line 480
    .line 481
    if-eqz v7, :cond_18

    .line 482
    .line 483
    check-cast v3, Ls0/i;

    .line 484
    .line 485
    iget-object v3, v3, Ls0/i;->o:Ls0/j;

    .line 486
    .line 487
    check-cast v3, Le0/l;

    .line 488
    .line 489
    iput-object v2, v3, Le0/l;->j:Lu0/r;

    .line 490
    .line 491
    :cond_18
    :goto_e
    add-int/lit8 v2, v16, 0x1

    .line 492
    .line 493
    move-object/from16 v15, p1

    .line 494
    .line 495
    move v1, v6

    .line 496
    move-object/from16 v0, v33

    .line 497
    .line 498
    const/4 v4, -0x1

    .line 499
    const/4 v6, 0x1

    .line 500
    goto/16 :goto_7

    .line 501
    .line 502
    :cond_19
    move-object/from16 v4, p3

    .line 503
    .line 504
    move-object/from16 v33, v0

    .line 505
    .line 506
    move v6, v1

    .line 507
    move-wide/from16 v0, p5

    .line 508
    .line 509
    move-object/from16 v15, p1

    .line 510
    .line 511
    move v2, v6

    .line 512
    :goto_f
    array-length v3, v15

    .line 513
    if-ge v2, v3, :cond_1f

    .line 514
    .line 515
    aget-object v3, v4, v2

    .line 516
    .line 517
    if-nez v3, :cond_1e

    .line 518
    .line 519
    aget-object v3, v15, v2

    .line 520
    .line 521
    if-eqz v3, :cond_1e

    .line 522
    .line 523
    move-object/from16 v3, v33

    .line 524
    .line 525
    aget v7, v3, v2

    .line 526
    .line 527
    iget-object v8, v5, Le0/b;->u:[Le0/a;

    .line 528
    .line 529
    aget-object v7, v8, v7

    .line 530
    .line 531
    iget v8, v7, Le0/a;->c:I

    .line 532
    .line 533
    const/4 v9, 0x1

    .line 534
    if-ne v8, v9, :cond_1d

    .line 535
    .line 536
    invoke-virtual {v5, v3, v2}, Le0/b;->f([II)I

    .line 537
    .line 538
    .line 539
    move-result v8

    .line 540
    const/4 v10, -0x1

    .line 541
    if-ne v8, v10, :cond_1a

    .line 542
    .line 543
    new-instance v7, Lr0/q;

    .line 544
    .line 545
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 546
    .line 547
    .line 548
    aput-object v7, v4, v2

    .line 549
    .line 550
    goto :goto_12

    .line 551
    :cond_1a
    aget-object v8, v4, v8

    .line 552
    .line 553
    check-cast v8, Ls0/i;

    .line 554
    .line 555
    iget v7, v7, Le0/a;->b:I

    .line 556
    .line 557
    iget-object v11, v8, Ls0/i;->n:[Z

    .line 558
    .line 559
    iget-object v12, v8, Ls0/i;->x:[Lr0/b0;

    .line 560
    .line 561
    move v13, v6

    .line 562
    :goto_10
    array-length v14, v12

    .line 563
    if-ge v13, v14, :cond_1c

    .line 564
    .line 565
    iget-object v14, v8, Ls0/i;->l:[I

    .line 566
    .line 567
    aget v14, v14, v13

    .line 568
    .line 569
    if-ne v14, v7, :cond_1b

    .line 570
    .line 571
    aget-boolean v7, v11, v13

    .line 572
    .line 573
    xor-int/2addr v7, v9

    .line 574
    invoke-static {v7}, La/a;->u(Z)V

    .line 575
    .line 576
    .line 577
    aput-boolean v9, v11, v13

    .line 578
    .line 579
    aget-object v7, v12, v13

    .line 580
    .line 581
    invoke-virtual {v7, v0, v1, v9}, Lr0/b0;->G(JZ)Z

    .line 582
    .line 583
    .line 584
    new-instance v7, Ls0/g;

    .line 585
    .line 586
    aget-object v11, v12, v13

    .line 587
    .line 588
    invoke-direct {v7, v8, v8, v11, v13}, Ls0/g;-><init>(Ls0/i;Ls0/i;Lr0/b0;I)V

    .line 589
    .line 590
    .line 591
    aput-object v7, v4, v2

    .line 592
    .line 593
    goto :goto_12

    .line 594
    :cond_1b
    add-int/lit8 v13, v13, 0x1

    .line 595
    .line 596
    goto :goto_10

    .line 597
    :cond_1c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 598
    .line 599
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 600
    .line 601
    .line 602
    throw v0

    .line 603
    :cond_1d
    :goto_11
    const/4 v10, -0x1

    .line 604
    goto :goto_12

    .line 605
    :cond_1e
    move-object/from16 v3, v33

    .line 606
    .line 607
    const/4 v9, 0x1

    .line 608
    goto :goto_11

    .line 609
    :goto_12
    add-int/lit8 v2, v2, 0x1

    .line 610
    .line 611
    move-object/from16 v33, v3

    .line 612
    .line 613
    goto :goto_f

    .line 614
    :cond_1f
    new-instance v2, Ljava/util/ArrayList;

    .line 615
    .line 616
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 617
    .line 618
    .line 619
    new-instance v3, Ljava/util/ArrayList;

    .line 620
    .line 621
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 622
    .line 623
    .line 624
    array-length v7, v4

    .line 625
    move v8, v6

    .line 626
    :goto_13
    if-ge v8, v7, :cond_22

    .line 627
    .line 628
    aget-object v9, v4, v8

    .line 629
    .line 630
    instance-of v10, v9, Ls0/i;

    .line 631
    .line 632
    if-eqz v10, :cond_20

    .line 633
    .line 634
    check-cast v9, Ls0/i;

    .line 635
    .line 636
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 637
    .line 638
    .line 639
    goto :goto_14

    .line 640
    :cond_20
    instance-of v10, v9, Le0/m;

    .line 641
    .line 642
    if-eqz v10, :cond_21

    .line 643
    .line 644
    check-cast v9, Le0/m;

    .line 645
    .line 646
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 647
    .line 648
    .line 649
    :cond_21
    :goto_14
    add-int/lit8 v8, v8, 0x1

    .line 650
    .line 651
    goto :goto_13

    .line 652
    :cond_22
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 653
    .line 654
    .line 655
    move-result v4

    .line 656
    new-array v4, v4, [Ls0/i;

    .line 657
    .line 658
    iput-object v4, v5, Le0/b;->B:[Ls0/i;

    .line 659
    .line 660
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 664
    .line 665
    .line 666
    move-result v4

    .line 667
    new-array v4, v4, [Le0/m;

    .line 668
    .line 669
    iput-object v4, v5, Le0/b;->C:[Le0/m;

    .line 670
    .line 671
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    iget-object v3, v5, Le0/b;->v:Ln1/k;

    .line 675
    .line 676
    new-instance v4, Lc0/d;

    .line 677
    .line 678
    const/16 v7, 0xd

    .line 679
    .line 680
    invoke-direct {v4, v7}, Lc0/d;-><init>(I)V

    .line 681
    .line 682
    .line 683
    invoke-static {v2, v4}, Lv2/r;->u(Ljava/util/List;Lu2/d;)Ljava/util/AbstractList;

    .line 684
    .line 685
    .line 686
    move-result-object v4

    .line 687
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 688
    .line 689
    .line 690
    new-instance v3, Lr0/n;

    .line 691
    .line 692
    invoke-direct {v3, v2, v4}, Lr0/n;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 693
    .line 694
    .line 695
    iput-object v3, v5, Le0/b;->D:Lr0/n;

    .line 696
    .line 697
    iget-boolean v2, v5, Le0/b;->H:Z

    .line 698
    .line 699
    if-eqz v2, :cond_23

    .line 700
    .line 701
    iput-boolean v6, v5, Le0/b;->H:Z

    .line 702
    .line 703
    iput-wide v0, v5, Le0/b;->I:J

    .line 704
    .line 705
    :cond_23
    return-wide v0
.end method

.method public final p(Lr0/e0;)V
    .locals 0

    .line 1
    iget-object p1, p0, Le0/b;->A:Lr0/y;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lr0/d0;->p(Lr0/e0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final q()J
    .locals 2

    .line 1
    iget-object v0, p0, Le0/b;->D:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/n;->q()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final r()V
    .locals 1

    .line 1
    iget-object v0, p0, Le0/b;->r:Lv0/o;

    .line 2
    .line 3
    invoke-interface {v0}, Lv0/o;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Lb0/P;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Le0/b;->D:Lr0/n;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr0/n;->s(Lb0/P;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final t(J)J
    .locals 6

    .line 1
    iget-object v0, p0, Le0/b;->B:[Ls0/i;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    invoke-virtual {v4, p1, p2}, Ls0/i;->D(J)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v3, v3, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Le0/b;->C:[Le0/m;

    .line 17
    .line 18
    array-length v1, v0

    .line 19
    :goto_1
    if-ge v2, v1, :cond_2

    .line 20
    .line 21
    aget-object v3, v0, v2

    .line 22
    .line 23
    iget-object v4, v3, Le0/m;->m:[J

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    invoke-static {v4, p1, p2, v5}, LX/G;->b([JJZ)I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    iput v4, v3, Le0/m;->q:I

    .line 31
    .line 32
    iget-boolean v5, v3, Le0/m;->n:Z

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    iget-object v5, v3, Le0/m;->m:[J

    .line 37
    .line 38
    array-length v5, v5

    .line 39
    if-ne v4, v5, :cond_1

    .line 40
    .line 41
    move-wide v4, p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    :goto_2
    iput-wide v4, v3, Le0/m;->r:J

    .line 49
    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    return-wide p1
.end method

.method public final v(J)V
    .locals 4

    .line 1
    iget-object v0, p0, Le0/b;->B:[Ls0/i;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-virtual {v3, p1, p2}, Ls0/i;->v(J)V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public final x(J)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Le0/b;->B:[Ls0/i;

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    const/4 v4, 0x0

    .line 7
    :goto_0
    if-ge v4, v2, :cond_6

    .line 8
    .line 9
    aget-object v5, v1, v4

    .line 10
    .line 11
    iget-object v6, v5, Ls0/i;->s:Lv0/n;

    .line 12
    .line 13
    invoke-virtual {v6}, Lv0/n;->d()Z

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    if-nez v6, :cond_5

    .line 18
    .line 19
    iget-object v6, v0, Le0/b;->E:Lf0/c;

    .line 20
    .line 21
    iget v7, v0, Le0/b;->F:I

    .line 22
    .line 23
    invoke-virtual {v6, v7}, Lf0/c;->d(I)J

    .line 24
    .line 25
    .line 26
    move-result-wide v10

    .line 27
    iget-object v6, v5, Ls0/i;->w:Lr0/b0;

    .line 28
    .line 29
    iget-object v7, v5, Ls0/i;->s:Lv0/n;

    .line 30
    .line 31
    invoke-virtual {v7}, Lv0/n;->d()Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    xor-int/lit8 v7, v7, 0x1

    .line 36
    .line 37
    invoke-static {v7}, La/a;->u(Z)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v5}, Ls0/i;->z()Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-nez v7, :cond_5

    .line 45
    .line 46
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    cmp-long v9, v10, v7

    .line 52
    .line 53
    if-eqz v9, :cond_5

    .line 54
    .line 55
    iget-object v9, v5, Ls0/i;->u:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    if-eqz v9, :cond_0

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_0
    invoke-virtual {v5}, Ls0/i;->u()Ls0/a;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    iget-wide v12, v9, Ls0/a;->v:J

    .line 69
    .line 70
    cmp-long v7, v12, v7

    .line 71
    .line 72
    if-eqz v7, :cond_1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    iget-wide v12, v9, Ls0/f;->r:J

    .line 76
    .line 77
    :goto_1
    cmp-long v7, v12, v10

    .line 78
    .line 79
    if-gtz v7, :cond_2

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_2
    invoke-virtual {v6}, Lr0/b0;->q()J

    .line 83
    .line 84
    .line 85
    move-result-wide v12

    .line 86
    cmp-long v7, v12, v10

    .line 87
    .line 88
    if-gtz v7, :cond_3

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-virtual {v6}, Lr0/b0;->r()J

    .line 92
    .line 93
    .line 94
    move-result-wide v7

    .line 95
    const-wide/16 v14, 0x1

    .line 96
    .line 97
    add-long/2addr v7, v14

    .line 98
    invoke-static {v10, v11, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 99
    .line 100
    .line 101
    move-result-wide v7

    .line 102
    invoke-virtual {v6, v7, v8}, Lr0/b0;->l(J)V

    .line 103
    .line 104
    .line 105
    iget-object v6, v5, Ls0/i;->x:[Lr0/b0;

    .line 106
    .line 107
    array-length v7, v6

    .line 108
    const/4 v8, 0x0

    .line 109
    :goto_2
    if-ge v8, v7, :cond_4

    .line 110
    .line 111
    aget-object v9, v6, v8

    .line 112
    .line 113
    invoke-virtual {v9}, Lr0/b0;->r()J

    .line 114
    .line 115
    .line 116
    move-result-wide v16

    .line 117
    move/from16 v18, v4

    .line 118
    .line 119
    add-long v3, v16, v14

    .line 120
    .line 121
    invoke-static {v10, v11, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 122
    .line 123
    .line 124
    move-result-wide v3

    .line 125
    invoke-virtual {v9, v3, v4}, Lr0/b0;->l(J)V

    .line 126
    .line 127
    .line 128
    add-int/lit8 v8, v8, 0x1

    .line 129
    .line 130
    move/from16 v4, v18

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_4
    move/from16 v18, v4

    .line 134
    .line 135
    iget-object v8, v5, Ls0/i;->q:Lg0/e;

    .line 136
    .line 137
    iget v9, v5, Ls0/i;->k:I

    .line 138
    .line 139
    invoke-virtual/range {v8 .. v13}, Lg0/e;->i(IJJ)V

    .line 140
    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_5
    :goto_3
    move/from16 v18, v4

    .line 144
    .line 145
    :goto_4
    add-int/lit8 v4, v18, 0x1

    .line 146
    .line 147
    goto/16 :goto_0

    .line 148
    .line 149
    :cond_6
    iget-object v1, v0, Le0/b;->D:Lr0/n;

    .line 150
    .line 151
    move-wide/from16 v2, p1

    .line 152
    .line 153
    invoke-virtual {v1, v2, v3}, Lr0/n;->x(J)V

    .line 154
    .line 155
    .line 156
    return-void
.end method
