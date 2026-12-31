.class public final synthetic LL2/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LL2/d0;


# direct methods
.method public synthetic constructor <init>(LL2/d0;I)V
    .locals 0

    .line 1
    iput p2, p0, LL2/a0;->k:I

    iput-object p1, p0, LL2/a0;->l:LL2/d0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LL2/a0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL2/a0;->l:LL2/d0;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, LL2/a0;->l:LL2/d0;

    .line 13
    .line 14
    iget-boolean v1, v0, LL2/d0;->p:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, v0, LL2/d0;->q:Z

    .line 20
    .line 21
    invoke-static {v1}, Lcom/mindcloudgo/go/McgNative;->nativeSetMagnifierMode(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v2, v0, LL2/d0;->D:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v2

    .line 27
    :try_start_0
    iput-boolean v1, v0, LL2/d0;->C:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit v2

    .line 30
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->requestRender()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    monitor-exit v2

    .line 39
    throw v0

    .line 40
    :cond_0
    :goto_0
    return-void

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
