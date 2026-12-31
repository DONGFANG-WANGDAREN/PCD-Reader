.class public abstract LW2/d;
.super Landroid/app/Activity;
.source "SourceFile"

# interfaces
.implements LW2/f;
.implements Landroidx/lifecycle/q;


# static fields
.field public static final o:I


# instance fields
.field public k:Z

.field public l:LW2/g;

.field public final m:Landroidx/lifecycle/s;

.field public final n:Landroid/window/OnBackInvokedCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput v0, LW2/d;->o:I

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LW2/d;->k:Z

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x21

    .line 10
    .line 11
    if-ge v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v1, 0x22

    .line 16
    .line 17
    if-lt v0, v1, :cond_1

    .line 18
    .line 19
    new-instance v0, LW2/c;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LW2/c;-><init>(LW2/d;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v0, LW2/b;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1, p0}, LW2/b;-><init>(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iput-object v0, p0, LW2/d;->n:Landroid/window/OnBackInvokedCallback;

    .line 32
    .line 33
    new-instance v0, Landroidx/lifecycle/s;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Landroidx/lifecycle/s;-><init>(Landroidx/lifecycle/q;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LW2/d;->m:Landroidx/lifecycle/s;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final b()Landroidx/lifecycle/s;
    .locals 1

    .line 1
    iget-object v0, p0, LW2/d;->m:Landroidx/lifecycle/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "android.intent.action.RUN"

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "cached_engine_id"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "dart_entrypoint"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LW2/d;->g()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const-string v1, "io.flutter.Entrypoint"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    :goto_0
    if-eqz v0, :cond_2

    .line 37
    .line 38
    return-object v0

    .line 39
    :catch_0
    :cond_2
    const-string v0, "main"

    .line 40
    .line 41
    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "route"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LW2/d;->g()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const-string v1, "io.flutter.InitialRoute"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    return-object v0

    .line 35
    :catch_0
    :cond_1
    const/4 v0, 0x0

    .line 36
    return-object v0
.end method

.method public final g()Landroid/os/Bundle;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x80

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 16
    .line 17
    return-object v0
.end method

.method public final h(Z)V
    .locals 2

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, LW2/d;->k:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    if-lt p1, v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, LA2/b;->l(LW2/d;)Landroid/window/OnBackInvokedDispatcher;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, LW2/d;->n:Landroid/window/OnBackInvokedCallback;

    .line 18
    .line 19
    invoke-static {p1, v0}, LA2/b;->w(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, LW2/d;->k:Z

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    if-nez p1, :cond_1

    .line 27
    .line 28
    iget-boolean p1, p0, LW2/d;->k:Z

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    if-lt p1, v0, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, LA2/b;->l(LW2/d;)Landroid/window/OnBackInvokedDispatcher;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, LW2/d;->n:Landroid/window/OnBackInvokedCallback;

    .line 41
    .line 42
    invoke-static {p1, v0}, LA2/b;->C(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    iput-boolean p1, p0, LW2/d;->k:Z

    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public final i()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const-string v2, "destroy_engine_with_activity"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, LW2/d;->d()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, LW2/d;->l:LW2/g;

    .line 19
    .line 20
    iget-boolean v1, v1, LW2/g;->f:Z

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    :cond_1
    :goto_0
    return v0
.end method

.method public final j()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "enable_state_restoration"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0

    .line 23
    :cond_0
    invoke-virtual {p0}, LW2/d;->d()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    return v2

    .line 30
    :cond_1
    const/4 v0, 0x1

    .line 31
    return v0
.end method

.method public final k(Ljava/lang/String;)Z
    .locals 5

    .line 1
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, " "

    .line 5
    .line 6
    const-string v3, "FlutterActivity "

    .line 7
    .line 8
    const-string v4, "FlutterActivity"

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, " called after release."

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :cond_0
    iget-boolean v0, v0, LW2/g;->h:Z

    .line 44
    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p1, " called after detach."

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    return v1

    .line 78
    :cond_1
    const/4 p1, 0x1

    .line 79
    return p1
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 4

    .line 1
    const-string v0, "onActivityResult"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 10
    .line 11
    invoke-virtual {v0}, LW2/g;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 15
    .line 16
    if-eqz v1, :cond_4

    .line 17
    .line 18
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 22
    .line 23
    iget-object v0, v0, LX2/c;->d:LX2/d;

    .line 24
    .line 25
    invoke-virtual {v0}, LX2/d;->f()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    const-string v1, "FlutterEngineConnectionRegistry#onActivityResult"

    .line 32
    .line 33
    invoke-static {v1}, Lv3/a;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object v0, v0, LX2/d;->h:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lk/W0;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    new-instance v1, Ljava/util/HashSet;

    .line 44
    .line 45
    iget-object v0, v0, Lk/W0;->n:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Ljava/util/HashSet;

    .line 48
    .line 49
    invoke-direct {v1, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v1, 0x0

    .line 57
    :cond_0
    move v2, v1

    .line 58
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_2

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Lh3/r;

    .line 69
    .line 70
    invoke-interface {v3, p1, p2, p3}, Lh3/r;->a(IILandroid/content/Intent;)Z

    .line 71
    .line 72
    .line 73
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    if-nez v3, :cond_1

    .line 75
    .line 76
    if-eqz v2, :cond_0

    .line 77
    .line 78
    :cond_1
    const/4 v2, 0x1

    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception p1

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :goto_1
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :catchall_1
    move-exception p2

    .line 91
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    :goto_2
    throw p1

    .line 95
    :cond_3
    const-string p1, "FlutterEngineCxnRegstry"

    .line 96
    .line 97
    const-string p2, "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached."

    .line 98
    .line 99
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_4
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 104
    .line 105
    const-string p2, "onActivityResult() invoked before FlutterFragment was attached to an Activity."

    .line 106
    .line 107
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    :cond_5
    return-void
.end method

.method public final onBackPressed()V
    .locals 3

    .line 1
    const-string v0, "onBackPressed"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 10
    .line 11
    invoke-virtual {v0}, LW2/g;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, LX2/c;->i:Lg3/a;

    .line 19
    .line 20
    iget-object v0, v0, Lg3/a;->a:Lh3/p;

    .line 21
    .line 22
    const-string v1, "popRoute"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v1, v2, v2}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 30
    .line 31
    const-string v1, "Invoked onBackPressed() before FlutterFragment was attached to an Activity."

    .line 32
    .line 33
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v1}, LW2/d;->g()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const-string v3, "io.flutter.embedding.android.NormalTheme"

    .line 12
    .line 13
    const/4 v4, -0x1

    .line 14
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eq v2, v4, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/content/Context;->setTheme(I)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    const-string v2, "FlutterActivity"

    .line 25
    .line 26
    const-string v3, "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme."

    .line 27
    .line 28
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    :cond_0
    :goto_0
    invoke-super/range {p0 .. p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const-string v2, "enableOnBackInvokedCallbackState"

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {v1, v2}, LW2/d;->h(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    new-instance v2, LW2/g;

    .line 46
    .line 47
    invoke-direct {v2, v1}, LW2/g;-><init>(LW2/d;)V

    .line 48
    .line 49
    .line 50
    iput-object v2, v1, LW2/d;->l:LW2/g;

    .line 51
    .line 52
    invoke-virtual {v2}, LW2/g;->c()V

    .line 53
    .line 54
    .line 55
    iget-object v3, v2, LW2/g;->b:LX2/c;

    .line 56
    .line 57
    const/4 v4, 0x1

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    if-nez v3, :cond_29

    .line 61
    .line 62
    iget-object v3, v2, LW2/g;->a:LW2/d;

    .line 63
    .line 64
    invoke-virtual {v3}, LW2/d;->d()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    sget-object v7, LX2/j;->c:LX2/j;

    .line 71
    .line 72
    if-nez v7, :cond_2

    .line 73
    .line 74
    new-instance v7, LX2/j;

    .line 75
    .line 76
    invoke-direct {v7, v4}, LX2/j;-><init>(I)V

    .line 77
    .line 78
    .line 79
    sput-object v7, LX2/j;->c:LX2/j;

    .line 80
    .line 81
    :cond_2
    sget-object v7, LX2/j;->c:LX2/j;

    .line 82
    .line 83
    iget-object v7, v7, LX2/j;->a:Ljava/util/HashMap;

    .line 84
    .line 85
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    check-cast v7, LX2/c;

    .line 90
    .line 91
    iput-object v7, v2, LW2/g;->b:LX2/c;

    .line 92
    .line 93
    iput-boolean v4, v2, LW2/g;->f:Z

    .line 94
    .line 95
    if-eqz v7, :cond_3

    .line 96
    .line 97
    goto/16 :goto_7

    .line 98
    .line 99
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    const-string v2, "The requested cached FlutterEngine did not exist in the FlutterEngineCache: \'"

    .line 102
    .line 103
    const-string v4, "\'"

    .line 104
    .line 105
    invoke-static {v2, v3, v4}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw v0

    .line 113
    :cond_4
    iget-object v3, v2, LW2/g;->a:LW2/d;

    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    iput-object v6, v2, LW2/g;->b:LX2/c;

    .line 119
    .line 120
    iget-object v3, v2, LW2/g;->a:LW2/d;

    .line 121
    .line 122
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    const-string v7, "cached_engine_group_id"

    .line 127
    .line 128
    invoke-virtual {v3, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    if-eqz v3, :cond_8

    .line 133
    .line 134
    sget-object v7, LX2/j;->b:LX2/j;

    .line 135
    .line 136
    if-nez v7, :cond_6

    .line 137
    .line 138
    const-class v7, LX2/j;

    .line 139
    .line 140
    monitor-enter v7

    .line 141
    :try_start_1
    sget-object v8, LX2/j;->b:LX2/j;

    .line 142
    .line 143
    if-nez v8, :cond_5

    .line 144
    .line 145
    new-instance v8, LX2/j;

    .line 146
    .line 147
    invoke-direct {v8, v5}, LX2/j;-><init>(I)V

    .line 148
    .line 149
    .line 150
    sput-object v8, LX2/j;->b:LX2/j;

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :catchall_0
    move-exception v0

    .line 154
    goto :goto_2

    .line 155
    :cond_5
    :goto_1
    monitor-exit v7

    .line 156
    goto :goto_3

    .line 157
    :goto_2
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 158
    throw v0

    .line 159
    :cond_6
    :goto_3
    sget-object v7, LX2/j;->b:LX2/j;

    .line 160
    .line 161
    iget-object v7, v7, LX2/j;->a:Ljava/util/HashMap;

    .line 162
    .line 163
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    check-cast v7, LX2/i;

    .line 168
    .line 169
    if-eqz v7, :cond_7

    .line 170
    .line 171
    new-instance v3, LX2/h;

    .line 172
    .line 173
    iget-object v8, v2, LW2/g;->a:LW2/d;

    .line 174
    .line 175
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    invoke-direct {v3, v8}, LX2/h;-><init>(LW2/d;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v3}, LW2/g;->a(LX2/h;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7, v3}, LX2/i;->a(LX2/h;)LX2/c;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    iput-object v3, v2, LW2/g;->b:LX2/c;

    .line 189
    .line 190
    iput-boolean v5, v2, LW2/g;->f:Z

    .line 191
    .line 192
    goto/16 :goto_7

    .line 193
    .line 194
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 195
    .line 196
    const-string v2, "The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: \'"

    .line 197
    .line 198
    const-string v4, "\'"

    .line 199
    .line 200
    invoke-static {v2, v3, v4}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v0

    .line 208
    :cond_8
    iget-object v3, v2, LW2/g;->a:LW2/d;

    .line 209
    .line 210
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    if-nez v7, :cond_9

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_9
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-virtual {v3}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    :cond_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    if-eqz v7, :cond_d

    .line 241
    .line 242
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    check-cast v7, Ljava/lang/String;

    .line 247
    .line 248
    const-string v8, "--"

    .line 249
    .line 250
    invoke-static {v7}, LX2/f;->a(Ljava/lang/String;)LX2/e;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    if-nez v9, :cond_b

    .line 255
    .line 256
    invoke-virtual {v8, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v9

    .line 260
    invoke-static {v9}, LX2/f;->a(Ljava/lang/String;)LX2/e;

    .line 261
    .line 262
    .line 263
    move-result-object v9

    .line 264
    :cond_b
    if-nez v9, :cond_c

    .line 265
    .line 266
    new-instance v9, Ljava/lang/StringBuilder;

    .line 267
    .line 268
    invoke-direct {v9, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    const-string v7, "="

    .line 275
    .line 276
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    invoke-static {v7}, LX2/f;->a(Ljava/lang/String;)LX2/e;

    .line 284
    .line 285
    .line 286
    move-result-object v9

    .line 287
    :cond_c
    if-eqz v9, :cond_a

    .line 288
    .line 289
    :cond_d
    :goto_4
    new-instance v3, LX2/i;

    .line 290
    .line 291
    iget-object v7, v2, LW2/g;->a:LW2/d;

    .line 292
    .line 293
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 294
    .line 295
    .line 296
    iget-object v8, v2, LW2/g;->a:LW2/d;

    .line 297
    .line 298
    invoke-virtual {v8}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 299
    .line 300
    .line 301
    move-result-object v8

    .line 302
    const-string v9, "dart-flags"

    .line 303
    .line 304
    const-string v10, "enable-hcpp-and-surface-control"

    .line 305
    .line 306
    const-string v11, "enable-impeller"

    .line 307
    .line 308
    const-string v12, "trace-to-file"

    .line 309
    .line 310
    new-instance v13, Ljava/util/ArrayList;

    .line 311
    .line 312
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 313
    .line 314
    .line 315
    const-string v14, "trace-startup"

    .line 316
    .line 317
    invoke-virtual {v8, v14, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 318
    .line 319
    .line 320
    move-result v14

    .line 321
    if-eqz v14, :cond_e

    .line 322
    .line 323
    const-string v14, "--trace-startup"

    .line 324
    .line 325
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    :cond_e
    const-string v14, "start-paused"

    .line 329
    .line 330
    invoke-virtual {v8, v14, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 331
    .line 332
    .line 333
    move-result v14

    .line 334
    if-eqz v14, :cond_f

    .line 335
    .line 336
    const-string v14, "--start-paused"

    .line 337
    .line 338
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    :cond_f
    const-string v14, "vm-service-port"

    .line 342
    .line 343
    invoke-virtual {v8, v14, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 344
    .line 345
    .line 346
    move-result v14

    .line 347
    if-lez v14, :cond_10

    .line 348
    .line 349
    new-instance v15, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    const-string v6, "--vm-service-port="

    .line 352
    .line 353
    invoke-direct {v15, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v6

    .line 363
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    :cond_10
    const-string v6, "disable-service-auth-codes"

    .line 367
    .line 368
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 369
    .line 370
    .line 371
    move-result v6

    .line 372
    if-eqz v6, :cond_11

    .line 373
    .line 374
    const-string v6, "--disable-service-auth-codes"

    .line 375
    .line 376
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    :cond_11
    const-string v6, "endless-trace-buffer"

    .line 380
    .line 381
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 382
    .line 383
    .line 384
    move-result v6

    .line 385
    if-eqz v6, :cond_12

    .line 386
    .line 387
    const-string v6, "--endless-trace-buffer"

    .line 388
    .line 389
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    :cond_12
    const-string v6, "use-test-fonts"

    .line 393
    .line 394
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 395
    .line 396
    .line 397
    move-result v6

    .line 398
    if-eqz v6, :cond_13

    .line 399
    .line 400
    const-string v6, "--use-test-fonts"

    .line 401
    .line 402
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    :cond_13
    const-string v6, "enable-dart-profiling"

    .line 406
    .line 407
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 408
    .line 409
    .line 410
    move-result v6

    .line 411
    if-eqz v6, :cond_14

    .line 412
    .line 413
    const-string v6, "--enable-dart-profiling"

    .line 414
    .line 415
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    :cond_14
    const-string v6, "profile-startup"

    .line 419
    .line 420
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 421
    .line 422
    .line 423
    move-result v6

    .line 424
    if-eqz v6, :cond_15

    .line 425
    .line 426
    const-string v6, "--profile-startup"

    .line 427
    .line 428
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    :cond_15
    const-string v6, "enable-software-rendering"

    .line 432
    .line 433
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 434
    .line 435
    .line 436
    move-result v6

    .line 437
    if-eqz v6, :cond_16

    .line 438
    .line 439
    const-string v6, "--enable-software-rendering"

    .line 440
    .line 441
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    :cond_16
    const-string v6, "skia-deterministic-rendering"

    .line 445
    .line 446
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 447
    .line 448
    .line 449
    move-result v6

    .line 450
    if-eqz v6, :cond_17

    .line 451
    .line 452
    const-string v6, "--skia-deterministic-rendering"

    .line 453
    .line 454
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    :cond_17
    const-string v6, "trace-skia"

    .line 458
    .line 459
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 460
    .line 461
    .line 462
    move-result v6

    .line 463
    if-eqz v6, :cond_18

    .line 464
    .line 465
    const-string v6, "--trace-skia"

    .line 466
    .line 467
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    :cond_18
    const-string v6, "trace-skia-allowlist"

    .line 471
    .line 472
    invoke-virtual {v8, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v6

    .line 476
    if-eqz v6, :cond_19

    .line 477
    .line 478
    const-string v14, "--trace-skia-allowlist="

    .line 479
    .line 480
    invoke-virtual {v14, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v6

    .line 484
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    :cond_19
    const-string v6, "trace-systrace"

    .line 488
    .line 489
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 490
    .line 491
    .line 492
    move-result v6

    .line 493
    if-eqz v6, :cond_1a

    .line 494
    .line 495
    const-string v6, "--trace-systrace"

    .line 496
    .line 497
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 498
    .line 499
    .line 500
    :cond_1a
    invoke-virtual {v8, v12}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 501
    .line 502
    .line 503
    move-result v6

    .line 504
    if-eqz v6, :cond_1b

    .line 505
    .line 506
    new-instance v6, Ljava/lang/StringBuilder;

    .line 507
    .line 508
    const-string v14, "--trace-to-file="

    .line 509
    .line 510
    invoke-direct {v6, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v8, v12}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v12

    .line 517
    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v6

    .line 524
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1b
    const-string v6, "profile-microtasks"

    .line 528
    .line 529
    invoke-virtual {v8, v6}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 530
    .line 531
    .line 532
    move-result v6

    .line 533
    if-eqz v6, :cond_1c

    .line 534
    .line 535
    const-string v6, "--profile-microtasks"

    .line 536
    .line 537
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    :cond_1c
    invoke-virtual {v8, v11}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 541
    .line 542
    .line 543
    move-result v6

    .line 544
    if-eqz v6, :cond_1e

    .line 545
    .line 546
    invoke-virtual {v8, v11, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 547
    .line 548
    .line 549
    move-result v6

    .line 550
    if-eqz v6, :cond_1d

    .line 551
    .line 552
    const-string v6, "--enable-impeller=true"

    .line 553
    .line 554
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    goto :goto_5

    .line 558
    :cond_1d
    const-string v6, "--enable-impeller=false"

    .line 559
    .line 560
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 561
    .line 562
    .line 563
    :cond_1e
    :goto_5
    const-string v6, "enable-flutter-gpu"

    .line 564
    .line 565
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 566
    .line 567
    .line 568
    move-result v6

    .line 569
    if-eqz v6, :cond_1f

    .line 570
    .line 571
    const-string v6, "--enable-flutter-gpu"

    .line 572
    .line 573
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    :cond_1f
    const-string v6, "enable-vulkan-validation"

    .line 577
    .line 578
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 579
    .line 580
    .line 581
    move-result v6

    .line 582
    if-eqz v6, :cond_20

    .line 583
    .line 584
    const-string v6, "--enable-vulkan-validation"

    .line 585
    .line 586
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    :cond_20
    invoke-virtual {v8, v10}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 590
    .line 591
    .line 592
    move-result v6

    .line 593
    if-eqz v6, :cond_22

    .line 594
    .line 595
    invoke-virtual {v8, v10, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 596
    .line 597
    .line 598
    move-result v6

    .line 599
    if-eqz v6, :cond_21

    .line 600
    .line 601
    const-string v6, "--enable-hcpp-and-surface-control=true"

    .line 602
    .line 603
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 604
    .line 605
    .line 606
    goto :goto_6

    .line 607
    :cond_21
    const-string v6, "--enable-hcpp-and-surface-control=false"

    .line 608
    .line 609
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    :cond_22
    :goto_6
    const-string v6, "dump-skp-on-shader-compilation"

    .line 613
    .line 614
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 615
    .line 616
    .line 617
    move-result v6

    .line 618
    if-eqz v6, :cond_23

    .line 619
    .line 620
    const-string v6, "--dump-skp-on-shader-compilation"

    .line 621
    .line 622
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    :cond_23
    const-string v6, "cache-sksl"

    .line 626
    .line 627
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 628
    .line 629
    .line 630
    move-result v6

    .line 631
    if-eqz v6, :cond_24

    .line 632
    .line 633
    const-string v6, "--cache-sksl"

    .line 634
    .line 635
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 636
    .line 637
    .line 638
    :cond_24
    const-string v6, "purge-persistent-cache"

    .line 639
    .line 640
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 641
    .line 642
    .line 643
    move-result v6

    .line 644
    if-eqz v6, :cond_25

    .line 645
    .line 646
    const-string v6, "--purge-persistent-cache"

    .line 647
    .line 648
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 649
    .line 650
    .line 651
    :cond_25
    const-string v6, "verbose-logging"

    .line 652
    .line 653
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 654
    .line 655
    .line 656
    move-result v6

    .line 657
    if-eqz v6, :cond_26

    .line 658
    .line 659
    const-string v6, "--verbose-logging"

    .line 660
    .line 661
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 662
    .line 663
    .line 664
    :cond_26
    const-string v6, "test-flag"

    .line 665
    .line 666
    invoke-virtual {v8, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 667
    .line 668
    .line 669
    move-result v6

    .line 670
    if-eqz v6, :cond_27

    .line 671
    .line 672
    const-string v6, "--test-flag"

    .line 673
    .line 674
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 675
    .line 676
    .line 677
    :cond_27
    invoke-virtual {v8, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 678
    .line 679
    .line 680
    move-result v6

    .line 681
    if-eqz v6, :cond_28

    .line 682
    .line 683
    new-instance v6, Ljava/lang/StringBuilder;

    .line 684
    .line 685
    const-string v10, "--dart-flags="

    .line 686
    .line 687
    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    invoke-virtual {v8, v9}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v8

    .line 694
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 695
    .line 696
    .line 697
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 698
    .line 699
    .line 700
    move-result-object v6

    .line 701
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 702
    .line 703
    .line 704
    :cond_28
    new-instance v6, Ljava/util/HashSet;

    .line 705
    .line 706
    invoke-direct {v6, v13}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {v6}, Ljava/util/HashSet;->size()I

    .line 710
    .line 711
    .line 712
    move-result v8

    .line 713
    new-array v8, v8, [Ljava/lang/String;

    .line 714
    .line 715
    invoke-virtual {v6, v8}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v6

    .line 719
    check-cast v6, [Ljava/lang/String;

    .line 720
    .line 721
    invoke-direct {v3, v7, v6}, LX2/i;-><init>(LW2/d;[Ljava/lang/String;)V

    .line 722
    .line 723
    .line 724
    new-instance v6, LX2/h;

    .line 725
    .line 726
    iget-object v7, v2, LW2/g;->a:LW2/d;

    .line 727
    .line 728
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 729
    .line 730
    .line 731
    invoke-direct {v6, v7}, LX2/h;-><init>(LW2/d;)V

    .line 732
    .line 733
    .line 734
    iput-boolean v5, v6, LX2/h;->k:Z

    .line 735
    .line 736
    iget-object v7, v2, LW2/g;->a:LW2/d;

    .line 737
    .line 738
    invoke-virtual {v7}, LW2/d;->j()Z

    .line 739
    .line 740
    .line 741
    move-result v7

    .line 742
    iput-boolean v7, v6, LX2/h;->l:Z

    .line 743
    .line 744
    invoke-virtual {v2, v6}, LW2/g;->a(LX2/h;)V

    .line 745
    .line 746
    .line 747
    invoke-virtual {v3, v6}, LX2/i;->a(LX2/h;)LX2/c;

    .line 748
    .line 749
    .line 750
    move-result-object v3

    .line 751
    iput-object v3, v2, LW2/g;->b:LX2/c;

    .line 752
    .line 753
    iput-boolean v5, v2, LW2/g;->f:Z

    .line 754
    .line 755
    :cond_29
    :goto_7
    iget-object v3, v2, LW2/g;->a:LW2/d;

    .line 756
    .line 757
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 758
    .line 759
    .line 760
    iget-object v3, v2, LW2/g;->b:LX2/c;

    .line 761
    .line 762
    iget-object v3, v3, LX2/c;->d:LX2/d;

    .line 763
    .line 764
    iget-object v6, v2, LW2/g;->a:LW2/d;

    .line 765
    .line 766
    iget-object v6, v6, LW2/d;->m:Landroidx/lifecycle/s;

    .line 767
    .line 768
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 769
    .line 770
    .line 771
    const-string v7, "FlutterEngineConnectionRegistry#attachToActivity"

    .line 772
    .line 773
    invoke-static {v7}, Lv3/a;->b(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    :try_start_2
    iget-object v7, v3, LX2/d;->g:Ljava/lang/Object;

    .line 777
    .line 778
    check-cast v7, LW2/g;

    .line 779
    .line 780
    if-eqz v7, :cond_2a

    .line 781
    .line 782
    invoke-virtual {v7}, LW2/g;->b()V

    .line 783
    .line 784
    .line 785
    goto :goto_8

    .line 786
    :catchall_1
    move-exception v0

    .line 787
    move-object v2, v0

    .line 788
    goto/16 :goto_1e

    .line 789
    .line 790
    :cond_2a
    :goto_8
    invoke-virtual {v3}, LX2/d;->e()V

    .line 791
    .line 792
    .line 793
    iput-object v2, v3, LX2/d;->g:Ljava/lang/Object;

    .line 794
    .line 795
    iget-object v7, v2, LW2/g;->a:LW2/d;

    .line 796
    .line 797
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 798
    .line 799
    .line 800
    invoke-virtual {v3, v7, v6}, LX2/d;->b(LW2/d;Landroidx/lifecycle/s;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 801
    .line 802
    .line 803
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 804
    .line 805
    .line 806
    iget-object v3, v2, LW2/g;->a:LW2/d;

    .line 807
    .line 808
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 809
    .line 810
    .line 811
    iget-object v6, v2, LW2/g;->a:LW2/d;

    .line 812
    .line 813
    iget-object v7, v2, LW2/g;->b:LX2/c;

    .line 814
    .line 815
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 816
    .line 817
    .line 818
    new-instance v8, Lio/flutter/plugin/platform/f;

    .line 819
    .line 820
    iget-object v7, v7, LX2/c;->l:Ld2/j;

    .line 821
    .line 822
    invoke-direct {v8, v6, v7, v6}, Lio/flutter/plugin/platform/f;-><init>(LW2/d;Ld2/j;LW2/d;)V

    .line 823
    .line 824
    .line 825
    iput-object v8, v2, LW2/g;->d:Lio/flutter/plugin/platform/f;

    .line 826
    .line 827
    iget-object v6, v2, LW2/g;->a:LW2/d;

    .line 828
    .line 829
    iget-object v7, v2, LW2/g;->b:LX2/c;

    .line 830
    .line 831
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 832
    .line 833
    .line 834
    new-instance v6, Lc0/k;

    .line 835
    .line 836
    sget v8, LW2/d;->o:I

    .line 837
    .line 838
    iget-object v7, v7, LX2/c;->n:La3/b;

    .line 839
    .line 840
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 841
    .line 842
    .line 843
    iput-object v3, v6, Lc0/k;->l:Ljava/lang/Object;

    .line 844
    .line 845
    iput v8, v6, Lc0/k;->k:I

    .line 846
    .line 847
    iput-object v7, v6, Lc0/k;->m:Ljava/lang/Object;

    .line 848
    .line 849
    iput-object v6, v7, La3/b;->l:Ljava/lang/Object;

    .line 850
    .line 851
    iput-object v6, v2, LW2/g;->e:Lc0/k;

    .line 852
    .line 853
    iget-object v3, v2, LW2/g;->a:LW2/d;

    .line 854
    .line 855
    iget-object v6, v2, LW2/g;->b:LX2/c;

    .line 856
    .line 857
    check-cast v3, Lcom/mindcloudgo/go/MainActivity;

    .line 858
    .line 859
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 860
    .line 861
    .line 862
    const-string v7, "flutterEngine"

    .line 863
    .line 864
    invoke-static {v6, v7}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 865
    .line 866
    .line 867
    iget-object v7, v3, LW2/d;->l:LW2/g;

    .line 868
    .line 869
    iget-boolean v7, v7, LW2/g;->f:Z

    .line 870
    .line 871
    if-eqz v7, :cond_2b

    .line 872
    .line 873
    goto :goto_9

    .line 874
    :cond_2b
    invoke-static {v6}, LV/i;->A(LX2/c;)V

    .line 875
    .line 876
    .line 877
    :goto_9
    sget-object v7, LL2/i0;->a:LL2/i0;

    .line 878
    .line 879
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 880
    .line 881
    .line 882
    move-result-object v7

    .line 883
    const-string v8, "getApplicationContext(...)"

    .line 884
    .line 885
    invoke-static {v7, v8}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 886
    .line 887
    .line 888
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 889
    .line 890
    .line 891
    sget-object v7, LL2/i0;->C:Lcom/mindcloudgo/go/MainActivity;

    .line 892
    .line 893
    if-eqz v7, :cond_2c

    .line 894
    .line 895
    move v7, v4

    .line 896
    goto :goto_a

    .line 897
    :cond_2c
    move v7, v5

    .line 898
    :goto_a
    sput-object v3, LL2/i0;->C:Lcom/mindcloudgo/go/MainActivity;

    .line 899
    .line 900
    sget-boolean v8, LL2/i0;->g:Z

    .line 901
    .line 902
    if-eqz v8, :cond_2d

    .line 903
    .line 904
    if-nez v7, :cond_33

    .line 905
    .line 906
    invoke-static {}, LL2/i0;->c()Z

    .line 907
    .line 908
    .line 909
    move-result v8

    .line 910
    if-eqz v8, :cond_2d

    .line 911
    .line 912
    goto :goto_f

    .line 913
    :cond_2d
    sget-object v8, LL2/i0;->d:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 914
    .line 915
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 916
    .line 917
    .line 918
    move-result-object v9

    .line 919
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 920
    .line 921
    .line 922
    move-result v10

    .line 923
    if-nez v10, :cond_2e

    .line 924
    .line 925
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 926
    .line 927
    .line 928
    move-result v10

    .line 929
    goto :goto_b

    .line 930
    :cond_2e
    move v10, v5

    .line 931
    :goto_b
    move v11, v5

    .line 932
    :goto_c
    if-ge v11, v10, :cond_2f

    .line 933
    .line 934
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 935
    .line 936
    .line 937
    add-int/lit8 v11, v11, 0x1

    .line 938
    .line 939
    goto :goto_c

    .line 940
    :cond_2f
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 941
    .line 942
    .line 943
    move-result-object v8

    .line 944
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 945
    .line 946
    .line 947
    :try_start_3
    sget-boolean v11, LL2/i0;->g:Z

    .line 948
    .line 949
    if-eqz v11, :cond_30

    .line 950
    .line 951
    if-nez v7, :cond_30

    .line 952
    .line 953
    sget-object v7, LL2/i0;->a:LL2/i0;

    .line 954
    .line 955
    invoke-static {}, LL2/i0;->c()Z

    .line 956
    .line 957
    .line 958
    move-result v7

    .line 959
    if-nez v7, :cond_30

    .line 960
    .line 961
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDestroy()V

    .line 962
    .line 963
    .line 964
    sput-boolean v5, LL2/i0;->g:Z

    .line 965
    .line 966
    goto :goto_d

    .line 967
    :catchall_2
    move-exception v0

    .line 968
    goto/16 :goto_1d

    .line 969
    .line 970
    :cond_30
    :goto_d
    sget-boolean v7, LL2/i0;->g:Z

    .line 971
    .line 972
    if-nez v7, :cond_31

    .line 973
    .line 974
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeCreate()V

    .line 975
    .line 976
    .line 977
    sput-boolean v4, LL2/i0;->g:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 978
    .line 979
    :cond_31
    move v7, v5

    .line 980
    :goto_e
    if-ge v7, v10, :cond_32

    .line 981
    .line 982
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 983
    .line 984
    .line 985
    add-int/lit8 v7, v7, 0x1

    .line 986
    .line 987
    goto :goto_e

    .line 988
    :cond_32
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 989
    .line 990
    .line 991
    :cond_33
    :goto_f
    iput-boolean v4, v3, Lcom/mindcloudgo/go/MainActivity;->p:Z

    .line 992
    .line 993
    invoke-static {}, Lcom/example/mindcloudgo/UsbBridge;->init()V

    .line 994
    .line 995
    .line 996
    new-instance v7, Lh3/p;

    .line 997
    .line 998
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 999
    .line 1000
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1001
    .line 1002
    const-string v9, "com.mindcloudgo.go/odin"

    .line 1003
    .line 1004
    invoke-direct {v7, v8, v9}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1005
    .line 1006
    .line 1007
    new-instance v8, LL2/J;

    .line 1008
    .line 1009
    invoke-direct {v8, v3, v5}, LL2/J;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v7, v8}, Lh3/p;->b(Lh3/n;)V

    .line 1013
    .line 1014
    .line 1015
    const/4 v7, 0x0

    .line 1016
    invoke-virtual {v3, v7}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v8

    .line 1020
    if-eqz v8, :cond_34

    .line 1021
    .line 1022
    invoke-virtual {v8}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v7

    .line 1026
    if-nez v7, :cond_35

    .line 1027
    .line 1028
    :cond_34
    invoke-virtual {v3}, Landroid/content/Context;->getDataDir()Ljava/io/File;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v7

    .line 1032
    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v7

    .line 1036
    const-string v8, "/app_flutter"

    .line 1037
    .line 1038
    invoke-static {v7, v8}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v7

    .line 1042
    :cond_35
    const-string v8, "/logs"

    .line 1043
    .line 1044
    invoke-static {v7, v8}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v7

    .line 1048
    const-string v8, "/dumps"

    .line 1049
    .line 1050
    invoke-static {v7, v8}, Lq/a;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v8

    .line 1054
    new-instance v9, Ljava/io/File;

    .line 1055
    .line 1056
    invoke-direct {v9, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1057
    .line 1058
    .line 1059
    invoke-virtual {v9}, Ljava/io/File;->mkdirs()Z

    .line 1060
    .line 1061
    .line 1062
    new-instance v9, Ljava/io/File;

    .line 1063
    .line 1064
    invoke-direct {v9, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1065
    .line 1066
    .line 1067
    invoke-virtual {v9}, Ljava/io/File;->mkdirs()Z

    .line 1068
    .line 1069
    .line 1070
    const/16 v9, 0x64

    .line 1071
    .line 1072
    invoke-static {v7, v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetLogDir(Ljava/lang/String;I)V

    .line 1073
    .line 1074
    .line 1075
    invoke-static {v8, v9}, Lcom/mindcloudgo/go/McgNative;->nativeInstallCrashHandler(Ljava/lang/String;I)V

    .line 1076
    .line 1077
    .line 1078
    iget-object v7, v6, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 1079
    .line 1080
    iget-object v7, v7, Lio/flutter/plugin/platform/s;->k:Lio/flutter/plugin/platform/o;

    .line 1081
    .line 1082
    const-string v8, "mcg-video-view"

    .line 1083
    .line 1084
    new-instance v9, LL2/f0;

    .line 1085
    .line 1086
    sget-object v10, Lh3/u;->a:Lh3/u;

    .line 1087
    .line 1088
    invoke-direct {v9, v10}, Lio/flutter/plugin/platform/h;-><init>(Lh3/l;)V

    .line 1089
    .line 1090
    .line 1091
    invoke-virtual {v7, v8, v9}, Lio/flutter/plugin/platform/o;->c(Ljava/lang/String;Lio/flutter/plugin/platform/h;)V

    .line 1092
    .line 1093
    .line 1094
    iget-object v7, v6, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 1095
    .line 1096
    iget-object v7, v7, Lio/flutter/plugin/platform/s;->k:Lio/flutter/plugin/platform/o;

    .line 1097
    .line 1098
    const-string v8, "front-usb-camera-preview"

    .line 1099
    .line 1100
    new-instance v9, LL2/h;

    .line 1101
    .line 1102
    iget-object v10, v6, LX2/c;->c:LY2/b;

    .line 1103
    .line 1104
    iget-object v10, v10, LY2/b;->o:LC1/l;

    .line 1105
    .line 1106
    const-string v11, "getBinaryMessenger(...)"

    .line 1107
    .line 1108
    invoke-static {v10, v11}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1109
    .line 1110
    .line 1111
    invoke-direct {v9, v10}, LL2/h;-><init>(LC1/l;)V

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v7, v8, v9}, Lio/flutter/plugin/platform/o;->c(Ljava/lang/String;Lio/flutter/plugin/platform/h;)V

    .line 1115
    .line 1116
    .line 1117
    new-instance v7, LL2/v;

    .line 1118
    .line 1119
    invoke-direct {v7, v3, v5}, LL2/v;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1120
    .line 1121
    .line 1122
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->a:LL2/v;

    .line 1123
    .line 1124
    new-instance v7, LL2/w;

    .line 1125
    .line 1126
    invoke-direct {v7, v3, v4}, LL2/w;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1127
    .line 1128
    .line 1129
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->b:LL2/w;

    .line 1130
    .line 1131
    new-instance v7, LL2/v;

    .line 1132
    .line 1133
    const/4 v8, 0x2

    .line 1134
    invoke-direct {v7, v3, v8}, LL2/v;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1135
    .line 1136
    .line 1137
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->c:LL2/v;

    .line 1138
    .line 1139
    new-instance v7, LL2/x;

    .line 1140
    .line 1141
    const/4 v9, 0x4

    .line 1142
    invoke-direct {v7, v3, v9}, LL2/x;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1143
    .line 1144
    .line 1145
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->d:LL2/x;

    .line 1146
    .line 1147
    new-instance v7, LL2/y;

    .line 1148
    .line 1149
    invoke-direct {v7, v3, v4}, LL2/y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1150
    .line 1151
    .line 1152
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->e:LL2/y;

    .line 1153
    .line 1154
    new-instance v7, LL2/v;

    .line 1155
    .line 1156
    const/4 v10, 0x3

    .line 1157
    invoke-direct {v7, v3, v10}, LL2/v;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1158
    .line 1159
    .line 1160
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->f:LL2/v;

    .line 1161
    .line 1162
    new-instance v7, LL2/x;

    .line 1163
    .line 1164
    const/4 v11, 0x5

    .line 1165
    invoke-direct {v7, v3, v11}, LL2/x;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1166
    .line 1167
    .line 1168
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->g:LL2/x;

    .line 1169
    .line 1170
    new-instance v7, LL2/w;

    .line 1171
    .line 1172
    invoke-direct {v7, v3, v5}, LL2/w;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1173
    .line 1174
    .line 1175
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->h:LL2/w;

    .line 1176
    .line 1177
    new-instance v7, LL2/x;

    .line 1178
    .line 1179
    invoke-direct {v7, v3, v5}, LL2/x;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1180
    .line 1181
    .line 1182
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->i:LL2/x;

    .line 1183
    .line 1184
    new-instance v7, LL2/y;

    .line 1185
    .line 1186
    invoke-direct {v7, v3, v5}, LL2/y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1187
    .line 1188
    .line 1189
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->j:LL2/y;

    .line 1190
    .line 1191
    new-instance v7, LL2/x;

    .line 1192
    .line 1193
    invoke-direct {v7, v3, v4}, LL2/x;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1194
    .line 1195
    .line 1196
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->k:LL2/x;

    .line 1197
    .line 1198
    new-instance v7, LL2/x;

    .line 1199
    .line 1200
    invoke-direct {v7, v3, v8}, LL2/x;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1201
    .line 1202
    .line 1203
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->l:LL2/x;

    .line 1204
    .line 1205
    new-instance v7, LL2/x;

    .line 1206
    .line 1207
    invoke-direct {v7, v3, v10}, LL2/x;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1208
    .line 1209
    .line 1210
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->m:LL2/x;

    .line 1211
    .line 1212
    new-instance v7, LL2/v;

    .line 1213
    .line 1214
    invoke-direct {v7, v3, v4}, LL2/v;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1215
    .line 1216
    .line 1217
    sput-object v7, Lcom/mindcloudgo/go/McgNative;->n:LL2/v;

    .line 1218
    .line 1219
    new-instance v7, Lk/W0;

    .line 1220
    .line 1221
    invoke-direct {v7, v3, v10}, Lk/W0;-><init>(Landroid/content/Context;I)V

    .line 1222
    .line 1223
    .line 1224
    iput-object v7, v3, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 1225
    .line 1226
    new-instance v7, Lh3/p;

    .line 1227
    .line 1228
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1229
    .line 1230
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1231
    .line 1232
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->r:Ljava/lang/String;

    .line 1233
    .line 1234
    invoke-direct {v7, v12, v13}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1235
    .line 1236
    .line 1237
    new-instance v12, LL2/J;

    .line 1238
    .line 1239
    invoke-direct {v12, v3, v4}, LL2/J;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1240
    .line 1241
    .line 1242
    invoke-virtual {v7, v12}, Lh3/p;->b(Lh3/n;)V

    .line 1243
    .line 1244
    .line 1245
    new-instance v7, LC1/i;

    .line 1246
    .line 1247
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1248
    .line 1249
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1250
    .line 1251
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->s:Ljava/lang/String;

    .line 1252
    .line 1253
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1254
    .line 1255
    .line 1256
    new-instance v12, LL2/Y;

    .line 1257
    .line 1258
    const/16 v13, 0xd

    .line 1259
    .line 1260
    invoke-direct {v12, v3, v13}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1261
    .line 1262
    .line 1263
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1264
    .line 1265
    .line 1266
    new-instance v7, Lh3/p;

    .line 1267
    .line 1268
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1269
    .line 1270
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1271
    .line 1272
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->t:Ljava/lang/String;

    .line 1273
    .line 1274
    invoke-direct {v7, v12, v13}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1275
    .line 1276
    .line 1277
    new-instance v12, LL2/J;

    .line 1278
    .line 1279
    invoke-direct {v12, v3, v8}, LL2/J;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1280
    .line 1281
    .line 1282
    invoke-virtual {v7, v12}, Lh3/p;->b(Lh3/n;)V

    .line 1283
    .line 1284
    .line 1285
    new-instance v7, LC1/i;

    .line 1286
    .line 1287
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1288
    .line 1289
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1290
    .line 1291
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->u:Ljava/lang/String;

    .line 1292
    .line 1293
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1294
    .line 1295
    .line 1296
    new-instance v12, LL2/Y;

    .line 1297
    .line 1298
    const/16 v13, 0xe

    .line 1299
    .line 1300
    invoke-direct {v12, v3, v13}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1301
    .line 1302
    .line 1303
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1304
    .line 1305
    .line 1306
    new-instance v7, LC1/i;

    .line 1307
    .line 1308
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1309
    .line 1310
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1311
    .line 1312
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->v:Ljava/lang/String;

    .line 1313
    .line 1314
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1315
    .line 1316
    .line 1317
    new-instance v12, LL2/Y;

    .line 1318
    .line 1319
    const/16 v13, 0xf

    .line 1320
    .line 1321
    invoke-direct {v12, v3, v13}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1322
    .line 1323
    .line 1324
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1325
    .line 1326
    .line 1327
    new-instance v7, LC1/i;

    .line 1328
    .line 1329
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1330
    .line 1331
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1332
    .line 1333
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->w:Ljava/lang/String;

    .line 1334
    .line 1335
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1336
    .line 1337
    .line 1338
    new-instance v12, LL2/Y;

    .line 1339
    .line 1340
    const/16 v13, 0x10

    .line 1341
    .line 1342
    invoke-direct {v12, v3, v13}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1343
    .line 1344
    .line 1345
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1346
    .line 1347
    .line 1348
    new-instance v7, LC1/i;

    .line 1349
    .line 1350
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1351
    .line 1352
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1353
    .line 1354
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->x:Ljava/lang/String;

    .line 1355
    .line 1356
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1357
    .line 1358
    .line 1359
    new-instance v12, LL2/Y;

    .line 1360
    .line 1361
    const/16 v13, 0x11

    .line 1362
    .line 1363
    invoke-direct {v12, v3, v13}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1364
    .line 1365
    .line 1366
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1367
    .line 1368
    .line 1369
    new-instance v7, LC1/i;

    .line 1370
    .line 1371
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1372
    .line 1373
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1374
    .line 1375
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->y:Ljava/lang/String;

    .line 1376
    .line 1377
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1378
    .line 1379
    .line 1380
    new-instance v12, LL2/Y;

    .line 1381
    .line 1382
    const/16 v13, 0x12

    .line 1383
    .line 1384
    invoke-direct {v12, v3, v13}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1385
    .line 1386
    .line 1387
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1388
    .line 1389
    .line 1390
    new-instance v7, LC1/i;

    .line 1391
    .line 1392
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1393
    .line 1394
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1395
    .line 1396
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->z:Ljava/lang/String;

    .line 1397
    .line 1398
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1399
    .line 1400
    .line 1401
    new-instance v12, LL2/Y;

    .line 1402
    .line 1403
    invoke-direct {v12, v3, v5}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1404
    .line 1405
    .line 1406
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1407
    .line 1408
    .line 1409
    new-instance v7, LC1/i;

    .line 1410
    .line 1411
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1412
    .line 1413
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1414
    .line 1415
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->A:Ljava/lang/String;

    .line 1416
    .line 1417
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1418
    .line 1419
    .line 1420
    new-instance v12, LL2/Y;

    .line 1421
    .line 1422
    invoke-direct {v12, v3, v4}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1423
    .line 1424
    .line 1425
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1426
    .line 1427
    .line 1428
    new-instance v7, LC1/i;

    .line 1429
    .line 1430
    iget-object v12, v6, LX2/c;->c:LY2/b;

    .line 1431
    .line 1432
    iget-object v12, v12, LY2/b;->o:LC1/l;

    .line 1433
    .line 1434
    iget-object v13, v3, Lcom/mindcloudgo/go/MainActivity;->B:Ljava/lang/String;

    .line 1435
    .line 1436
    invoke-direct {v7, v12, v13}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1437
    .line 1438
    .line 1439
    new-instance v12, LL2/Y;

    .line 1440
    .line 1441
    invoke-direct {v12, v3, v8}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1442
    .line 1443
    .line 1444
    invoke-virtual {v7, v12}, LC1/i;->b0(Lh3/h;)V

    .line 1445
    .line 1446
    .line 1447
    new-instance v7, LC1/i;

    .line 1448
    .line 1449
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1450
    .line 1451
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1452
    .line 1453
    iget-object v12, v3, Lcom/mindcloudgo/go/MainActivity;->C:Ljava/lang/String;

    .line 1454
    .line 1455
    invoke-direct {v7, v8, v12}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1456
    .line 1457
    .line 1458
    new-instance v8, LL2/Y;

    .line 1459
    .line 1460
    invoke-direct {v8, v3, v10}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1461
    .line 1462
    .line 1463
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1464
    .line 1465
    .line 1466
    new-instance v7, LC1/i;

    .line 1467
    .line 1468
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1469
    .line 1470
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1471
    .line 1472
    iget-object v12, v3, Lcom/mindcloudgo/go/MainActivity;->D:Ljava/lang/String;

    .line 1473
    .line 1474
    invoke-direct {v7, v8, v12}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1475
    .line 1476
    .line 1477
    new-instance v8, LL2/Y;

    .line 1478
    .line 1479
    invoke-direct {v8, v3, v9}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1480
    .line 1481
    .line 1482
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1483
    .line 1484
    .line 1485
    new-instance v7, LC1/i;

    .line 1486
    .line 1487
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1488
    .line 1489
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1490
    .line 1491
    iget-object v9, v3, Lcom/mindcloudgo/go/MainActivity;->E:Ljava/lang/String;

    .line 1492
    .line 1493
    invoke-direct {v7, v8, v9}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1494
    .line 1495
    .line 1496
    new-instance v8, LL2/Y;

    .line 1497
    .line 1498
    invoke-direct {v8, v3, v11}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1499
    .line 1500
    .line 1501
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1502
    .line 1503
    .line 1504
    new-instance v7, LC1/i;

    .line 1505
    .line 1506
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1507
    .line 1508
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1509
    .line 1510
    iget-object v9, v3, Lcom/mindcloudgo/go/MainActivity;->F:Ljava/lang/String;

    .line 1511
    .line 1512
    invoke-direct {v7, v8, v9}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1513
    .line 1514
    .line 1515
    new-instance v8, LL2/Y;

    .line 1516
    .line 1517
    const/4 v9, 0x6

    .line 1518
    invoke-direct {v8, v3, v9}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1519
    .line 1520
    .line 1521
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1522
    .line 1523
    .line 1524
    new-instance v7, LC1/i;

    .line 1525
    .line 1526
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1527
    .line 1528
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1529
    .line 1530
    iget-object v9, v3, Lcom/mindcloudgo/go/MainActivity;->G:Ljava/lang/String;

    .line 1531
    .line 1532
    invoke-direct {v7, v8, v9}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1533
    .line 1534
    .line 1535
    new-instance v8, LL2/Y;

    .line 1536
    .line 1537
    const/4 v9, 0x7

    .line 1538
    invoke-direct {v8, v3, v9}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1539
    .line 1540
    .line 1541
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1542
    .line 1543
    .line 1544
    new-instance v7, LC1/i;

    .line 1545
    .line 1546
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1547
    .line 1548
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1549
    .line 1550
    iget-object v9, v3, Lcom/mindcloudgo/go/MainActivity;->H:Ljava/lang/String;

    .line 1551
    .line 1552
    invoke-direct {v7, v8, v9}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1553
    .line 1554
    .line 1555
    new-instance v8, LL2/Y;

    .line 1556
    .line 1557
    const/16 v9, 0x8

    .line 1558
    .line 1559
    invoke-direct {v8, v3, v9}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1560
    .line 1561
    .line 1562
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1563
    .line 1564
    .line 1565
    new-instance v7, LC1/i;

    .line 1566
    .line 1567
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1568
    .line 1569
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1570
    .line 1571
    iget-object v9, v3, Lcom/mindcloudgo/go/MainActivity;->I:Ljava/lang/String;

    .line 1572
    .line 1573
    invoke-direct {v7, v8, v9}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1574
    .line 1575
    .line 1576
    new-instance v8, LL2/Y;

    .line 1577
    .line 1578
    const/16 v9, 0x9

    .line 1579
    .line 1580
    invoke-direct {v8, v3, v9}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1581
    .line 1582
    .line 1583
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1584
    .line 1585
    .line 1586
    new-instance v7, LC1/i;

    .line 1587
    .line 1588
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1589
    .line 1590
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1591
    .line 1592
    iget-object v9, v3, Lcom/mindcloudgo/go/MainActivity;->J:Ljava/lang/String;

    .line 1593
    .line 1594
    invoke-direct {v7, v8, v9}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1595
    .line 1596
    .line 1597
    new-instance v8, LL2/Y;

    .line 1598
    .line 1599
    const/16 v9, 0xa

    .line 1600
    .line 1601
    invoke-direct {v8, v3, v9}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1602
    .line 1603
    .line 1604
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1605
    .line 1606
    .line 1607
    new-instance v7, LC1/i;

    .line 1608
    .line 1609
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1610
    .line 1611
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1612
    .line 1613
    iget-object v9, v3, Lcom/mindcloudgo/go/MainActivity;->K:Ljava/lang/String;

    .line 1614
    .line 1615
    invoke-direct {v7, v8, v9}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1616
    .line 1617
    .line 1618
    new-instance v8, LL2/Y;

    .line 1619
    .line 1620
    const/16 v9, 0xb

    .line 1621
    .line 1622
    invoke-direct {v8, v3, v9}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1623
    .line 1624
    .line 1625
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1626
    .line 1627
    .line 1628
    new-instance v7, LC1/i;

    .line 1629
    .line 1630
    iget-object v8, v6, LX2/c;->c:LY2/b;

    .line 1631
    .line 1632
    iget-object v8, v8, LY2/b;->o:LC1/l;

    .line 1633
    .line 1634
    iget-object v9, v3, Lcom/mindcloudgo/go/MainActivity;->L:Ljava/lang/String;

    .line 1635
    .line 1636
    invoke-direct {v7, v8, v9}, LC1/i;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1637
    .line 1638
    .line 1639
    new-instance v8, LL2/Y;

    .line 1640
    .line 1641
    const/16 v9, 0xc

    .line 1642
    .line 1643
    invoke-direct {v8, v3, v9}, LL2/Y;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1644
    .line 1645
    .line 1646
    invoke-virtual {v7, v8}, LC1/i;->b0(Lh3/h;)V

    .line 1647
    .line 1648
    .line 1649
    new-instance v7, Lh3/p;

    .line 1650
    .line 1651
    iget-object v6, v6, LX2/c;->c:LY2/b;

    .line 1652
    .line 1653
    iget-object v6, v6, LY2/b;->o:LC1/l;

    .line 1654
    .line 1655
    iget-object v8, v3, Lcom/mindcloudgo/go/MainActivity;->q:Ljava/lang/String;

    .line 1656
    .line 1657
    invoke-direct {v7, v6, v8}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 1658
    .line 1659
    .line 1660
    new-instance v6, LL2/J;

    .line 1661
    .line 1662
    invoke-direct {v6, v3, v10}, LL2/J;-><init>(Lcom/mindcloudgo/go/MainActivity;I)V

    .line 1663
    .line 1664
    .line 1665
    invoke-virtual {v7, v6}, Lh3/p;->b(Lh3/n;)V

    .line 1666
    .line 1667
    .line 1668
    iput-boolean v4, v2, LW2/g;->h:Z

    .line 1669
    .line 1670
    iget-object v2, v1, LW2/d;->l:LW2/g;

    .line 1671
    .line 1672
    invoke-virtual {v2}, LW2/g;->c()V

    .line 1673
    .line 1674
    .line 1675
    if-eqz v0, :cond_36

    .line 1676
    .line 1677
    const-string v3, "plugins"

    .line 1678
    .line 1679
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1680
    .line 1681
    .line 1682
    const-string v3, "framework"

    .line 1683
    .line 1684
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 1685
    .line 1686
    .line 1687
    move-result-object v0

    .line 1688
    move-object v7, v0

    .line 1689
    goto :goto_10

    .line 1690
    :cond_36
    const/4 v7, 0x0

    .line 1691
    :goto_10
    iget-object v0, v2, LW2/g;->a:LW2/d;

    .line 1692
    .line 1693
    invoke-virtual {v0}, LW2/d;->j()Z

    .line 1694
    .line 1695
    .line 1696
    move-result v0

    .line 1697
    if-eqz v0, :cond_39

    .line 1698
    .line 1699
    iget-object v0, v2, LW2/g;->b:LX2/c;

    .line 1700
    .line 1701
    iget-object v0, v0, LX2/c;->k:Lg3/k;

    .line 1702
    .line 1703
    iput-boolean v4, v0, Lg3/k;->e:Z

    .line 1704
    .line 1705
    iget-object v3, v0, Lg3/k;->d:LM2/f;

    .line 1706
    .line 1707
    if-eqz v3, :cond_37

    .line 1708
    .line 1709
    invoke-static {v7}, Lg3/k;->a([B)Ljava/util/HashMap;

    .line 1710
    .line 1711
    .line 1712
    move-result-object v6

    .line 1713
    invoke-virtual {v3, v6}, LM2/f;->c(Ljava/lang/Object;)V

    .line 1714
    .line 1715
    .line 1716
    const/4 v3, 0x0

    .line 1717
    iput-object v3, v0, Lg3/k;->d:LM2/f;

    .line 1718
    .line 1719
    iput-object v7, v0, Lg3/k;->b:[B

    .line 1720
    .line 1721
    goto :goto_11

    .line 1722
    :cond_37
    iget-boolean v3, v0, Lg3/k;->f:Z

    .line 1723
    .line 1724
    if-eqz v3, :cond_38

    .line 1725
    .line 1726
    iget-object v3, v0, Lg3/k;->c:Lh3/p;

    .line 1727
    .line 1728
    const-string v6, "push"

    .line 1729
    .line 1730
    invoke-static {v7}, Lg3/k;->a([B)Ljava/util/HashMap;

    .line 1731
    .line 1732
    .line 1733
    move-result-object v8

    .line 1734
    new-instance v9, LM2/f;

    .line 1735
    .line 1736
    invoke-direct {v9, v4, v0, v7}, LM2/f;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1737
    .line 1738
    .line 1739
    invoke-virtual {v3, v6, v8, v9}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 1740
    .line 1741
    .line 1742
    goto :goto_11

    .line 1743
    :cond_38
    iput-object v7, v0, Lg3/k;->b:[B

    .line 1744
    .line 1745
    :cond_39
    :goto_11
    iget-object v0, v2, LW2/g;->a:LW2/d;

    .line 1746
    .line 1747
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1748
    .line 1749
    .line 1750
    iget-object v0, v2, LW2/g;->b:LX2/c;

    .line 1751
    .line 1752
    iget-object v0, v0, LX2/c;->d:LX2/d;

    .line 1753
    .line 1754
    invoke-virtual {v0}, LX2/d;->f()Z

    .line 1755
    .line 1756
    .line 1757
    move-result v2

    .line 1758
    if-eqz v2, :cond_3c

    .line 1759
    .line 1760
    const-string v2, "FlutterEngineConnectionRegistry#onRestoreInstanceState"

    .line 1761
    .line 1762
    invoke-static {v2}, Lv3/a;->b(Ljava/lang/String;)V

    .line 1763
    .line 1764
    .line 1765
    :try_start_4
    iget-object v0, v0, LX2/d;->h:Ljava/lang/Object;

    .line 1766
    .line 1767
    check-cast v0, Lk/W0;

    .line 1768
    .line 1769
    iget-object v0, v0, Lk/W0;->q:Ljava/lang/Object;

    .line 1770
    .line 1771
    check-cast v0, Ljava/util/HashSet;

    .line 1772
    .line 1773
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1774
    .line 1775
    .line 1776
    move-result-object v0

    .line 1777
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1778
    .line 1779
    .line 1780
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 1781
    if-nez v2, :cond_3a

    .line 1782
    .line 1783
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 1784
    .line 1785
    .line 1786
    goto :goto_13

    .line 1787
    :cond_3a
    :try_start_5
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1788
    .line 1789
    .line 1790
    move-result-object v0

    .line 1791
    if-nez v0, :cond_3b

    .line 1792
    .line 1793
    const/16 v16, 0x0

    .line 1794
    .line 1795
    throw v16

    .line 1796
    :cond_3b
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1797
    .line 1798
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1799
    .line 1800
    .line 1801
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 1802
    :catchall_3
    move-exception v0

    .line 1803
    move-object v2, v0

    .line 1804
    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1805
    .line 1806
    .line 1807
    goto :goto_12

    .line 1808
    :catchall_4
    move-exception v0

    .line 1809
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1810
    .line 1811
    .line 1812
    :goto_12
    throw v2

    .line 1813
    :cond_3c
    const-string v0, "FlutterEngineCxnRegstry"

    .line 1814
    .line 1815
    const-string v2, "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached."

    .line 1816
    .line 1817
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1818
    .line 1819
    .line 1820
    :goto_13
    iget-object v0, v1, LW2/d;->m:Landroidx/lifecycle/s;

    .line 1821
    .line 1822
    sget-object v2, Landroidx/lifecycle/j;->ON_CREATE:Landroidx/lifecycle/j;

    .line 1823
    .line 1824
    invoke-virtual {v0, v2}, Landroidx/lifecycle/s;->e(Landroidx/lifecycle/j;)V

    .line 1825
    .line 1826
    .line 1827
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 1828
    .line 1829
    .line 1830
    move-result-object v0

    .line 1831
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    .line 1832
    .line 1833
    invoke-direct {v2, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 1834
    .line 1835
    .line 1836
    invoke-virtual {v0, v2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1837
    .line 1838
    .line 1839
    iget-object v0, v1, LW2/d;->l:LW2/g;

    .line 1840
    .line 1841
    sget v2, LW2/d;->o:I

    .line 1842
    .line 1843
    invoke-virtual {v0}, LW2/g;->c()V

    .line 1844
    .line 1845
    .line 1846
    iget-object v3, v0, LW2/g;->a:LW2/d;

    .line 1847
    .line 1848
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1849
    .line 1850
    .line 1851
    new-instance v3, LW2/j;

    .line 1852
    .line 1853
    iget-object v6, v0, LW2/g;->a:LW2/d;

    .line 1854
    .line 1855
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1856
    .line 1857
    .line 1858
    invoke-direct {v3, v6}, LW2/j;-><init>(LW2/d;)V

    .line 1859
    .line 1860
    .line 1861
    iget-object v6, v0, LW2/g;->a:LW2/d;

    .line 1862
    .line 1863
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1864
    .line 1865
    .line 1866
    invoke-virtual {v3, v5}, Landroid/view/TextureView;->setOpaque(Z)V

    .line 1867
    .line 1868
    .line 1869
    iget-object v6, v0, LW2/g;->a:LW2/d;

    .line 1870
    .line 1871
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1872
    .line 1873
    .line 1874
    new-instance v6, LW2/n;

    .line 1875
    .line 1876
    iget-object v7, v0, LW2/g;->a:LW2/d;

    .line 1877
    .line 1878
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1879
    .line 1880
    .line 1881
    invoke-direct {v6, v7, v3}, LW2/n;-><init>(LW2/d;LW2/j;)V

    .line 1882
    .line 1883
    .line 1884
    iput-object v6, v0, LW2/g;->c:LW2/n;

    .line 1885
    .line 1886
    iget-object v3, v0, LW2/g;->j:LW2/e;

    .line 1887
    .line 1888
    iget-object v6, v6, LW2/n;->o:Ljava/util/HashSet;

    .line 1889
    .line 1890
    invoke-virtual {v6, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1891
    .line 1892
    .line 1893
    iget-object v3, v0, LW2/g;->a:LW2/d;

    .line 1894
    .line 1895
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1896
    .line 1897
    .line 1898
    iget-object v7, v0, LW2/g;->c:LW2/n;

    .line 1899
    .line 1900
    iget-object v3, v0, LW2/g;->b:LX2/c;

    .line 1901
    .line 1902
    iget-object v12, v7, LW2/n;->F:LW2/e;

    .line 1903
    .line 1904
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1905
    .line 1906
    .line 1907
    invoke-virtual {v7}, LW2/n;->b()Z

    .line 1908
    .line 1909
    .line 1910
    move-result v6

    .line 1911
    if-eqz v6, :cond_3e

    .line 1912
    .line 1913
    iget-object v6, v7, LW2/n;->q:LX2/c;

    .line 1914
    .line 1915
    if-ne v3, v6, :cond_3d

    .line 1916
    .line 1917
    goto/16 :goto_1c

    .line 1918
    .line 1919
    :cond_3d
    invoke-virtual {v7}, LW2/n;->a()V

    .line 1920
    .line 1921
    .line 1922
    :cond_3e
    iput-object v3, v7, LW2/n;->q:LX2/c;

    .line 1923
    .line 1924
    iget-object v6, v3, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 1925
    .line 1926
    iget-boolean v8, v6, Lio/flutter/embedding/engine/renderer/j;->d:Z

    .line 1927
    .line 1928
    iput-boolean v8, v7, LW2/n;->p:Z

    .line 1929
    .line 1930
    iget-object v8, v7, LW2/n;->m:Landroid/view/View;

    .line 1931
    .line 1932
    invoke-interface {v8, v6}, Lio/flutter/embedding/engine/renderer/m;->b(Lio/flutter/embedding/engine/renderer/j;)V

    .line 1933
    .line 1934
    .line 1935
    invoke-virtual {v6, v12}, Lio/flutter/embedding/engine/renderer/j;->a(Lio/flutter/embedding/engine/renderer/k;)V

    .line 1936
    .line 1937
    .line 1938
    iget-boolean v8, v7, LW2/n;->k:Z

    .line 1939
    .line 1940
    if-eqz v8, :cond_3f

    .line 1941
    .line 1942
    iget-object v8, v7, LW2/n;->E:LW2/l;

    .line 1943
    .line 1944
    iget-object v6, v6, Lio/flutter/embedding/engine/renderer/j;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 1945
    .line 1946
    invoke-virtual {v6, v8}, Lio/flutter/embedding/engine/FlutterJNI;->addResizingFlutterUiListener(Lio/flutter/embedding/engine/renderer/l;)V

    .line 1947
    .line 1948
    .line 1949
    :cond_3f
    new-instance v6, Ld2/j;

    .line 1950
    .line 1951
    iget-object v8, v7, LW2/n;->q:LX2/c;

    .line 1952
    .line 1953
    iget-object v8, v8, LX2/c;->h:La3/b;

    .line 1954
    .line 1955
    invoke-direct {v6, v7, v8}, Ld2/j;-><init>(Lj3/a;La3/b;)V

    .line 1956
    .line 1957
    .line 1958
    iput-object v6, v7, LW2/n;->s:Ld2/j;

    .line 1959
    .line 1960
    new-instance v6, Lio/flutter/plugin/editing/k;

    .line 1961
    .line 1962
    iget-object v8, v7, LW2/n;->q:LX2/c;

    .line 1963
    .line 1964
    iget-object v9, v8, LX2/c;->r:Ld2/j;

    .line 1965
    .line 1966
    move-object v10, v9

    .line 1967
    iget-object v9, v8, LX2/c;->m:La3/b;

    .line 1968
    .line 1969
    move-object v11, v10

    .line 1970
    iget-object v10, v8, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 1971
    .line 1972
    iget-object v8, v8, LX2/c;->t:Lio/flutter/plugin/platform/r;

    .line 1973
    .line 1974
    move-object/from16 v17, v11

    .line 1975
    .line 1976
    move-object v11, v8

    .line 1977
    move-object/from16 v8, v17

    .line 1978
    .line 1979
    invoke-direct/range {v6 .. v11}, Lio/flutter/plugin/editing/k;-><init>(Landroid/view/View;Ld2/j;La3/b;Lio/flutter/plugin/platform/s;Lio/flutter/plugin/platform/r;)V

    .line 1980
    .line 1981
    .line 1982
    iput-object v6, v7, LW2/n;->t:Lio/flutter/plugin/editing/k;

    .line 1983
    .line 1984
    :try_start_7
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1985
    .line 1986
    .line 1987
    move-result-object v6

    .line 1988
    const-string v8, "textservices"

    .line 1989
    .line 1990
    invoke-virtual {v6, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1991
    .line 1992
    .line 1993
    move-result-object v6

    .line 1994
    check-cast v6, Landroid/view/textservice/TextServicesManager;

    .line 1995
    .line 1996
    iput-object v6, v7, LW2/n;->z:Landroid/view/textservice/TextServicesManager;

    .line 1997
    .line 1998
    new-instance v8, Lio/flutter/plugin/editing/g;

    .line 1999
    .line 2000
    iget-object v9, v7, LW2/n;->q:LX2/c;

    .line 2001
    .line 2002
    iget-object v9, v9, LX2/c;->p:La3/b;

    .line 2003
    .line 2004
    invoke-direct {v8, v6, v9}, Lio/flutter/plugin/editing/g;-><init>(Landroid/view/textservice/TextServicesManager;La3/b;)V

    .line 2005
    .line 2006
    .line 2007
    iput-object v8, v7, LW2/n;->u:Lio/flutter/plugin/editing/g;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 2008
    .line 2009
    goto :goto_14

    .line 2010
    :catch_1
    const-string v6, "FlutterView"

    .line 2011
    .line 2012
    const-string v8, "TextServicesManager not supported by device, spell check disabled."

    .line 2013
    .line 2014
    invoke-static {v6, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 2015
    .line 2016
    .line 2017
    :goto_14
    new-instance v6, Ld2/j;

    .line 2018
    .line 2019
    iget-object v8, v7, LW2/n;->t:Lio/flutter/plugin/editing/k;

    .line 2020
    .line 2021
    iget-object v8, v8, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 2022
    .line 2023
    iget-object v9, v7, LW2/n;->q:LX2/c;

    .line 2024
    .line 2025
    iget-object v9, v9, LX2/c;->m:La3/b;

    .line 2026
    .line 2027
    invoke-direct {v6, v7, v8, v9}, Ld2/j;-><init>(Landroid/view/View;Landroid/view/inputmethod/InputMethodManager;La3/b;)V

    .line 2028
    .line 2029
    .line 2030
    iget-object v6, v7, LW2/n;->q:LX2/c;

    .line 2031
    .line 2032
    iget-object v6, v6, LX2/c;->e:Li3/a;

    .line 2033
    .line 2034
    iput-object v6, v7, LW2/n;->v:Li3/a;

    .line 2035
    .line 2036
    new-instance v6, LC1/i;

    .line 2037
    .line 2038
    invoke-direct {v6, v7}, LC1/i;-><init>(LW2/v;)V

    .line 2039
    .line 2040
    .line 2041
    iput-object v6, v7, LW2/n;->w:LC1/i;

    .line 2042
    .line 2043
    new-instance v6, LW2/a;

    .line 2044
    .line 2045
    iget-object v8, v7, LW2/n;->q:LX2/c;

    .line 2046
    .line 2047
    iget-object v8, v8, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 2048
    .line 2049
    invoke-direct {v6, v8, v5}, LW2/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 2050
    .line 2051
    .line 2052
    iput-object v6, v7, LW2/n;->x:LW2/a;

    .line 2053
    .line 2054
    new-instance v6, Lio/flutter/view/o;

    .line 2055
    .line 2056
    iget-object v8, v3, LX2/c;->f:LC1/i;

    .line 2057
    .line 2058
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2059
    .line 2060
    .line 2061
    move-result-object v9

    .line 2062
    const-string v10, "accessibility"

    .line 2063
    .line 2064
    invoke-virtual {v9, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 2065
    .line 2066
    .line 2067
    move-result-object v9

    .line 2068
    check-cast v9, Landroid/view/accessibility/AccessibilityManager;

    .line 2069
    .line 2070
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2071
    .line 2072
    .line 2073
    move-result-object v10

    .line 2074
    invoke-virtual {v10}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2075
    .line 2076
    .line 2077
    move-result-object v10

    .line 2078
    iget-object v11, v3, LX2/c;->u:Ld2/j;

    .line 2079
    .line 2080
    invoke-direct/range {v6 .. v11}, Lio/flutter/view/o;-><init>(Landroid/view/View;LC1/i;Landroid/view/accessibility/AccessibilityManager;Landroid/content/ContentResolver;Lio/flutter/plugin/platform/k;)V

    .line 2081
    .line 2082
    .line 2083
    iput-object v6, v7, LW2/n;->y:Lio/flutter/view/o;

    .line 2084
    .line 2085
    iget-object v8, v7, LW2/n;->C:LC1/l;

    .line 2086
    .line 2087
    iput-object v8, v6, Lio/flutter/view/o;->s:LC1/l;

    .line 2088
    .line 2089
    iget-object v6, v6, Lio/flutter/view/o;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 2090
    .line 2091
    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 2092
    .line 2093
    .line 2094
    move-result v6

    .line 2095
    iget-object v8, v7, LW2/n;->y:Lio/flutter/view/o;

    .line 2096
    .line 2097
    iget-object v8, v8, Lio/flutter/view/o;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 2098
    .line 2099
    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 2100
    .line 2101
    .line 2102
    move-result v8

    .line 2103
    iget-object v9, v7, LW2/n;->q:LX2/c;

    .line 2104
    .line 2105
    iget-object v9, v9, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 2106
    .line 2107
    iget-object v9, v9, Lio/flutter/embedding/engine/renderer/j;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 2108
    .line 2109
    invoke-virtual {v9}, Lio/flutter/embedding/engine/FlutterJNI;->getIsSoftwareRenderingEnabled()Z

    .line 2110
    .line 2111
    .line 2112
    move-result v9

    .line 2113
    if-nez v9, :cond_41

    .line 2114
    .line 2115
    if-nez v6, :cond_40

    .line 2116
    .line 2117
    if-nez v8, :cond_40

    .line 2118
    .line 2119
    move v6, v4

    .line 2120
    goto :goto_15

    .line 2121
    :cond_40
    move v6, v5

    .line 2122
    :goto_15
    invoke-virtual {v7, v6}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 2123
    .line 2124
    .line 2125
    goto :goto_16

    .line 2126
    :cond_41
    invoke-virtual {v7, v5}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 2127
    .line 2128
    .line 2129
    :goto_16
    iget-object v6, v7, LW2/n;->q:LX2/c;

    .line 2130
    .line 2131
    iget-object v8, v6, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 2132
    .line 2133
    iget-object v9, v7, LW2/n;->y:Lio/flutter/view/o;

    .line 2134
    .line 2135
    iget-object v10, v8, Lio/flutter/plugin/platform/s;->s:Lio/flutter/plugin/platform/a;

    .line 2136
    .line 2137
    iput-object v9, v10, Lio/flutter/plugin/platform/a;->a:Lio/flutter/view/o;

    .line 2138
    .line 2139
    iget-object v6, v6, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 2140
    .line 2141
    new-instance v9, LW2/a;

    .line 2142
    .line 2143
    invoke-direct {v9, v6, v4}, LW2/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 2144
    .line 2145
    .line 2146
    iput-object v9, v8, Lio/flutter/plugin/platform/s;->l:LW2/a;

    .line 2147
    .line 2148
    iget-object v6, v7, LW2/n;->q:LX2/c;

    .line 2149
    .line 2150
    iget-object v8, v6, LX2/c;->t:Lio/flutter/plugin/platform/r;

    .line 2151
    .line 2152
    iget-object v9, v7, LW2/n;->y:Lio/flutter/view/o;

    .line 2153
    .line 2154
    iget-object v10, v8, Lio/flutter/plugin/platform/r;->r:Lio/flutter/plugin/platform/a;

    .line 2155
    .line 2156
    iput-object v9, v10, Lio/flutter/plugin/platform/a;->a:Lio/flutter/view/o;

    .line 2157
    .line 2158
    iget-object v6, v6, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 2159
    .line 2160
    new-instance v9, LW2/a;

    .line 2161
    .line 2162
    invoke-direct {v9, v6, v4}, LW2/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 2163
    .line 2164
    .line 2165
    iput-object v9, v8, Lio/flutter/plugin/platform/r;->l:LW2/a;

    .line 2166
    .line 2167
    iget-object v4, v7, LW2/n;->t:Lio/flutter/plugin/editing/k;

    .line 2168
    .line 2169
    iget-object v4, v4, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 2170
    .line 2171
    invoke-virtual {v4, v7}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 2172
    .line 2173
    .line 2174
    invoke-virtual {v7}, LW2/n;->c()V

    .line 2175
    .line 2176
    .line 2177
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2178
    .line 2179
    .line 2180
    move-result-object v4

    .line 2181
    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2182
    .line 2183
    .line 2184
    move-result-object v4

    .line 2185
    const-string v6, "show_password"

    .line 2186
    .line 2187
    invoke-static {v6}, Landroid/provider/Settings$System;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 2188
    .line 2189
    .line 2190
    move-result-object v6

    .line 2191
    iget-object v8, v7, LW2/n;->D:LI/a;

    .line 2192
    .line 2193
    invoke-virtual {v4, v6, v5, v8}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 2194
    .line 2195
    .line 2196
    invoke-virtual {v7}, LW2/n;->d()V

    .line 2197
    .line 2198
    .line 2199
    iget-object v4, v3, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 2200
    .line 2201
    iget-object v6, v4, Lio/flutter/plugin/platform/s;->v:Landroid/util/SparseArray;

    .line 2202
    .line 2203
    iget-object v8, v4, Lio/flutter/plugin/platform/s;->w:Landroid/util/SparseArray;

    .line 2204
    .line 2205
    iget-object v9, v4, Lio/flutter/plugin/platform/s;->y:Landroid/util/SparseArray;

    .line 2206
    .line 2207
    iput-object v7, v4, Lio/flutter/plugin/platform/s;->n:LW2/n;

    .line 2208
    .line 2209
    move v10, v5

    .line 2210
    :goto_17
    invoke-virtual {v9}, Landroid/util/SparseArray;->size()I

    .line 2211
    .line 2212
    .line 2213
    move-result v11

    .line 2214
    if-ge v10, v11, :cond_42

    .line 2215
    .line 2216
    invoke-virtual {v9, v10}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 2217
    .line 2218
    .line 2219
    move-result-object v11

    .line 2220
    check-cast v11, Lio/flutter/plugin/platform/j;

    .line 2221
    .line 2222
    iget-object v13, v4, Lio/flutter/plugin/platform/s;->n:LW2/n;

    .line 2223
    .line 2224
    invoke-virtual {v13, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 2225
    .line 2226
    .line 2227
    add-int/lit8 v10, v10, 0x1

    .line 2228
    .line 2229
    goto :goto_17

    .line 2230
    :cond_42
    move v9, v5

    .line 2231
    :goto_18
    invoke-virtual {v8}, Landroid/util/SparseArray;->size()I

    .line 2232
    .line 2233
    .line 2234
    move-result v10

    .line 2235
    if-ge v9, v10, :cond_43

    .line 2236
    .line 2237
    invoke-virtual {v8, v9}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 2238
    .line 2239
    .line 2240
    move-result-object v10

    .line 2241
    check-cast v10, Lc3/b;

    .line 2242
    .line 2243
    iget-object v11, v4, Lio/flutter/plugin/platform/s;->n:LW2/n;

    .line 2244
    .line 2245
    invoke-virtual {v11, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 2246
    .line 2247
    .line 2248
    add-int/lit8 v9, v9, 0x1

    .line 2249
    .line 2250
    goto :goto_18

    .line 2251
    :cond_43
    move v4, v5

    .line 2252
    :goto_19
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 2253
    .line 2254
    .line 2255
    move-result v8

    .line 2256
    if-ge v4, v8, :cond_44

    .line 2257
    .line 2258
    invoke-virtual {v6, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 2259
    .line 2260
    .line 2261
    move-result-object v8

    .line 2262
    check-cast v8, Lio/flutter/plugin/platform/g;

    .line 2263
    .line 2264
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2265
    .line 2266
    .line 2267
    add-int/lit8 v4, v4, 0x1

    .line 2268
    .line 2269
    goto :goto_19

    .line 2270
    :cond_44
    iget-object v3, v3, LX2/c;->t:Lio/flutter/plugin/platform/r;

    .line 2271
    .line 2272
    iget-object v4, v3, Lio/flutter/plugin/platform/r;->s:Landroid/util/SparseArray;

    .line 2273
    .line 2274
    iget-object v6, v3, Lio/flutter/plugin/platform/r;->t:Landroid/util/SparseArray;

    .line 2275
    .line 2276
    iput-object v7, v3, Lio/flutter/plugin/platform/r;->n:LW2/n;

    .line 2277
    .line 2278
    move v8, v5

    .line 2279
    :goto_1a
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 2280
    .line 2281
    .line 2282
    move-result v9

    .line 2283
    if-ge v8, v9, :cond_45

    .line 2284
    .line 2285
    invoke-virtual {v6, v8}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 2286
    .line 2287
    .line 2288
    move-result-object v9

    .line 2289
    check-cast v9, Lc3/b;

    .line 2290
    .line 2291
    iget-object v10, v3, Lio/flutter/plugin/platform/r;->n:LW2/n;

    .line 2292
    .line 2293
    invoke-virtual {v10, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 2294
    .line 2295
    .line 2296
    add-int/lit8 v8, v8, 0x1

    .line 2297
    .line 2298
    goto :goto_1a

    .line 2299
    :cond_45
    :goto_1b
    invoke-virtual {v4}, Landroid/util/SparseArray;->size()I

    .line 2300
    .line 2301
    .line 2302
    move-result v3

    .line 2303
    if-ge v5, v3, :cond_46

    .line 2304
    .line 2305
    invoke-virtual {v4, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 2306
    .line 2307
    .line 2308
    move-result-object v3

    .line 2309
    check-cast v3, Lio/flutter/plugin/platform/g;

    .line 2310
    .line 2311
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2312
    .line 2313
    .line 2314
    add-int/lit8 v5, v5, 0x1

    .line 2315
    .line 2316
    goto :goto_1b

    .line 2317
    :cond_46
    iget-object v3, v7, LW2/n;->r:Ljava/util/HashSet;

    .line 2318
    .line 2319
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 2320
    .line 2321
    .line 2322
    move-result-object v3

    .line 2323
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 2324
    .line 2325
    .line 2326
    move-result v4

    .line 2327
    if-nez v4, :cond_49

    .line 2328
    .line 2329
    iget-boolean v3, v7, LW2/n;->p:Z

    .line 2330
    .line 2331
    if-eqz v3, :cond_47

    .line 2332
    .line 2333
    invoke-virtual {v12}, LW2/e;->b()V

    .line 2334
    .line 2335
    .line 2336
    :cond_47
    :goto_1c
    iget-object v3, v0, LW2/g;->c:LW2/n;

    .line 2337
    .line 2338
    invoke-virtual {v3, v2}, Landroid/view/View;->setId(I)V

    .line 2339
    .line 2340
    .line 2341
    iget-object v0, v0, LW2/g;->c:LW2/n;

    .line 2342
    .line 2343
    invoke-virtual {v1, v0}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    .line 2344
    .line 2345
    .line 2346
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2347
    .line 2348
    .line 2349
    move-result-object v0

    .line 2350
    const/high16 v2, -0x80000000

    .line 2351
    .line 2352
    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 2353
    .line 2354
    .line 2355
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2356
    .line 2357
    const/16 v3, 0x23

    .line 2358
    .line 2359
    if-ge v2, v3, :cond_48

    .line 2360
    .line 2361
    const/high16 v2, 0x40000000    # 2.0f

    .line 2362
    .line 2363
    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 2364
    .line 2365
    .line 2366
    :cond_48
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 2367
    .line 2368
    .line 2369
    move-result-object v0

    .line 2370
    const/16 v2, 0x500

    .line 2371
    .line 2372
    invoke-virtual {v0, v2}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 2373
    .line 2374
    .line 2375
    return-void

    .line 2376
    :cond_49
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2377
    .line 2378
    .line 2379
    move-result-object v0

    .line 2380
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2381
    .line 2382
    .line 2383
    new-instance v0, Ljava/lang/ClassCastException;

    .line 2384
    .line 2385
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 2386
    .line 2387
    .line 2388
    throw v0

    .line 2389
    :goto_1d
    if-ge v5, v10, :cond_4a

    .line 2390
    .line 2391
    invoke-virtual {v9}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 2392
    .line 2393
    .line 2394
    add-int/lit8 v5, v5, 0x1

    .line 2395
    .line 2396
    goto :goto_1d

    .line 2397
    :cond_4a
    invoke-virtual {v8}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 2398
    .line 2399
    .line 2400
    throw v0

    .line 2401
    :goto_1e
    :try_start_8
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 2402
    .line 2403
    .line 2404
    goto :goto_1f

    .line 2405
    :catchall_5
    move-exception v0

    .line 2406
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 2407
    .line 2408
    .line 2409
    :goto_1f
    throw v2
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onDestroy"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LW2/g;->e()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 18
    .line 19
    invoke-virtual {v0}, LW2/g;->f()V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v1, 0x21

    .line 25
    .line 26
    if-lt v0, v1, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, LA2/b;->l(LW2/d;)Landroid/window/OnBackInvokedDispatcher;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, LW2/d;->n:Landroid/window/OnBackInvokedCallback;

    .line 33
    .line 34
    invoke-static {v0, v1}, LA2/b;->C(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, LW2/d;->k:Z

    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    iput-object v1, v0, LW2/g;->a:LW2/d;

    .line 46
    .line 47
    iput-object v1, v0, LW2/g;->b:LX2/c;

    .line 48
    .line 49
    iput-object v1, v0, LW2/g;->c:LW2/n;

    .line 50
    .line 51
    iput-object v1, v0, LW2/g;->d:Lio/flutter/plugin/platform/f;

    .line 52
    .line 53
    iput-object v1, v0, LW2/g;->e:Lc0/k;

    .line 54
    .line 55
    iput-object v1, p0, LW2/d;->l:LW2/g;

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, LW2/d;->m:Landroidx/lifecycle/s;

    .line 58
    .line 59
    sget-object v1, Landroidx/lifecycle/j;->ON_DESTROY:Landroidx/lifecycle/j;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroidx/lifecycle/s;->e(Landroidx/lifecycle/j;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onNewIntent"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LW2/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-object v1, v1, LX2/c;->d:LX2/d;

    .line 22
    .line 23
    invoke-virtual {v1}, LX2/d;->f()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    const-string v2, "FlutterEngineConnectionRegistry#onNewIntent"

    .line 31
    .line 32
    invoke-static {v2}, Lv3/a;->b(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :try_start_0
    iget-object v1, v1, LX2/d;->h:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Lk/W0;

    .line 38
    .line 39
    iget-object v1, v1, Lk/W0;->o:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, Ljava/util/HashSet;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    :try_start_1
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    throw v3

    .line 64
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 65
    .line 66
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 67
    .line 68
    .line 69
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catchall_1
    move-exception v0

    .line 76
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    :goto_0
    throw p1

    .line 80
    :cond_2
    const-string v1, "FlutterEngineCxnRegstry"

    .line 81
    .line 82
    const-string v2, "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached."

    .line 83
    .line 84
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    :goto_1
    invoke-virtual {v0, p1}, LW2/g;->d(Landroid/content/Intent;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_4

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_4

    .line 98
    .line 99
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 100
    .line 101
    iget-object v0, v0, LX2/c;->i:Lg3/a;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    new-instance v1, Ljava/util/HashMap;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v2, "location"

    .line 112
    .line 113
    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    iget-object p1, v0, Lg3/a;->a:Lh3/p;

    .line 117
    .line 118
    const-string v0, "pushRouteInformation"

    .line 119
    .line 120
    invoke-virtual {p1, v0, v1, v3}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :cond_3
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 125
    .line 126
    const-string v0, "onNewIntent() invoked before FlutterFragment was attached to an Activity."

    .line 127
    .line 128
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    :cond_4
    return-void
.end method

.method public onPause()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onPause"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LW2/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, v0, LX2/c;->g:Lg3/c;

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    iget-boolean v2, v0, Lg3/c;->c:Z

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Lg3/c;->e(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, LW2/d;->m:Landroidx/lifecycle/s;

    .line 35
    .line 36
    sget-object v1, Landroidx/lifecycle/j;->ON_PAUSE:Landroidx/lifecycle/j;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroidx/lifecycle/s;->e(Landroidx/lifecycle/j;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final onPostResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onPostResume"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LW2/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, v0, LW2/g;->d:Lio/flutter/plugin/platform/f;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Lio/flutter/plugin/platform/f;->h()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 29
    .line 30
    iget-object v0, v0, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 31
    .line 32
    invoke-virtual {v0}, Lio/flutter/plugin/platform/s;->h()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 37
    .line 38
    const-string v1, "onPostResume() invoked before FlutterFragment was attached to an Activity."

    .line 39
    .line 40
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 4

    .line 1
    const-string v0, "onRequestPermissionsResult"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 10
    .line 11
    invoke-virtual {v0}, LW2/g;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 15
    .line 16
    if-eqz v1, :cond_4

    .line 17
    .line 18
    invoke-static {p2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-static {p3}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 25
    .line 26
    iget-object v0, v0, LX2/c;->d:LX2/d;

    .line 27
    .line 28
    invoke-virtual {v0}, LX2/d;->f()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    const-string v1, "FlutterEngineConnectionRegistry#onRequestPermissionsResult"

    .line 35
    .line 36
    invoke-static {v1}, Lv3/a;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :try_start_0
    iget-object v0, v0, LX2/d;->h:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Lk/W0;

    .line 42
    .line 43
    iget-object v0, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Ljava/util/HashSet;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x0

    .line 52
    :cond_0
    move v2, v1

    .line 53
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Lh3/s;

    .line 64
    .line 65
    invoke-interface {v3, p1, p2, p3}, Lh3/s;->b(I[Ljava/lang/String;[I)Z

    .line 66
    .line 67
    .line 68
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    if-nez v3, :cond_1

    .line 70
    .line 71
    if-eqz v2, :cond_0

    .line 72
    .line 73
    :cond_1
    const/4 v2, 0x1

    .line 74
    goto :goto_0

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :goto_1
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :catchall_1
    move-exception p2

    .line 86
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_2
    throw p1

    .line 90
    :cond_3
    const-string p1, "FlutterEngineCxnRegstry"

    .line 91
    .line 92
    const-string p2, "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached."

    .line 93
    .line 94
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 99
    .line 100
    const-string p2, "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity."

    .line 101
    .line 102
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    :cond_5
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LW2/d;->m:Landroidx/lifecycle/s;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/j;->ON_RESUME:Landroidx/lifecycle/j;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/s;->e(Landroidx/lifecycle/j;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onResume"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 20
    .line 21
    invoke-virtual {v0}, LW2/g;->c()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 25
    .line 26
    iget-object v1, v1, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 27
    .line 28
    invoke-virtual {v1}, Lio/flutter/embedding/engine/renderer/j;->i()V

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object v0, v0, LX2/c;->g:Lg3/c;

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    iget-boolean v2, v0, Lg3/c;->c:Z

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Lg3/c;->e(IZ)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onSaveInstanceState"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LW2/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 18
    .line 19
    invoke-virtual {v1}, LW2/d;->j()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 26
    .line 27
    iget-object v1, v1, LX2/c;->k:Lg3/k;

    .line 28
    .line 29
    iget-object v1, v1, Lg3/k;->b:[B

    .line 30
    .line 31
    const-string v2, "framework"

    .line 32
    .line 33
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance v1, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v2, v0, LW2/g;->b:LX2/c;

    .line 47
    .line 48
    iget-object v2, v2, LX2/c;->d:LX2/d;

    .line 49
    .line 50
    invoke-virtual {v2}, LX2/d;->f()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    const-string v3, "FlutterEngineConnectionRegistry#onSaveInstanceState"

    .line 57
    .line 58
    invoke-static {v3}, Lv3/a;->b(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :try_start_0
    iget-object v2, v2, LX2/d;->h:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, Lk/W0;

    .line 64
    .line 65
    iget-object v2, v2, Lk/W0;->q:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, Ljava/util/HashSet;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    if-nez v3, :cond_1

    .line 78
    .line 79
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    :try_start_1
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-nez p1, :cond_2

    .line 88
    .line 89
    const/4 p1, 0x0

    .line 90
    throw p1

    .line 91
    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    .line 92
    .line 93
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 94
    .line 95
    .line 96
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :catchall_1
    move-exception v0

    .line 103
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    :goto_0
    throw p1

    .line 107
    :cond_3
    const-string v2, "FlutterEngineCxnRegstry"

    .line 108
    .line 109
    const-string v3, "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached."

    .line 110
    .line 111
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    :goto_1
    const-string v2, "plugins"

    .line 115
    .line 116
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 117
    .line 118
    .line 119
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 120
    .line 121
    invoke-virtual {v1}, LW2/d;->d()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-eqz v1, :cond_4

    .line 126
    .line 127
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 128
    .line 129
    invoke-virtual {v1}, LW2/d;->i()Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-nez v1, :cond_4

    .line 134
    .line 135
    iget-object v0, v0, LW2/g;->a:LW2/d;

    .line 136
    .line 137
    iget-boolean v0, v0, LW2/d;->k:Z

    .line 138
    .line 139
    const-string v1, "enableOnBackInvokedCallbackState"

    .line 140
    .line 141
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 142
    .line 143
    .line 144
    :cond_4
    return-void
.end method

.method public final onStart()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LW2/d;->m:Landroidx/lifecycle/s;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/j;->ON_START:Landroidx/lifecycle/j;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/s;->e(Landroidx/lifecycle/j;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onStart"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_7

    .line 18
    .line 19
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 20
    .line 21
    invoke-virtual {v0}, LW2/g;->c()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 25
    .line 26
    invoke-virtual {v1}, LW2/d;->d()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto/16 :goto_2

    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 35
    .line 36
    iget-object v1, v1, LX2/c;->c:LY2/b;

    .line 37
    .line 38
    iget-boolean v1, v1, LY2/b;->p:Z

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_1
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 45
    .line 46
    invoke-virtual {v1}, LW2/d;->f()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, LW2/g;->d(Landroid/content/Intent;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    const-string v1, "/"

    .line 68
    .line 69
    :cond_2
    iget-object v2, v0, LW2/g;->a:LW2/d;

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    :try_start_0
    invoke-virtual {v2}, LW2/d;->g()Landroid/os/Bundle;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    const-string v4, "io.flutter.EntrypointUri"

    .line 82
    .line 83
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    goto :goto_0

    .line 88
    :catch_0
    :cond_3
    move-object v2, v3

    .line 89
    :goto_0
    iget-object v4, v0, LW2/g;->a:LW2/d;

    .line 90
    .line 91
    invoke-virtual {v4}, LW2/d;->e()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    iget-object v4, v0, LW2/g;->b:LX2/c;

    .line 95
    .line 96
    iget-object v4, v4, LX2/c;->i:Lg3/a;

    .line 97
    .line 98
    iget-object v4, v4, Lg3/a;->a:Lh3/p;

    .line 99
    .line 100
    const-string v5, "setInitialRoute"

    .line 101
    .line 102
    invoke-virtual {v4, v5, v1, v3}, Lh3/p;->a(Ljava/lang/String;Ljava/lang/Object;LM2/f;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 106
    .line 107
    invoke-virtual {v1}, LW2/d;->c()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    if-eqz v1, :cond_4

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-eqz v3, :cond_5

    .line 118
    .line 119
    :cond_4
    invoke-static {}, LC1/i;->O()LC1/i;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    iget-object v1, v1, LC1/i;->l:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v1, Lb3/c;

    .line 126
    .line 127
    iget-object v1, v1, Lb3/c;->e:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v1, LC1/i;

    .line 130
    .line 131
    iget-object v1, v1, LC1/i;->m:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v1, Ljava/lang/String;

    .line 134
    .line 135
    :cond_5
    if-nez v2, :cond_6

    .line 136
    .line 137
    new-instance v2, LY2/a;

    .line 138
    .line 139
    iget-object v3, v0, LW2/g;->a:LW2/d;

    .line 140
    .line 141
    invoke-virtual {v3}, LW2/d;->e()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-direct {v2, v1, v3}, LY2/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_6
    new-instance v3, LY2/a;

    .line 150
    .line 151
    iget-object v4, v0, LW2/g;->a:LW2/d;

    .line 152
    .line 153
    invoke-virtual {v4}, LW2/d;->e()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-direct {v3, v1, v2, v4}, LY2/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    move-object v2, v3

    .line 161
    :goto_1
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 162
    .line 163
    iget-object v1, v1, LX2/c;->c:LY2/b;

    .line 164
    .line 165
    iget-object v3, v0, LW2/g;->a:LW2/d;

    .line 166
    .line 167
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    const-string v4, "dart_entrypoint_args"

    .line 172
    .line 173
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    check-cast v3, Ljava/util/List;

    .line 178
    .line 179
    invoke-virtual {v1, v2, v3}, LY2/b;->a(LY2/a;Ljava/util/List;)V

    .line 180
    .line 181
    .line 182
    :goto_2
    iget-object v1, v0, LW2/g;->i:Ljava/lang/Integer;

    .line 183
    .line 184
    if-eqz v1, :cond_7

    .line 185
    .line 186
    iget-object v0, v0, LW2/g;->c:LW2/n;

    .line 187
    .line 188
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    invoke-virtual {v0, v1}, LW2/n;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    :cond_7
    return-void
.end method

.method public final onStop()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onStop"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LW2/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, v1, LX2/c;->g:Lg3/c;

    .line 27
    .line 28
    const/4 v2, 0x5

    .line 29
    iget-boolean v3, v1, Lg3/c;->c:Z

    .line 30
    .line 31
    invoke-virtual {v1, v2, v3}, Lg3/c;->e(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, LW2/g;->c:LW2/n;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, v0, LW2/g;->i:Ljava/lang/Integer;

    .line 45
    .line 46
    iget-object v1, v0, LW2/g;->c:LW2/n;

    .line 47
    .line 48
    const/16 v2, 0x8

    .line 49
    .line 50
    invoke-virtual {v1, v2}, LW2/n;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    iget-object v0, v0, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 58
    .line 59
    const/16 v1, 0x28

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lio/flutter/embedding/engine/renderer/j;->f(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v0, p0, LW2/d;->m:Landroidx/lifecycle/s;

    .line 65
    .line 66
    sget-object v1, Landroidx/lifecycle/j;->ON_STOP:Landroidx/lifecycle/j;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroidx/lifecycle/s;->e(Landroidx/lifecycle/j;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onTrimMemory"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LW2/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-boolean v2, v0, LW2/g;->g:Z

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    const/16 v2, 0xa

    .line 27
    .line 28
    if-lt p1, v2, :cond_1

    .line 29
    .line 30
    iget-object v1, v1, LX2/c;->c:LY2/b;

    .line 31
    .line 32
    iget-object v1, v1, LY2/b;->k:Lio/flutter/embedding/engine/FlutterJNI;

    .line 33
    .line 34
    invoke-virtual {v1}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    invoke-virtual {v1}, Lio/flutter/embedding/engine/FlutterJNI;->notifyLowMemoryWarning()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 44
    .line 45
    iget-object v1, v1, LX2/c;->q:Lg3/b;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    new-instance v2, Ljava/util/HashMap;

    .line 51
    .line 52
    const/4 v4, 0x1

    .line 53
    invoke-direct {v2, v4}, Ljava/util/HashMap;-><init>(I)V

    .line 54
    .line 55
    .line 56
    const-string v4, "type"

    .line 57
    .line 58
    const-string v5, "memoryPressure"

    .line 59
    .line 60
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    iget-object v1, v1, Lg3/b;->a:LB2/b;

    .line 64
    .line 65
    invoke-virtual {v1, v2, v3}, LB2/b;->n(Ljava/lang/Object;Lh3/c;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object v1, v0, LW2/g;->b:LX2/c;

    .line 69
    .line 70
    iget-object v1, v1, LX2/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 71
    .line 72
    invoke-virtual {v1, p1}, Lio/flutter/embedding/engine/renderer/j;->f(I)V

    .line 73
    .line 74
    .line 75
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 76
    .line 77
    iget-object v0, v0, LX2/c;->s:Lio/flutter/plugin/platform/s;

    .line 78
    .line 79
    const/16 v1, 0x28

    .line 80
    .line 81
    if-ge p1, v1, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_2
    iget-object p1, v0, Lio/flutter/plugin/platform/s;->t:Ljava/util/HashMap;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Lio/flutter/plugin/platform/D;

    .line 108
    .line 109
    iget-object v0, v0, Lio/flutter/plugin/platform/D;->h:Landroid/hardware/display/VirtualDisplay;

    .line 110
    .line 111
    invoke-virtual {v0, v3}, Landroid/hardware/display/VirtualDisplay;->setSurface(Landroid/view/Surface;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    return-void
.end method

.method public final onUserLeaveHint()V
    .locals 2

    .line 1
    const-string v0, "onUserLeaveHint"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 10
    .line 11
    invoke-virtual {v0}, LW2/g;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, v0, LX2/c;->d:LX2/d;

    .line 19
    .line 20
    invoke-virtual {v0}, LX2/d;->f()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    const-string v1, "FlutterEngineConnectionRegistry#onUserLeaveHint"

    .line 27
    .line 28
    invoke-static {v1}, Lv3/a;->b(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object v0, v0, LX2/d;->h:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lk/W0;

    .line 34
    .line 35
    iget-object v0, v0, Lk/W0;->p:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Ljava/util/HashSet;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    :try_start_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    const/4 v0, 0x0

    .line 60
    throw v0

    .line 61
    :cond_1
    new-instance v0, Ljava/lang/ClassCastException;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 64
    .line 65
    .line 66
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    :catchall_0
    move-exception v0

    .line 68
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_1
    move-exception v1

    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_0
    throw v0

    .line 77
    :cond_2
    const-string v0, "FlutterEngineCxnRegstry"

    .line 78
    .line 79
    const-string v1, "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached."

    .line 80
    .line 81
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_3
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 86
    .line 87
    const-string v1, "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity."

    .line 88
    .line 89
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    :cond_4
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onWindowFocusChanged"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LW2/d;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LW2/d;->l:LW2/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LW2/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LW2/g;->a:LW2/d;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, LW2/g;->b:LX2/c;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, LX2/c;->g:Lg3/c;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget p1, v0, Lg3/c;->a:I

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, p1, v1}, Lg3/c;->e(IZ)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget p1, v0, Lg3/c;->a:I

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, p1, v1}, Lg3/c;->e(IZ)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method
