.class public Lcom/github/dart_lang/jni/JniPlugin;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Le3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "dartjni"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setup(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/github/dart_lang/jni/JniPlugin;->initializeJni(Landroid/content/Context;Ljava/lang/ClassLoader;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public native initializeJni(Landroid/content/Context;Ljava/lang/ClassLoader;)V
.end method

.method public onAttachedToActivity(Le3/b;)V
    .locals 1

    .line 1
    check-cast p1, Lk/W0;

    .line 2
    .line 3
    iget-object p1, p1, Lk/W0;->k:Landroid/content/Context;

    .line 4
    .line 5
    check-cast p1, Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/github/dart_lang/jni/JniPlugin;->setJniActivity(Landroid/app/Activity;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onAttachedToEngine(Ld3/a;)V
    .locals 0

    .line 1
    iget-object p1, p1, Ld3/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/github/dart_lang/jni/JniPlugin;->setup(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onDetachedFromActivity()V
    .locals 0

    return-void
.end method

.method public onDetachedFromActivityForConfigChanges()V
    .locals 0

    return-void
.end method

.method public onDetachedFromEngine(Ld3/a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 1

    .line 1
    check-cast p1, Lk/W0;

    .line 2
    .line 3
    iget-object p1, p1, Lk/W0;->k:Landroid/content/Context;

    .line 4
    .line 5
    check-cast p1, Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/github/dart_lang/jni/JniPlugin;->setJniActivity(Landroid/app/Activity;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public native setJniActivity(Landroid/app/Activity;Landroid/content/Context;)V
.end method
