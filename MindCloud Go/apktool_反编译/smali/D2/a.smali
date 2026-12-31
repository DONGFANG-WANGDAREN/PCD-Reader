.class public final LD2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public k:Landroid/media/audiofx/AutomaticGainControl;

.field public l:Landroid/media/audiofx/AcousticEchoCanceler;

.field public m:Landroid/media/audiofx/NoiseSuppressor;


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, LD2/a;->k:Landroid/media/audiofx/AutomaticGainControl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LD2/a;->l:Landroid/media/audiofx/AcousticEchoCanceler;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, LD2/a;->m:Landroid/media/audiofx/NoiseSuppressor;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 20
    .line 21
    .line 22
    :cond_2
    return-void
.end method
