.class public LO1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/n;
.implements Ld3/b;
.implements Le3/a;
.implements Lh3/s;
.implements Lh3/r;


# instance fields
.field public k:Landroid/content/Context;

.field public l:Landroid/app/Activity;

.field public m:Lh3/p;

.field public n:LM2/f;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public q:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LO1/a;->q:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(IILandroid/content/Intent;)Z
    .locals 0

    .line 1
    const/16 p2, 0x12

    .line 2
    .line 3
    if-ne p1, p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LO1/a;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return p1
.end method

.method public final b(I[Ljava/lang/String;[I)Z
    .locals 3

    .line 1
    const p3, 0x8298

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-eq p1, p3, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    array-length p1, p2

    .line 9
    move p3, v0

    .line 10
    :goto_0
    if-ge p3, p1, :cond_2

    .line 11
    .line 12
    aget-object v1, p2, p3

    .line 13
    .line 14
    invoke-virtual {p0, v1}, LO1/a;->c(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    const-string p1, "Permission denied: "

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 p2, -0x3

    .line 27
    invoke-virtual {p0, p2, p1}, LO1/a;->e(ILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return v0

    .line 31
    :cond_1
    add-int/lit8 p3, p3, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-virtual {p0}, LO1/a;->f()V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    return p1
.end method

.method public final c(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO1/a;->l:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public final d()Z
    .locals 3

    .line 1
    iget-object v0, p0, LO1/a;->o:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, -0x4

    .line 7
    const-string v2, "the file path cannot be null"

    .line 8
    .line 9
    invoke-virtual {p0, v0, v2}, LO1/a;->e(ILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 14
    .line 15
    iget-object v2, p0, LO1/a;->o:Ljava/lang/String;

    .line 16
    .line 17
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v2, "the "

    .line 29
    .line 30
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, LO1/a;->o:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, " file does not exists"

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v2, -0x2

    .line 48
    invoke-virtual {p0, v2, v0}, LO1/a;->e(ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_1
    const/4 v0, 0x1

    .line 53
    return v0
.end method

.method public final e(ILjava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, LO1/a;->n:LM2/f;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, LO1/a;->q:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v1, "type"

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    const-string p1, "message"

    .line 24
    .line 25
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LO1/a;->n:LM2/f;

    .line 29
    .line 30
    new-instance p2, Lorg/json/JSONObject;

    .line 31
    .line 32
    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    .line 33
    .line 34
    .line 35
    :try_start_0
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/util/Map$Entry;

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p2, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catch_0
    move-exception v0

    .line 70
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 71
    .line 72
    .line 73
    :cond_0
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-virtual {p1, p2}, LM2/f;->c(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const/4 p1, 0x1

    .line 81
    iput-boolean p1, p0, LO1/a;->q:Z

    .line 82
    .line 83
    :cond_1
    return-void
.end method

.method public final f()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LO1/a;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 9
    .line 10
    const-string v1, "android.intent.action.VIEW"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "application/vnd.android.package-archive"

    .line 16
    .line 17
    iget-object v2, p0, LO1/a;->p:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    const/high16 v1, 0x10000000

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/high16 v1, 0x20000000

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    :goto_0
    const-string v1, "android.intent.category.DEFAULT"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, LO1/a;->k:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v2, p0, LO1/a;->k:Landroid/content/Context;

    .line 52
    .line 53
    const-string v3, ".fileProvider.com.crazecoder.openfile"

    .line 54
    .line 55
    invoke-static {v1, v3}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    new-instance v3, Ljava/io/File;

    .line 60
    .line 61
    iget-object v4, p0, LO1/a;->o:Ljava/lang/String;

    .line 62
    .line 63
    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v2, v1, v3}, Lt/b;->d(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Landroid/net/Uri;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-object v2, p0, LO1/a;->p:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    :try_start_0
    iget-object v1, p0, LO1/a;->l:Landroid/app/Activity;

    .line 76
    .line 77
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    const-string v1, "done"

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :catch_0
    const/4 v0, -0x4

    .line 85
    const-string v1, "File opened incorrectly\u3002"

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :catch_1
    const/4 v0, -0x1

    .line 89
    const-string v1, "No APP found to open this file\u3002"

    .line 90
    .line 91
    :goto_1
    invoke-virtual {p0, v0, v1}, LO1/a;->e(ILjava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final onAttachedToActivity(Le3/b;)V
    .locals 1

    .line 1
    check-cast p1, Lk/W0;

    .line 2
    .line 3
    iget-object v0, p1, Lk/W0;->k:Landroid/content/Context;

    .line 4
    .line 5
    check-cast v0, Landroid/app/Activity;

    .line 6
    .line 7
    iput-object v0, p0, LO1/a;->l:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Lk/W0;->b(Lh3/s;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lk/W0;->a(Lh3/r;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 2

    .line 1
    iget-object v0, p1, Ld3/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    iput-object v0, p0, LO1/a;->k:Landroid/content/Context;

    .line 4
    .line 5
    new-instance v0, Lh3/p;

    .line 6
    .line 7
    iget-object p1, p1, Ld3/a;->b:Lh3/f;

    .line 8
    .line 9
    const-string v1, "open_file"

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LO1/a;->m:Lh3/p;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lh3/p;->b(Lh3/n;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 2

    .line 1
    iget-object v0, p0, LO1/a;->m:Lh3/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lh3/p;->b(Lh3/n;)V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, LO1/a;->m:Lh3/p;

    .line 10
    .line 11
    :cond_0
    iput-object v1, p0, LO1/a;->l:Landroid/app/Activity;

    .line 12
    .line 13
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LO1/a;->onDetachedFromActivity()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 1

    .line 1
    iget-object p1, p0, LO1/a;->m:Lh3/p;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Lh3/p;->b(Lh3/n;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LO1/a;->m:Lh3/p;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onMethodCall(Lh3/m;Lh3/o;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput-boolean v2, v1, LO1/a;->q:Z

    .line 7
    .line 8
    iget-object v3, v0, Lh3/m;->a:Ljava/lang/String;

    .line 9
    .line 10
    const-string v4, "open_file"

    .line 11
    .line 12
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x1

    .line 17
    if-eqz v3, :cond_5a

    .line 18
    .line 19
    move-object/from16 v3, p2

    .line 20
    .line 21
    check-cast v3, LM2/f;

    .line 22
    .line 23
    iput-object v3, v1, LO1/a;->n:LM2/f;

    .line 24
    .line 25
    const-string v3, "file_path"

    .line 26
    .line 27
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/lang/String;

    .line 32
    .line 33
    iput-object v3, v1, LO1/a;->o:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v3, v0, Lh3/m;->b:Ljava/lang/Object;

    .line 36
    .line 37
    const-string v5, "type"

    .line 38
    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    move v3, v2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    instance-of v6, v3, Ljava/util/Map;

    .line 44
    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    check-cast v3, Ljava/util/Map;

    .line 48
    .line 49
    invoke-interface {v3, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    instance-of v6, v3, Lorg/json/JSONObject;

    .line 55
    .line 56
    if-eqz v6, :cond_59

    .line 57
    .line 58
    check-cast v3, Lorg/json/JSONObject;

    .line 59
    .line 60
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    :goto_0
    const/16 v6, 0x1e

    .line 65
    .line 66
    const/16 v7, 0xa

    .line 67
    .line 68
    const/16 v8, 0x21

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Ljava/lang/String;

    .line 83
    .line 84
    iput-object v0, v1, LO1/a;->p:Ljava/lang/String;

    .line 85
    .line 86
    goto/16 :goto_3

    .line 87
    .line 88
    :cond_2
    iget-object v0, v1, LO1/a;->o:Ljava/lang/String;

    .line 89
    .line 90
    const-string v3, "\\."

    .line 91
    .line 92
    invoke-virtual {v0, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    array-length v3, v0

    .line 97
    sub-int/2addr v3, v4

    .line 98
    aget-object v0, v0, v3

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    const/4 v5, -0x1

    .line 112
    sparse-switch v3, :sswitch_data_0

    .line 113
    .line 114
    .line 115
    goto/16 :goto_1

    .line 116
    .line 117
    :sswitch_0
    const-string v3, "class"

    .line 118
    .line 119
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_3

    .line 124
    .line 125
    goto/16 :goto_1

    .line 126
    .line 127
    :cond_3
    const/16 v5, 0x44

    .line 128
    .line 129
    goto/16 :goto_1

    .line 130
    .line 131
    :sswitch_1
    const-string v3, "xlsx"

    .line 132
    .line 133
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_4

    .line 138
    .line 139
    goto/16 :goto_1

    .line 140
    .line 141
    :cond_4
    const/16 v5, 0x43

    .line 142
    .line 143
    goto/16 :goto_1

    .line 144
    .line 145
    :sswitch_2
    const-string v3, "rmvb"

    .line 146
    .line 147
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_5

    .line 152
    .line 153
    goto/16 :goto_1

    .line 154
    .line 155
    :cond_5
    const/16 v5, 0x42

    .line 156
    .line 157
    goto/16 :goto_1

    .line 158
    .line 159
    :sswitch_3
    const-string v3, "prop"

    .line 160
    .line 161
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_6

    .line 166
    .line 167
    goto/16 :goto_1

    .line 168
    .line 169
    :cond_6
    const/16 v5, 0x41

    .line 170
    .line 171
    goto/16 :goto_1

    .line 172
    .line 173
    :sswitch_4
    const-string v3, "pptx"

    .line 174
    .line 175
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-nez v0, :cond_7

    .line 180
    .line 181
    goto/16 :goto_1

    .line 182
    .line 183
    :cond_7
    const/16 v5, 0x40

    .line 184
    .line 185
    goto/16 :goto_1

    .line 186
    .line 187
    :sswitch_5
    const-string v3, "mpga"

    .line 188
    .line 189
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_8

    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :cond_8
    const/16 v5, 0x3f

    .line 198
    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :sswitch_6
    const-string v3, "mpg4"

    .line 202
    .line 203
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-nez v0, :cond_9

    .line 208
    .line 209
    goto/16 :goto_1

    .line 210
    .line 211
    :cond_9
    const/16 v5, 0x3e

    .line 212
    .line 213
    goto/16 :goto_1

    .line 214
    .line 215
    :sswitch_7
    const-string v3, "mpeg"

    .line 216
    .line 217
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-nez v0, :cond_a

    .line 222
    .line 223
    goto/16 :goto_1

    .line 224
    .line 225
    :cond_a
    const/16 v5, 0x3d

    .line 226
    .line 227
    goto/16 :goto_1

    .line 228
    .line 229
    :sswitch_8
    const-string v3, "jpeg"

    .line 230
    .line 231
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    if-nez v0, :cond_b

    .line 236
    .line 237
    goto/16 :goto_1

    .line 238
    .line 239
    :cond_b
    const/16 v5, 0x3c

    .line 240
    .line 241
    goto/16 :goto_1

    .line 242
    .line 243
    :sswitch_9
    const-string v3, "java"

    .line 244
    .line 245
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-nez v0, :cond_c

    .line 250
    .line 251
    goto/16 :goto_1

    .line 252
    .line 253
    :cond_c
    const/16 v5, 0x3b

    .line 254
    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :sswitch_a
    const-string v3, "html"

    .line 258
    .line 259
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-nez v0, :cond_d

    .line 264
    .line 265
    goto/16 :goto_1

    .line 266
    .line 267
    :cond_d
    const/16 v5, 0x3a

    .line 268
    .line 269
    goto/16 :goto_1

    .line 270
    .line 271
    :sswitch_b
    const-string v3, "gtar"

    .line 272
    .line 273
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-nez v0, :cond_e

    .line 278
    .line 279
    goto/16 :goto_1

    .line 280
    .line 281
    :cond_e
    const/16 v5, 0x39

    .line 282
    .line 283
    goto/16 :goto_1

    .line 284
    .line 285
    :sswitch_c
    const-string v3, "docx"

    .line 286
    .line 287
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-nez v0, :cond_f

    .line 292
    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :cond_f
    const/16 v5, 0x38

    .line 296
    .line 297
    goto/16 :goto_1

    .line 298
    .line 299
    :sswitch_d
    const-string v3, "conf"

    .line 300
    .line 301
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-nez v0, :cond_10

    .line 306
    .line 307
    goto/16 :goto_1

    .line 308
    .line 309
    :cond_10
    const/16 v5, 0x37

    .line 310
    .line 311
    goto/16 :goto_1

    .line 312
    .line 313
    :sswitch_e
    const-string v3, "zip"

    .line 314
    .line 315
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-nez v0, :cond_11

    .line 320
    .line 321
    goto/16 :goto_1

    .line 322
    .line 323
    :cond_11
    const/16 v5, 0x36

    .line 324
    .line 325
    goto/16 :goto_1

    .line 326
    .line 327
    :sswitch_f
    const-string v3, "xml"

    .line 328
    .line 329
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-nez v0, :cond_12

    .line 334
    .line 335
    goto/16 :goto_1

    .line 336
    .line 337
    :cond_12
    const/16 v5, 0x35

    .line 338
    .line 339
    goto/16 :goto_1

    .line 340
    .line 341
    :sswitch_10
    const-string v3, "xls"

    .line 342
    .line 343
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-nez v0, :cond_13

    .line 348
    .line 349
    goto/16 :goto_1

    .line 350
    .line 351
    :cond_13
    const/16 v5, 0x34

    .line 352
    .line 353
    goto/16 :goto_1

    .line 354
    .line 355
    :sswitch_11
    const-string v3, "wps"

    .line 356
    .line 357
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-nez v0, :cond_14

    .line 362
    .line 363
    goto/16 :goto_1

    .line 364
    .line 365
    :cond_14
    const/16 v5, 0x33

    .line 366
    .line 367
    goto/16 :goto_1

    .line 368
    .line 369
    :sswitch_12
    const-string v3, "wmv"

    .line 370
    .line 371
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    if-nez v0, :cond_15

    .line 376
    .line 377
    goto/16 :goto_1

    .line 378
    .line 379
    :cond_15
    const/16 v5, 0x32

    .line 380
    .line 381
    goto/16 :goto_1

    .line 382
    .line 383
    :sswitch_13
    const-string v3, "wma"

    .line 384
    .line 385
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    if-nez v0, :cond_16

    .line 390
    .line 391
    goto/16 :goto_1

    .line 392
    .line 393
    :cond_16
    const/16 v5, 0x31

    .line 394
    .line 395
    goto/16 :goto_1

    .line 396
    .line 397
    :sswitch_14
    const-string v3, "wav"

    .line 398
    .line 399
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    if-nez v0, :cond_17

    .line 404
    .line 405
    goto/16 :goto_1

    .line 406
    .line 407
    :cond_17
    const/16 v5, 0x30

    .line 408
    .line 409
    goto/16 :goto_1

    .line 410
    .line 411
    :sswitch_15
    const-string v3, "txt"

    .line 412
    .line 413
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-nez v0, :cond_18

    .line 418
    .line 419
    goto/16 :goto_1

    .line 420
    .line 421
    :cond_18
    const/16 v5, 0x2f

    .line 422
    .line 423
    goto/16 :goto_1

    .line 424
    .line 425
    :sswitch_16
    const-string v3, "tgz"

    .line 426
    .line 427
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    if-nez v0, :cond_19

    .line 432
    .line 433
    goto/16 :goto_1

    .line 434
    .line 435
    :cond_19
    const/16 v5, 0x2e

    .line 436
    .line 437
    goto/16 :goto_1

    .line 438
    .line 439
    :sswitch_17
    const-string v3, "tar"

    .line 440
    .line 441
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result v0

    .line 445
    if-nez v0, :cond_1a

    .line 446
    .line 447
    goto/16 :goto_1

    .line 448
    .line 449
    :cond_1a
    const/16 v5, 0x2d

    .line 450
    .line 451
    goto/16 :goto_1

    .line 452
    .line 453
    :sswitch_18
    const-string v3, "rtf"

    .line 454
    .line 455
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    if-nez v0, :cond_1b

    .line 460
    .line 461
    goto/16 :goto_1

    .line 462
    .line 463
    :cond_1b
    const/16 v5, 0x2c

    .line 464
    .line 465
    goto/16 :goto_1

    .line 466
    .line 467
    :sswitch_19
    const-string v3, "ppt"

    .line 468
    .line 469
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    if-nez v0, :cond_1c

    .line 474
    .line 475
    goto/16 :goto_1

    .line 476
    .line 477
    :cond_1c
    const/16 v5, 0x2b

    .line 478
    .line 479
    goto/16 :goto_1

    .line 480
    .line 481
    :sswitch_1a
    const-string v3, "pps"

    .line 482
    .line 483
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    move-result v0

    .line 487
    if-nez v0, :cond_1d

    .line 488
    .line 489
    goto/16 :goto_1

    .line 490
    .line 491
    :cond_1d
    const/16 v5, 0x2a

    .line 492
    .line 493
    goto/16 :goto_1

    .line 494
    .line 495
    :sswitch_1b
    const-string v3, "png"

    .line 496
    .line 497
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 498
    .line 499
    .line 500
    move-result v0

    .line 501
    if-nez v0, :cond_1e

    .line 502
    .line 503
    goto/16 :goto_1

    .line 504
    .line 505
    :cond_1e
    const/16 v5, 0x29

    .line 506
    .line 507
    goto/16 :goto_1

    .line 508
    .line 509
    :sswitch_1c
    const-string v3, "pdf"

    .line 510
    .line 511
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 512
    .line 513
    .line 514
    move-result v0

    .line 515
    if-nez v0, :cond_1f

    .line 516
    .line 517
    goto/16 :goto_1

    .line 518
    .line 519
    :cond_1f
    const/16 v5, 0x28

    .line 520
    .line 521
    goto/16 :goto_1

    .line 522
    .line 523
    :sswitch_1d
    const-string v3, "ogg"

    .line 524
    .line 525
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    move-result v0

    .line 529
    if-nez v0, :cond_20

    .line 530
    .line 531
    goto/16 :goto_1

    .line 532
    .line 533
    :cond_20
    const/16 v5, 0x27

    .line 534
    .line 535
    goto/16 :goto_1

    .line 536
    .line 537
    :sswitch_1e
    const-string v3, "msg"

    .line 538
    .line 539
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    if-nez v0, :cond_21

    .line 544
    .line 545
    goto/16 :goto_1

    .line 546
    .line 547
    :cond_21
    const/16 v5, 0x26

    .line 548
    .line 549
    goto/16 :goto_1

    .line 550
    .line 551
    :sswitch_1f
    const-string v3, "mpg"

    .line 552
    .line 553
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    move-result v0

    .line 557
    if-nez v0, :cond_22

    .line 558
    .line 559
    goto/16 :goto_1

    .line 560
    .line 561
    :cond_22
    const/16 v5, 0x25

    .line 562
    .line 563
    goto/16 :goto_1

    .line 564
    .line 565
    :sswitch_20
    const-string v3, "mpe"

    .line 566
    .line 567
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    move-result v0

    .line 571
    if-nez v0, :cond_23

    .line 572
    .line 573
    goto/16 :goto_1

    .line 574
    .line 575
    :cond_23
    const/16 v5, 0x24

    .line 576
    .line 577
    goto/16 :goto_1

    .line 578
    .line 579
    :sswitch_21
    const-string v3, "mpc"

    .line 580
    .line 581
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result v0

    .line 585
    if-nez v0, :cond_24

    .line 586
    .line 587
    goto/16 :goto_1

    .line 588
    .line 589
    :cond_24
    const/16 v5, 0x23

    .line 590
    .line 591
    goto/16 :goto_1

    .line 592
    .line 593
    :sswitch_22
    const-string v3, "mov"

    .line 594
    .line 595
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    move-result v0

    .line 599
    if-nez v0, :cond_25

    .line 600
    .line 601
    goto/16 :goto_1

    .line 602
    .line 603
    :cond_25
    const/16 v5, 0x22

    .line 604
    .line 605
    goto/16 :goto_1

    .line 606
    .line 607
    :sswitch_23
    const-string v3, "mp4"

    .line 608
    .line 609
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    move-result v0

    .line 613
    if-nez v0, :cond_26

    .line 614
    .line 615
    goto/16 :goto_1

    .line 616
    .line 617
    :cond_26
    move v5, v8

    .line 618
    goto/16 :goto_1

    .line 619
    .line 620
    :sswitch_24
    const-string v3, "mp3"

    .line 621
    .line 622
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    move-result v0

    .line 626
    if-nez v0, :cond_27

    .line 627
    .line 628
    goto/16 :goto_1

    .line 629
    .line 630
    :cond_27
    const/16 v5, 0x20

    .line 631
    .line 632
    goto/16 :goto_1

    .line 633
    .line 634
    :sswitch_25
    const-string v3, "mp2"

    .line 635
    .line 636
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 637
    .line 638
    .line 639
    move-result v0

    .line 640
    if-nez v0, :cond_28

    .line 641
    .line 642
    goto/16 :goto_1

    .line 643
    .line 644
    :cond_28
    const/16 v5, 0x1f

    .line 645
    .line 646
    goto/16 :goto_1

    .line 647
    .line 648
    :sswitch_26
    const-string v3, "log"

    .line 649
    .line 650
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    move-result v0

    .line 654
    if-nez v0, :cond_29

    .line 655
    .line 656
    goto/16 :goto_1

    .line 657
    .line 658
    :cond_29
    move v5, v6

    .line 659
    goto/16 :goto_1

    .line 660
    .line 661
    :sswitch_27
    const-string v3, "m4v"

    .line 662
    .line 663
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 664
    .line 665
    .line 666
    move-result v0

    .line 667
    if-nez v0, :cond_2a

    .line 668
    .line 669
    goto/16 :goto_1

    .line 670
    .line 671
    :cond_2a
    const/16 v5, 0x1d

    .line 672
    .line 673
    goto/16 :goto_1

    .line 674
    .line 675
    :sswitch_28
    const-string v3, "m4u"

    .line 676
    .line 677
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    move-result v0

    .line 681
    if-nez v0, :cond_2b

    .line 682
    .line 683
    goto/16 :goto_1

    .line 684
    .line 685
    :cond_2b
    const/16 v5, 0x1c

    .line 686
    .line 687
    goto/16 :goto_1

    .line 688
    .line 689
    :sswitch_29
    const-string v3, "m4p"

    .line 690
    .line 691
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 692
    .line 693
    .line 694
    move-result v0

    .line 695
    if-nez v0, :cond_2c

    .line 696
    .line 697
    goto/16 :goto_1

    .line 698
    .line 699
    :cond_2c
    const/16 v5, 0x1b

    .line 700
    .line 701
    goto/16 :goto_1

    .line 702
    .line 703
    :sswitch_2a
    const-string v3, "m4b"

    .line 704
    .line 705
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 706
    .line 707
    .line 708
    move-result v0

    .line 709
    if-nez v0, :cond_2d

    .line 710
    .line 711
    goto/16 :goto_1

    .line 712
    .line 713
    :cond_2d
    const/16 v5, 0x1a

    .line 714
    .line 715
    goto/16 :goto_1

    .line 716
    .line 717
    :sswitch_2b
    const-string v3, "m4a"

    .line 718
    .line 719
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 720
    .line 721
    .line 722
    move-result v0

    .line 723
    if-nez v0, :cond_2e

    .line 724
    .line 725
    goto/16 :goto_1

    .line 726
    .line 727
    :cond_2e
    const/16 v5, 0x19

    .line 728
    .line 729
    goto/16 :goto_1

    .line 730
    .line 731
    :sswitch_2c
    const-string v3, "m3u"

    .line 732
    .line 733
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 734
    .line 735
    .line 736
    move-result v0

    .line 737
    if-nez v0, :cond_2f

    .line 738
    .line 739
    goto/16 :goto_1

    .line 740
    .line 741
    :cond_2f
    const/16 v5, 0x18

    .line 742
    .line 743
    goto/16 :goto_1

    .line 744
    .line 745
    :sswitch_2d
    const-string v3, "kml"

    .line 746
    .line 747
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 748
    .line 749
    .line 750
    move-result v0

    .line 751
    if-nez v0, :cond_30

    .line 752
    .line 753
    goto/16 :goto_1

    .line 754
    .line 755
    :cond_30
    const/16 v5, 0x17

    .line 756
    .line 757
    goto/16 :goto_1

    .line 758
    .line 759
    :sswitch_2e
    const-string v3, "jpg"

    .line 760
    .line 761
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 762
    .line 763
    .line 764
    move-result v0

    .line 765
    if-nez v0, :cond_31

    .line 766
    .line 767
    goto/16 :goto_1

    .line 768
    .line 769
    :cond_31
    const/16 v5, 0x16

    .line 770
    .line 771
    goto/16 :goto_1

    .line 772
    .line 773
    :sswitch_2f
    const-string v3, "jar"

    .line 774
    .line 775
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 776
    .line 777
    .line 778
    move-result v0

    .line 779
    if-nez v0, :cond_32

    .line 780
    .line 781
    goto/16 :goto_1

    .line 782
    .line 783
    :cond_32
    const/16 v5, 0x15

    .line 784
    .line 785
    goto/16 :goto_1

    .line 786
    .line 787
    :sswitch_30
    const-string v3, "htm"

    .line 788
    .line 789
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v0

    .line 793
    if-nez v0, :cond_33

    .line 794
    .line 795
    goto/16 :goto_1

    .line 796
    .line 797
    :cond_33
    const/16 v5, 0x14

    .line 798
    .line 799
    goto/16 :goto_1

    .line 800
    .line 801
    :sswitch_31
    const-string v3, "gpx"

    .line 802
    .line 803
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 804
    .line 805
    .line 806
    move-result v0

    .line 807
    if-nez v0, :cond_34

    .line 808
    .line 809
    goto/16 :goto_1

    .line 810
    .line 811
    :cond_34
    const/16 v5, 0x13

    .line 812
    .line 813
    goto/16 :goto_1

    .line 814
    .line 815
    :sswitch_32
    const-string v3, "gif"

    .line 816
    .line 817
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 818
    .line 819
    .line 820
    move-result v0

    .line 821
    if-nez v0, :cond_35

    .line 822
    .line 823
    goto/16 :goto_1

    .line 824
    .line 825
    :cond_35
    const/16 v5, 0x12

    .line 826
    .line 827
    goto/16 :goto_1

    .line 828
    .line 829
    :sswitch_33
    const-string v3, "exe"

    .line 830
    .line 831
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 832
    .line 833
    .line 834
    move-result v0

    .line 835
    if-nez v0, :cond_36

    .line 836
    .line 837
    goto/16 :goto_1

    .line 838
    .line 839
    :cond_36
    const/16 v5, 0x11

    .line 840
    .line 841
    goto/16 :goto_1

    .line 842
    .line 843
    :sswitch_34
    const-string v3, "doc"

    .line 844
    .line 845
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 846
    .line 847
    .line 848
    move-result v0

    .line 849
    if-nez v0, :cond_37

    .line 850
    .line 851
    goto/16 :goto_1

    .line 852
    .line 853
    :cond_37
    const/16 v5, 0x10

    .line 854
    .line 855
    goto/16 :goto_1

    .line 856
    .line 857
    :sswitch_35
    const-string v3, "csv"

    .line 858
    .line 859
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 860
    .line 861
    .line 862
    move-result v0

    .line 863
    if-nez v0, :cond_38

    .line 864
    .line 865
    goto/16 :goto_1

    .line 866
    .line 867
    :cond_38
    const/16 v5, 0xf

    .line 868
    .line 869
    goto/16 :goto_1

    .line 870
    .line 871
    :sswitch_36
    const-string v3, "cpp"

    .line 872
    .line 873
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 874
    .line 875
    .line 876
    move-result v0

    .line 877
    if-nez v0, :cond_39

    .line 878
    .line 879
    goto/16 :goto_1

    .line 880
    .line 881
    :cond_39
    const/16 v5, 0xe

    .line 882
    .line 883
    goto/16 :goto_1

    .line 884
    .line 885
    :sswitch_37
    const-string v3, "bmp"

    .line 886
    .line 887
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 888
    .line 889
    .line 890
    move-result v0

    .line 891
    if-nez v0, :cond_3a

    .line 892
    .line 893
    goto/16 :goto_1

    .line 894
    .line 895
    :cond_3a
    const/16 v5, 0xd

    .line 896
    .line 897
    goto/16 :goto_1

    .line 898
    .line 899
    :sswitch_38
    const-string v3, "bin"

    .line 900
    .line 901
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 902
    .line 903
    .line 904
    move-result v0

    .line 905
    if-nez v0, :cond_3b

    .line 906
    .line 907
    goto/16 :goto_1

    .line 908
    .line 909
    :cond_3b
    const/16 v5, 0xc

    .line 910
    .line 911
    goto/16 :goto_1

    .line 912
    .line 913
    :sswitch_39
    const-string v3, "avi"

    .line 914
    .line 915
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 916
    .line 917
    .line 918
    move-result v0

    .line 919
    if-nez v0, :cond_3c

    .line 920
    .line 921
    goto/16 :goto_1

    .line 922
    .line 923
    :cond_3c
    const/16 v5, 0xb

    .line 924
    .line 925
    goto/16 :goto_1

    .line 926
    .line 927
    :sswitch_3a
    const-string v3, "asf"

    .line 928
    .line 929
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 930
    .line 931
    .line 932
    move-result v0

    .line 933
    if-nez v0, :cond_3d

    .line 934
    .line 935
    goto/16 :goto_1

    .line 936
    .line 937
    :cond_3d
    move v5, v7

    .line 938
    goto/16 :goto_1

    .line 939
    .line 940
    :sswitch_3b
    const-string v3, "apk"

    .line 941
    .line 942
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 943
    .line 944
    .line 945
    move-result v0

    .line 946
    if-nez v0, :cond_3e

    .line 947
    .line 948
    goto/16 :goto_1

    .line 949
    .line 950
    :cond_3e
    const/16 v5, 0x9

    .line 951
    .line 952
    goto/16 :goto_1

    .line 953
    .line 954
    :sswitch_3c
    const-string v3, "3gp"

    .line 955
    .line 956
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 957
    .line 958
    .line 959
    move-result v0

    .line 960
    if-nez v0, :cond_3f

    .line 961
    .line 962
    goto/16 :goto_1

    .line 963
    .line 964
    :cond_3f
    const/16 v5, 0x8

    .line 965
    .line 966
    goto/16 :goto_1

    .line 967
    .line 968
    :sswitch_3d
    const-string v3, "sh"

    .line 969
    .line 970
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 971
    .line 972
    .line 973
    move-result v0

    .line 974
    if-nez v0, :cond_40

    .line 975
    .line 976
    goto :goto_1

    .line 977
    :cond_40
    const/4 v5, 0x7

    .line 978
    goto :goto_1

    .line 979
    :sswitch_3e
    const-string v3, "rc"

    .line 980
    .line 981
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 982
    .line 983
    .line 984
    move-result v0

    .line 985
    if-nez v0, :cond_41

    .line 986
    .line 987
    goto :goto_1

    .line 988
    :cond_41
    const/4 v5, 0x6

    .line 989
    goto :goto_1

    .line 990
    :sswitch_3f
    const-string v3, "js"

    .line 991
    .line 992
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 993
    .line 994
    .line 995
    move-result v0

    .line 996
    if-nez v0, :cond_42

    .line 997
    .line 998
    goto :goto_1

    .line 999
    :cond_42
    const/4 v5, 0x5

    .line 1000
    goto :goto_1

    .line 1001
    :sswitch_40
    const-string v3, "gz"

    .line 1002
    .line 1003
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1004
    .line 1005
    .line 1006
    move-result v0

    .line 1007
    if-nez v0, :cond_43

    .line 1008
    .line 1009
    goto :goto_1

    .line 1010
    :cond_43
    const/4 v5, 0x4

    .line 1011
    goto :goto_1

    .line 1012
    :sswitch_41
    const-string v3, "z"

    .line 1013
    .line 1014
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1015
    .line 1016
    .line 1017
    move-result v0

    .line 1018
    if-nez v0, :cond_44

    .line 1019
    .line 1020
    goto :goto_1

    .line 1021
    :cond_44
    const/4 v5, 0x3

    .line 1022
    goto :goto_1

    .line 1023
    :sswitch_42
    const-string v3, "h"

    .line 1024
    .line 1025
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1026
    .line 1027
    .line 1028
    move-result v0

    .line 1029
    if-nez v0, :cond_45

    .line 1030
    .line 1031
    goto :goto_1

    .line 1032
    :cond_45
    const/4 v5, 0x2

    .line 1033
    goto :goto_1

    .line 1034
    :sswitch_43
    const-string v3, "c"

    .line 1035
    .line 1036
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1037
    .line 1038
    .line 1039
    move-result v0

    .line 1040
    if-nez v0, :cond_46

    .line 1041
    .line 1042
    goto :goto_1

    .line 1043
    :cond_46
    move v5, v4

    .line 1044
    goto :goto_1

    .line 1045
    :sswitch_44
    const-string v3, "torrent"

    .line 1046
    .line 1047
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1048
    .line 1049
    .line 1050
    move-result v0

    .line 1051
    if-nez v0, :cond_47

    .line 1052
    .line 1053
    goto :goto_1

    .line 1054
    :cond_47
    move v5, v2

    .line 1055
    :goto_1
    const-string v0, "audio/x-mpeg"

    .line 1056
    .line 1057
    const-string v3, "application/vnd.ms-powerpoint"

    .line 1058
    .line 1059
    const-string v9, "text/html"

    .line 1060
    .line 1061
    const-string v10, "image/jpeg"

    .line 1062
    .line 1063
    const-string v11, "video/mp4"

    .line 1064
    .line 1065
    const-string v12, "audio/mp4a-latm"

    .line 1066
    .line 1067
    const-string v13, "video/mpeg"

    .line 1068
    .line 1069
    const-string v14, "text/plain"

    .line 1070
    .line 1071
    packed-switch v5, :pswitch_data_0

    .line 1072
    .line 1073
    .line 1074
    const-string v0, "*/*"

    .line 1075
    .line 1076
    goto/16 :goto_2

    .line 1077
    .line 1078
    :pswitch_0
    const-string v0, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"

    .line 1079
    .line 1080
    goto/16 :goto_2

    .line 1081
    .line 1082
    :pswitch_1
    const-string v0, "audio/x-pn-realaudio"

    .line 1083
    .line 1084
    goto/16 :goto_2

    .line 1085
    .line 1086
    :pswitch_2
    move-object v0, v14

    .line 1087
    goto/16 :goto_2

    .line 1088
    .line 1089
    :pswitch_3
    const-string v0, "application/vnd.openxmlformats-officedocument.presentationml.presentation"

    .line 1090
    .line 1091
    goto/16 :goto_2

    .line 1092
    .line 1093
    :pswitch_4
    const-string v0, "audio/mpeg"

    .line 1094
    .line 1095
    goto/16 :goto_2

    .line 1096
    .line 1097
    :pswitch_5
    move-object v0, v11

    .line 1098
    goto/16 :goto_2

    .line 1099
    .line 1100
    :pswitch_6
    move-object v0, v13

    .line 1101
    goto/16 :goto_2

    .line 1102
    .line 1103
    :pswitch_7
    move-object v0, v10

    .line 1104
    goto/16 :goto_2

    .line 1105
    .line 1106
    :pswitch_8
    move-object v0, v9

    .line 1107
    goto/16 :goto_2

    .line 1108
    .line 1109
    :pswitch_9
    const-string v0, "application/x-gtar"

    .line 1110
    .line 1111
    goto/16 :goto_2

    .line 1112
    .line 1113
    :pswitch_a
    const-string v0, "application/vnd.openxmlformats-officedocument.wordprocessingml.document"

    .line 1114
    .line 1115
    goto/16 :goto_2

    .line 1116
    .line 1117
    :pswitch_b
    const-string v0, "application/x-zip-compressed"

    .line 1118
    .line 1119
    goto/16 :goto_2

    .line 1120
    .line 1121
    :pswitch_c
    const-string v0, "application/vnd.ms-works"

    .line 1122
    .line 1123
    goto/16 :goto_2

    .line 1124
    .line 1125
    :pswitch_d
    const-string v0, "audio/x-ms-wmv"

    .line 1126
    .line 1127
    goto/16 :goto_2

    .line 1128
    .line 1129
    :pswitch_e
    const-string v0, "audio/x-ms-wma"

    .line 1130
    .line 1131
    goto/16 :goto_2

    .line 1132
    .line 1133
    :pswitch_f
    const-string v0, "audio/x-wav"

    .line 1134
    .line 1135
    goto/16 :goto_2

    .line 1136
    .line 1137
    :pswitch_10
    const-string v0, "application/x-compressed"

    .line 1138
    .line 1139
    goto/16 :goto_2

    .line 1140
    .line 1141
    :pswitch_11
    const-string v0, "application/x-tar"

    .line 1142
    .line 1143
    goto/16 :goto_2

    .line 1144
    .line 1145
    :pswitch_12
    const-string v0, "application/rtf"

    .line 1146
    .line 1147
    goto/16 :goto_2

    .line 1148
    .line 1149
    :pswitch_13
    move-object v0, v3

    .line 1150
    goto/16 :goto_2

    .line 1151
    .line 1152
    :pswitch_14
    const-string v0, "image/png"

    .line 1153
    .line 1154
    goto :goto_2

    .line 1155
    :pswitch_15
    const-string v0, "application/pdf"

    .line 1156
    .line 1157
    goto :goto_2

    .line 1158
    :pswitch_16
    const-string v0, "audio/ogg"

    .line 1159
    .line 1160
    goto :goto_2

    .line 1161
    :pswitch_17
    const-string v0, "application/vnd.ms-outlook"

    .line 1162
    .line 1163
    goto :goto_2

    .line 1164
    :pswitch_18
    const-string v0, "application/vnd.mpohun.certificate"

    .line 1165
    .line 1166
    goto :goto_2

    .line 1167
    :pswitch_19
    const-string v0, "video/quicktime"

    .line 1168
    .line 1169
    goto :goto_2

    .line 1170
    :pswitch_1a
    const-string v0, "video/x-m4v"

    .line 1171
    .line 1172
    goto :goto_2

    .line 1173
    :pswitch_1b
    const-string v0, "video/vnd.mpegurl"

    .line 1174
    .line 1175
    goto :goto_2

    .line 1176
    :pswitch_1c
    move-object v0, v12

    .line 1177
    goto :goto_2

    .line 1178
    :pswitch_1d
    const-string v0, "audio/x-mpegurl"

    .line 1179
    .line 1180
    goto :goto_2

    .line 1181
    :pswitch_1e
    const-string v0, "application/vnd.google-earth.kml+xml"

    .line 1182
    .line 1183
    goto :goto_2

    .line 1184
    :pswitch_1f
    const-string v0, "application/java-archive"

    .line 1185
    .line 1186
    goto :goto_2

    .line 1187
    :pswitch_20
    const-string v0, "application/gpx+xml"

    .line 1188
    .line 1189
    goto :goto_2

    .line 1190
    :pswitch_21
    const-string v0, "image/gif"

    .line 1191
    .line 1192
    goto :goto_2

    .line 1193
    :pswitch_22
    const-string v0, "application/msword"

    .line 1194
    .line 1195
    goto :goto_2

    .line 1196
    :pswitch_23
    const-string v0, "application/vnd.ms-excel"

    .line 1197
    .line 1198
    goto :goto_2

    .line 1199
    :pswitch_24
    const-string v0, "image/bmp"

    .line 1200
    .line 1201
    goto :goto_2

    .line 1202
    :pswitch_25
    const-string v0, "application/octet-stream"

    .line 1203
    .line 1204
    goto :goto_2

    .line 1205
    :pswitch_26
    const-string v0, "video/x-msvideo"

    .line 1206
    .line 1207
    goto :goto_2

    .line 1208
    :pswitch_27
    const-string v0, "video/x-ms-asf"

    .line 1209
    .line 1210
    goto :goto_2

    .line 1211
    :pswitch_28
    const-string v0, "application/vnd.android.package-archive"

    .line 1212
    .line 1213
    goto :goto_2

    .line 1214
    :pswitch_29
    const-string v0, "video/3gpp"

    .line 1215
    .line 1216
    goto :goto_2

    .line 1217
    :pswitch_2a
    const-string v0, "application/x-javascript"

    .line 1218
    .line 1219
    goto :goto_2

    .line 1220
    :pswitch_2b
    const-string v0, "application/x-gzip"

    .line 1221
    .line 1222
    goto :goto_2

    .line 1223
    :pswitch_2c
    const-string v0, "application/x-compress"

    .line 1224
    .line 1225
    goto :goto_2

    .line 1226
    :pswitch_2d
    const-string v0, "application/x-bittorrent"

    .line 1227
    .line 1228
    :goto_2
    :pswitch_2e
    iput-object v0, v1, LO1/a;->p:Ljava/lang/String;

    .line 1229
    .line 1230
    :goto_3
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 1231
    .line 1232
    iget-object v3, v1, LO1/a;->k:Landroid/content/Context;

    .line 1233
    .line 1234
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v3

    .line 1238
    iget-object v3, v3, Landroid/content/pm/ApplicationInfo;->dataDir:Ljava/lang/String;

    .line 1239
    .line 1240
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1241
    .line 1242
    .line 1243
    invoke-virtual {v0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v0

    .line 1247
    new-instance v3, Ljava/io/File;

    .line 1248
    .line 1249
    iget-object v5, v1, LO1/a;->o:Ljava/lang/String;

    .line 1250
    .line 1251
    invoke-direct {v3, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1252
    .line 1253
    .line 1254
    invoke-virtual {v3}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v3

    .line 1258
    iget-object v5, v1, LO1/a;->k:Landroid/content/Context;

    .line 1259
    .line 1260
    const/4 v9, 0x0

    .line 1261
    invoke-virtual {v5, v9}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v5

    .line 1265
    invoke-virtual {v5}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v5

    .line 1269
    invoke-virtual {v3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1270
    .line 1271
    .line 1272
    move-result v0

    .line 1273
    if-nez v0, :cond_48

    .line 1274
    .line 1275
    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1276
    .line 1277
    .line 1278
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1279
    if-nez v0, :cond_48

    .line 1280
    .line 1281
    :goto_4
    move v0, v4

    .line 1282
    goto :goto_6

    .line 1283
    :catch_0
    move-exception v0

    .line 1284
    goto :goto_5

    .line 1285
    :cond_48
    move v0, v2

    .line 1286
    goto :goto_6

    .line 1287
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 1288
    .line 1289
    .line 1290
    goto :goto_4

    .line 1291
    :goto_6
    if-eqz v0, :cond_57

    .line 1292
    .line 1293
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1294
    .line 1295
    if-lt v0, v6, :cond_4c

    .line 1296
    .line 1297
    invoke-virtual {v1}, LO1/a;->d()Z

    .line 1298
    .line 1299
    .line 1300
    move-result v0

    .line 1301
    if-nez v0, :cond_49

    .line 1302
    .line 1303
    goto/16 :goto_9

    .line 1304
    .line 1305
    :cond_49
    const-string v17, "/Ringtones/"

    .line 1306
    .line 1307
    const-string v18, "/Download/"

    .line 1308
    .line 1309
    const-string v9, "/DCIM/"

    .line 1310
    .line 1311
    const-string v10, "/Pictures/"

    .line 1312
    .line 1313
    const-string v11, "/Movies/"

    .line 1314
    .line 1315
    const-string v12, "/Alarms/"

    .line 1316
    .line 1317
    const-string v13, "/Audiobooks/"

    .line 1318
    .line 1319
    const-string v14, "/Music/"

    .line 1320
    .line 1321
    const-string v15, "/Notifications/"

    .line 1322
    .line 1323
    const-string v16, "/Podcasts/"

    .line 1324
    .line 1325
    filled-new-array/range {v9 .. v18}, [Ljava/lang/String;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v0

    .line 1329
    move v3, v2

    .line 1330
    :goto_7
    if-ge v3, v7, :cond_4b

    .line 1331
    .line 1332
    aget-object v5, v0, v3

    .line 1333
    .line 1334
    iget-object v6, v1, LO1/a;->o:Ljava/lang/String;

    .line 1335
    .line 1336
    invoke-virtual {v6, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 1337
    .line 1338
    .line 1339
    move-result v5

    .line 1340
    if-eqz v5, :cond_4a

    .line 1341
    .line 1342
    move v0, v4

    .line 1343
    goto :goto_8

    .line 1344
    :cond_4a
    add-int/lit8 v3, v3, 0x1

    .line 1345
    .line 1346
    goto :goto_7

    .line 1347
    :cond_4b
    move v0, v2

    .line 1348
    :goto_8
    if-nez v0, :cond_4c

    .line 1349
    .line 1350
    invoke-static {}, LN1/b;->y()Z

    .line 1351
    .line 1352
    .line 1353
    move-result v0

    .line 1354
    if-nez v0, :cond_4c

    .line 1355
    .line 1356
    const/4 v0, -0x3

    .line 1357
    const-string v2, "Permission denied: android.Manifest.permission.MANAGE_EXTERNAL_STORAGE"

    .line 1358
    .line 1359
    invoke-virtual {v1, v0, v2}, LO1/a;->e(ILjava/lang/String;)V

    .line 1360
    .line 1361
    .line 1362
    return-void

    .line 1363
    :cond_4c
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1364
    .line 1365
    const-string v3, "android.permission.READ_MEDIA_AUDIO"

    .line 1366
    .line 1367
    const-string v5, "android.permission.READ_MEDIA_VIDEO"

    .line 1368
    .line 1369
    const-string v6, "android.permission.READ_MEDIA_IMAGES"

    .line 1370
    .line 1371
    const-string v7, "android.permission.READ_EXTERNAL_STORAGE"

    .line 1372
    .line 1373
    const-string v9, "image"

    .line 1374
    .line 1375
    const-string v10, "video"

    .line 1376
    .line 1377
    const-string v11, "audio"

    .line 1378
    .line 1379
    if-ge v0, v8, :cond_4d

    .line 1380
    .line 1381
    invoke-virtual {v1, v7}, LO1/a;->c(Ljava/lang/String;)Z

    .line 1382
    .line 1383
    .line 1384
    move-result v12

    .line 1385
    if-nez v12, :cond_51

    .line 1386
    .line 1387
    :cond_4d
    if-lt v0, v8, :cond_4e

    .line 1388
    .line 1389
    iget-object v12, v1, LO1/a;->p:Ljava/lang/String;

    .line 1390
    .line 1391
    invoke-virtual {v12, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1392
    .line 1393
    .line 1394
    move-result v12

    .line 1395
    if-eqz v12, :cond_4e

    .line 1396
    .line 1397
    invoke-virtual {v1, v6}, LO1/a;->c(Ljava/lang/String;)Z

    .line 1398
    .line 1399
    .line 1400
    move-result v12

    .line 1401
    if-nez v12, :cond_51

    .line 1402
    .line 1403
    :cond_4e
    if-lt v0, v8, :cond_4f

    .line 1404
    .line 1405
    iget-object v12, v1, LO1/a;->p:Ljava/lang/String;

    .line 1406
    .line 1407
    invoke-virtual {v12, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1408
    .line 1409
    .line 1410
    move-result v12

    .line 1411
    if-eqz v12, :cond_4f

    .line 1412
    .line 1413
    invoke-virtual {v1, v5}, LO1/a;->c(Ljava/lang/String;)Z

    .line 1414
    .line 1415
    .line 1416
    move-result v12

    .line 1417
    if-nez v12, :cond_51

    .line 1418
    .line 1419
    :cond_4f
    if-lt v0, v8, :cond_50

    .line 1420
    .line 1421
    iget-object v12, v1, LO1/a;->p:Ljava/lang/String;

    .line 1422
    .line 1423
    invoke-virtual {v12, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1424
    .line 1425
    .line 1426
    move-result v12

    .line 1427
    if-eqz v12, :cond_50

    .line 1428
    .line 1429
    invoke-virtual {v1, v3}, LO1/a;->c(Ljava/lang/String;)Z

    .line 1430
    .line 1431
    .line 1432
    move-result v12

    .line 1433
    if-nez v12, :cond_51

    .line 1434
    .line 1435
    :cond_50
    if-lt v0, v8, :cond_52

    .line 1436
    .line 1437
    iget-object v12, v1, LO1/a;->p:Ljava/lang/String;

    .line 1438
    .line 1439
    invoke-virtual {v12, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1440
    .line 1441
    .line 1442
    move-result v12

    .line 1443
    if-nez v12, :cond_52

    .line 1444
    .line 1445
    iget-object v12, v1, LO1/a;->p:Ljava/lang/String;

    .line 1446
    .line 1447
    invoke-virtual {v12, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1448
    .line 1449
    .line 1450
    move-result v12

    .line 1451
    if-nez v12, :cond_52

    .line 1452
    .line 1453
    iget-object v12, v1, LO1/a;->p:Ljava/lang/String;

    .line 1454
    .line 1455
    invoke-virtual {v12, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1456
    .line 1457
    .line 1458
    move-result v12

    .line 1459
    if-nez v12, :cond_52

    .line 1460
    .line 1461
    :cond_51
    move v2, v4

    .line 1462
    :cond_52
    if-eqz v2, :cond_53

    .line 1463
    .line 1464
    invoke-virtual {v1}, LO1/a;->f()V

    .line 1465
    .line 1466
    .line 1467
    goto :goto_9

    .line 1468
    :cond_53
    const v2, 0x8298

    .line 1469
    .line 1470
    .line 1471
    if-ge v0, v8, :cond_54

    .line 1472
    .line 1473
    iget-object v0, v1, LO1/a;->l:Landroid/app/Activity;

    .line 1474
    .line 1475
    filled-new-array {v7}, [Ljava/lang/String;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v3

    .line 1479
    invoke-static {v0, v3, v2}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 1480
    .line 1481
    .line 1482
    goto :goto_9

    .line 1483
    :cond_54
    iget-object v0, v1, LO1/a;->p:Ljava/lang/String;

    .line 1484
    .line 1485
    invoke-virtual {v0, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1486
    .line 1487
    .line 1488
    move-result v0

    .line 1489
    if-eqz v0, :cond_55

    .line 1490
    .line 1491
    iget-object v0, v1, LO1/a;->l:Landroid/app/Activity;

    .line 1492
    .line 1493
    filled-new-array {v6}, [Ljava/lang/String;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v3

    .line 1497
    invoke-static {v0, v3, v2}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 1498
    .line 1499
    .line 1500
    goto :goto_9

    .line 1501
    :cond_55
    iget-object v0, v1, LO1/a;->p:Ljava/lang/String;

    .line 1502
    .line 1503
    invoke-virtual {v0, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1504
    .line 1505
    .line 1506
    move-result v0

    .line 1507
    if-eqz v0, :cond_56

    .line 1508
    .line 1509
    iget-object v0, v1, LO1/a;->l:Landroid/app/Activity;

    .line 1510
    .line 1511
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v3

    .line 1515
    invoke-static {v0, v3, v2}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 1516
    .line 1517
    .line 1518
    goto :goto_9

    .line 1519
    :cond_56
    iget-object v0, v1, LO1/a;->p:Ljava/lang/String;

    .line 1520
    .line 1521
    invoke-virtual {v0, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1522
    .line 1523
    .line 1524
    move-result v0

    .line 1525
    if-eqz v0, :cond_58

    .line 1526
    .line 1527
    iget-object v0, v1, LO1/a;->l:Landroid/app/Activity;

    .line 1528
    .line 1529
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v3

    .line 1533
    invoke-static {v0, v3, v2}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 1534
    .line 1535
    .line 1536
    goto :goto_9

    .line 1537
    :cond_57
    invoke-virtual {v1}, LO1/a;->f()V

    .line 1538
    .line 1539
    .line 1540
    :cond_58
    :goto_9
    return-void

    .line 1541
    :cond_59
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1542
    .line 1543
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1544
    .line 1545
    .line 1546
    throw v0

    .line 1547
    :cond_5a
    move-object/from16 v0, p2

    .line 1548
    .line 1549
    check-cast v0, LM2/f;

    .line 1550
    .line 1551
    invoke-virtual {v0}, LM2/f;->a()V

    .line 1552
    .line 1553
    .line 1554
    iput-boolean v4, v1, LO1/a;->q:Z

    .line 1555
    .line 1556
    return-void

    .line 1557
    :sswitch_data_0
    .sparse-switch
        -0x43c766f0 -> :sswitch_44
        0x63 -> :sswitch_43
        0x68 -> :sswitch_42
        0x7a -> :sswitch_41
        0xcf3 -> :sswitch_40
        0xd49 -> :sswitch_3f
        0xe31 -> :sswitch_3e
        0xe55 -> :sswitch_3d
        0xcc5c -> :sswitch_3c
        0x17a1c -> :sswitch_3b
        0x17a74 -> :sswitch_3a
        0x17ad4 -> :sswitch_39
        0x17d07 -> :sswitch_38
        0x17d85 -> :sswitch_37
        0x181a3 -> :sswitch_36
        0x18206 -> :sswitch_35
        0x18538 -> :sswitch_34
        0x18a12 -> :sswitch_33
        0x18fc4 -> :sswitch_32
        0x190af -> :sswitch_31
        0x194e1 -> :sswitch_30
        0x19a1b -> :sswitch_2f
        0x19be1 -> :sswitch_2e
        0x19f4a -> :sswitch_2d
        0x19fcf -> :sswitch_2c
        0x19fda -> :sswitch_2b
        0x19fdb -> :sswitch_2a
        0x19fe9 -> :sswitch_29
        0x19fee -> :sswitch_28
        0x19fef -> :sswitch_27
        0x1a344 -> :sswitch_26
        0x1a6ef -> :sswitch_25
        0x1a6f0 -> :sswitch_24
        0x1a6f1 -> :sswitch_23
        0x1a714 -> :sswitch_22
        0x1a720 -> :sswitch_21
        0x1a722 -> :sswitch_20
        0x1a724 -> :sswitch_1f
        0x1a781 -> :sswitch_1e
        0x1ad8f -> :sswitch_1d
        0x1b0f2 -> :sswitch_1c
        0x1b229 -> :sswitch_1b
        0x1b273 -> :sswitch_1a
        0x1b274 -> :sswitch_19
        0x1ba64 -> :sswitch_18
        0x1bfa5 -> :sswitch_17
        0x1c067 -> :sswitch_16
        0x1c270 -> :sswitch_15
        0x1caec -> :sswitch_14
        0x1cc4b -> :sswitch_13
        0x1cc60 -> :sswitch_12
        0x1ccba -> :sswitch_11
        0x1cfff -> :sswitch_10
        0x1d017 -> :sswitch_f
        0x1d721 -> :sswitch_e
        0x2eaf24 -> :sswitch_d
        0x2f2240 -> :sswitch_c
        0x3091de -> :sswitch_b
        0x3107ab -> :sswitch_a
        0x31aa22 -> :sswitch_9
        0x31e068 -> :sswitch_8
        0x333d85 -> :sswitch_7
        0x333d90 -> :sswitch_6
        0x333dbd -> :sswitch_5
        0x349c84 -> :sswitch_4
        0x34a363 -> :sswitch_3
        0x357a27 -> :sswitch_2
        0x383059 -> :sswitch_1
        0x5a5a978 -> :sswitch_0
    .end sparse-switch

    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2d
        :pswitch_2
        :pswitch_2
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_2
        :pswitch_2
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_2
        :pswitch_23
        :pswitch_22
        :pswitch_25
        :pswitch_21
        :pswitch_20
        :pswitch_8
        :pswitch_1f
        :pswitch_7
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1c
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_2
        :pswitch_2e
        :pswitch_2e
        :pswitch_5
        :pswitch_19
        :pswitch_18
        :pswitch_6
        :pswitch_6
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_2
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_23
        :pswitch_2
        :pswitch_b
        :pswitch_2
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_2
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_25
    .end packed-switch
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO1/a;->onAttachedToActivity(Le3/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
