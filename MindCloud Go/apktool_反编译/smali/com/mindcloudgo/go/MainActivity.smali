.class public final Lcom/mindcloudgo/go/MainActivity;
.super LW2/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/mindcloudgo/go/MainActivity$Companion;
    }
.end annotation


# static fields
.field public static final n0:Lcom/mindcloudgo/go/MainActivity$Companion;


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;

.field public final E:Ljava/lang/String;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/String;

.field public final H:Ljava/lang/String;

.field public final I:Ljava/lang/String;

.field public final J:Ljava/lang/String;

.field public final K:Ljava/lang/String;

.field public final L:Ljava/lang/String;

.field public M:Lk/W0;

.field public N:LL2/Z;

.field public O:Landroid/net/Network;

.field public P:Ljava/lang/String;

.field public final Q:Landroid/os/Handler;

.field public R:LL2/X;

.field public S:I

.field public T:Lh3/g;

.field public U:Lh3/g;

.field public V:Lh3/g;

.field public W:Lh3/g;

.field public X:Lh3/g;

.field public Y:Lh3/g;

.field public Z:Lh3/g;

.field public a0:Lh3/g;

.field public b0:Lh3/g;

.field public c0:Lh3/g;

.field public d0:Lh3/g;

.field public e0:Lh3/g;

.field public f0:Lh3/g;

.field public g0:Lh3/g;

.field public h0:Lh3/g;

.field public i0:LL2/d0;

.field public j0:LL2/e0;

.field public k0:J

.field public l0:J

.field public m0:J

.field public volatile p:Z

.field public final q:Ljava/lang/String;

.field public final r:Ljava/lang/String;

.field public final s:Ljava/lang/String;

.field public final t:Ljava/lang/String;

.field public final u:Ljava/lang/String;

.field public final v:Ljava/lang/String;

.field public final w:Ljava/lang/String;

.field public final x:Ljava/lang/String;

.field public final y:Ljava/lang/String;

.field public final z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LW2/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "com.mindcloudgo.go/osg_engine"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->q:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "com.mindcloudgo.go/cellular_socket"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->r:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "com.mindcloudgo.go/cellular_socket_events"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->s:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "com.mindcloudgo.go/system"

    .line 17
    .line 18
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->t:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "com.mindcloudgo.go/connectState"

    .line 21
    .line 22
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->u:Ljava/lang/String;

    .line 23
    .line 24
    const-string v0, "com.mindcloudgo.go/error"

    .line 25
    .line 26
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->v:Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, "com.mindcloudgo.go/measure"

    .line 29
    .line 30
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->w:Ljava/lang/String;

    .line 31
    .line 32
    const-string v0, "com.mindcloudgo.go/controlPoint"

    .line 33
    .line 34
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->x:Ljava/lang/String;

    .line 35
    .line 36
    const-string v0, "com.mindcloudgo.go/projectProgress"

    .line 37
    .line 38
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->y:Ljava/lang/String;

    .line 39
    .line 40
    const-string v0, "com.mindcloudgo.go/cropProgress"

    .line 41
    .line 42
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->z:Ljava/lang/String;

    .line 43
    .line 44
    const-string v0, "com.mindcloudgo.go/cadProgress"

    .line 45
    .line 46
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->A:Ljava/lang/String;

    .line 47
    .line 48
    const-string v0, "com.mindcloudgo.go/videoMeasureMode"

    .line 49
    .line 50
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->B:Ljava/lang/String;

    .line 51
    .line 52
    const-string v0, "com.mindcloudgo.go/forestMarkPick"

    .line 53
    .line 54
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->C:Ljava/lang/String;

    .line 55
    .line 56
    const-string v0, "com.mindcloudgo.go/forestMarkEvent"

    .line 57
    .line 58
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->D:Ljava/lang/String;

    .line 59
    .line 60
    const-string v0, "com.mindcloudgo.go/panoMarkPick"

    .line 61
    .line 62
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->E:Ljava/lang/String;

    .line 63
    .line 64
    const-string v0, "com.mindcloudgo.go/panoMarkEvent"

    .line 65
    .line 66
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->F:Ljava/lang/String;

    .line 67
    .line 68
    const-string v0, "com.mindcloudgo.go/panoPickResult"

    .line 69
    .line 70
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->G:Ljava/lang/String;

    .line 71
    .line 72
    const-string v0, "com.mindcloudgo.go/panoSubMarkPick"

    .line 73
    .line 74
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->H:Ljava/lang/String;

    .line 75
    .line 76
    const-string v0, "com.mindcloudgo.go/panoPickState"

    .line 77
    .line 78
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->I:Ljava/lang/String;

    .line 79
    .line 80
    const-string v0, "com.mindcloudgo.go/projectExportProgress"

    .line 81
    .line 82
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->J:Ljava/lang/String;

    .line 83
    .line 84
    const-string v0, "com.mindcloudgo.go/archiveProgress"

    .line 85
    .line 86
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->K:Ljava/lang/String;

    .line 87
    .line 88
    const-string v0, "com.mindcloudgo.go/playback"

    .line 89
    .line 90
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->L:Ljava/lang/String;

    .line 91
    .line 92
    new-instance v0, Landroid/os/Handler;

    .line 93
    .line 94
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 99
    .line 100
    .line 101
    iput-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->Q:Landroid/os/Handler;

    .line 102
    .line 103
    const-wide/16 v0, -0x1

    .line 104
    .line 105
    iput-wide v0, p0, Lcom/mindcloudgo/go/MainActivity;->k0:J

    .line 106
    .line 107
    iput-wide v0, p0, Lcom/mindcloudgo/go/MainActivity;->l0:J

    .line 108
    .line 109
    return-void
.end method

.method public static final m(Lcom/mindcloudgo/go/MainActivity;Lh3/m;LM2/f;)V
    .locals 53

    move-object/from16 v6, p0

    move-object/from16 v0, p1

    move-object/from16 v7, p2

    const/4 v1, -0x1

    .line 1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-wide/16 v3, 0x0

    .line 2
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    const-wide/16 v4, 0x0

    .line 3
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v8

    const/4 v9, 0x0

    .line 4
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    .line 5
    const-string v11, "call"

    invoke-static {v0, v11}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v11, LL2/i0;->a:LL2/i0;

    invoke-static {}, LL2/i0;->c()Z

    move-result v11

    const/4 v12, 0x0

    if-eqz v11, :cond_0

    .line 7
    const-string v22, "loadOctree"

    const-string v23, "startLasSimulation"

    const-string v13, "connect"

    const-string v14, "disconnect"

    const-string v15, "createProject"

    const-string v16, "openProject"

    const-string v17, "closeProject"

    const-string v18, "deleteProject"

    const-string v19, "clearRendererScene"

    const-string v20, "exportProjectCloud"

    const-string v21, "loadLAS"

    filled-new-array/range {v13 .. v23}, [Ljava/lang/String;

    move-result-object v11

    .line 8
    invoke-static {v11}, Lw/k;->j([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v11

    iget-object v13, v0, Lh3/m;->a:Ljava/lang/String;

    invoke-interface {v11, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_0

    .line 9
    const-string v0, "ODIN_CAPTURE_ACTIVE"

    const-string v1, "\u8bf7\u5148\u7ed3\u675f Odin \u91c7\u96c6\u5e76\u7b49\u5f85\u4fdd\u5b58\u5b8c\u6210"

    invoke-virtual {v7, v0, v1, v12}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    .line 10
    :cond_0
    iget-object v11, v0, Lh3/m;->a:Ljava/lang/String;

    if-eqz v11, :cond_1ba

    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    move-result v13

    const-string v14, "getPhysicalRtkMarks"

    const-string v1, "panoId"

    const-string v4, "projectPath"

    const-string v5, "values"

    const-string v15, "projection"

    const-string v9, "octreePath"

    const-wide/high16 v22, 0x4059000000000000L    # 100.0

    const-string v12, "host"

    move/from16 v25, v13

    const-string v13, "removePhysicalRtkMark"

    const-wide/high16 v26, 0x4024000000000000L    # 10.0

    move-object/from16 v28, v14

    const-string v14, "lasPath"

    move-object/from16 v29, v8

    const-string v8, "v"

    move-object/from16 v30, v3

    const-string v3, "u"

    move-object/from16 v31, v1

    const-string v1, "type"

    move-object/from16 v32, v4

    const-string v4, "size"

    move-object/from16 v33, v4

    const-string v4, "enabled"

    move-object/from16 v34, v5

    const-string v5, "visible"

    move-object/from16 v35, v15

    const-string v15, "mode"

    move-object/from16 v36, v9

    const-string v9, "z"

    move-object/from16 v37, v9

    const-string v9, "frameName"

    move-object/from16 v38, v9

    const-string v9, "a"

    move-object/from16 v39, v12

    const-string v12, "b"

    move-object/from16 v40, v2

    const-string v2, "g"

    move-object/from16 v41, v4

    const-string v4, "r"

    const-wide/high16 v42, 0x7ff8000000000000L    # Double.NaN

    move-object/from16 v44, v13

    const-string v13, "y"

    move-object/from16 v45, v13

    const-string v13, "x"

    move-object/from16 v46, v13

    const-string v13, "name"

    move-object/from16 v47, v5

    const-string v5, "path"

    move-object/from16 v48, v13

    const-wide/high16 v49, 0x3ff0000000000000L    # 1.0

    const-string v13, "id"

    move-object/from16 v51, v5

    const-string v5, "value"

    move-object/from16 v52, v15

    const-string v15, ""

    sparse-switch v25, :sswitch_data_0

    goto/16 :goto_95

    :sswitch_0
    const-string v0, "getPanoMarkSize"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_95

    .line 11
    :cond_1
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPanoMarkSize()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 12
    :sswitch_1
    const-string v0, "getPanoMarkList"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_95

    .line 13
    :cond_2
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPanoMarkList()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 14
    :sswitch_2
    const-string v0, "isCadModeActive"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto/16 :goto_95

    .line 15
    :cond_3
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsCadModeActive()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 16
    :sswitch_3
    const-string v0, "getVideoMeshOverlayRange"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto/16 :goto_95

    .line 17
    :cond_4
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetVideoMeshOverlayRange()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 18
    :sswitch_4
    const-string v1, "setVideoMeshOverlayFillAlpha"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_95

    .line 19
    :cond_5
    const-string v1, "fillAlpha"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_0

    :cond_6
    const-wide/16 v4, 0x0

    :goto_0
    double-to-float v0, v4

    .line 20
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVideoMeshOverlayFillAlpha(F)V

    const/4 v1, 0x0

    .line 21
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 22
    :sswitch_5
    const-string v2, "enableMeasure"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    goto/16 :goto_95

    .line 23
    :cond_7
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_1

    :cond_8
    const/4 v9, 0x0

    .line 24
    :goto_1
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeEnableMeasure(I)I

    move-result v0

    .line 25
    sget-object v1, Lcom/mindcloudgo/go/McgNative;->o:LL2/d0;

    if-eqz v1, :cond_9

    const/4 v2, 0x1

    .line 26
    invoke-virtual {v1, v2}, LL2/d0;->setMagnifierEnabled(Z)V

    .line 27
    :cond_9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 28
    :sswitch_6
    const-string v0, "resetView"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    goto/16 :goto_95

    .line 29
    :cond_a
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeResetView()V

    .line 30
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 31
    :sswitch_7
    const-string v0, "startPlayback"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    goto/16 :goto_95

    .line 32
    :cond_b
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeStartPlayback()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 33
    :sswitch_8
    const-string v0, "enableClipBox"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    goto/16 :goto_95

    .line 34
    :cond_c
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeEnableClipBox()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 35
    :sswitch_9
    const-string v1, "videoMeasurePick"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_95

    .line 36
    :cond_d
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    if-eqz v1, :cond_e

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v1

    goto :goto_2

    :cond_e
    move-wide/from16 v1, v42

    .line 37
    :goto_2
    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    if-eqz v3, :cond_f

    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v42

    :cond_f
    move-wide/from16 v3, v42

    .line 38
    const-string v5, "searchRadius"

    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_3

    :cond_10
    const/16 v0, 0x14

    .line 39
    :goto_3
    invoke-static {v1, v2, v3, v4, v0}, Lcom/mindcloudgo/go/McgNative;->nativeVideoMeasurePick(DDI)[D

    move-result-object v0

    invoke-static {v0}, Lx3/f;->w([D)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 40
    :sswitch_a
    const-string v1, "removeVideoMeasurePoint"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_95

    .line 41
    :cond_11
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_4

    :cond_12
    const/4 v9, 0x0

    .line 42
    :goto_4
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeRemoveVideoMeasurePoint(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 43
    :sswitch_b
    const-string v1, "startLasSimulation"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_95

    .line 44
    :cond_13
    invoke-virtual {v0, v14}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_14

    goto :goto_5

    :cond_14
    move-object v15, v0

    .line 45
    :goto_5
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeStartLasSimulation(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 46
    :sswitch_c
    const-string v0, "getAlpha"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    goto/16 :goto_95

    .line 47
    :cond_15
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetAlpha()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 48
    :sswitch_d
    const-string v1, "createProject"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_95

    .line 49
    :cond_16
    const-string v1, "parentDir"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_17

    move-object v1, v15

    .line 50
    :cond_17
    const-string v2, "projectName"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_18

    goto :goto_6

    :cond_18
    move-object v15, v0

    .line 51
    :goto_6
    invoke-static {v1, v15}, Lcom/mindcloudgo/go/McgNative;->nativeCreateProject(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 52
    :sswitch_e
    const-string v0, "enterVideoMeasureMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    goto/16 :goto_95

    .line 53
    :cond_19
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeEnterVideoMeasureMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 54
    :sswitch_f
    const-string v1, "setMaxPreviewBuffer"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_95

    .line 55
    :cond_1a
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    if-nez v0, :cond_1b

    move-object v0, v10

    :cond_1b
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    .line 56
    invoke-static {v0, v1}, Lcom/mindcloudgo/go/McgNative;->nativeSetMaxPreviewBuffer(J)V

    .line 57
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 58
    :sswitch_10
    const-string v1, "setSseThreshold"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto/16 :goto_95

    .line 59
    :cond_1c
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_1d

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_7

    :cond_1d
    const-wide/16 v4, 0x0

    .line 60
    :goto_7
    invoke-static {v4, v5}, Lcom/mindcloudgo/go/McgNative;->nativeSetSseThreshold(D)V

    .line 61
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 62
    :sswitch_11
    const-string v0, "getMaxPointBudget"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1e

    goto/16 :goto_95

    .line 63
    :cond_1e
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetMaxPointBudget()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 64
    :sswitch_12
    const-string v2, "setPanoDeviceType"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1f

    goto/16 :goto_95

    .line 65
    :cond_1f
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_20

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_8

    :cond_20
    const/4 v9, 0x0

    .line 66
    :goto_8
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-eqz v0, :cond_21

    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetPanoDeviceType(I)V

    .line 67
    :cond_21
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 68
    :sswitch_13
    const-string v0, "getEngineVersion"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_22

    goto/16 :goto_95

    .line 69
    :cond_22
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetEngineVersion()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 70
    :sswitch_14
    const-string v1, "isHoleRendererReady"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto/16 :goto_95

    .line 71
    :cond_23
    invoke-virtual/range {p0 .. p1}, Lcom/mindcloudgo/go/MainActivity;->p(Lh3/m;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 72
    :sswitch_15
    const-string v0, "isPanoMarkAlwaysOnTop"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_24

    goto/16 :goto_95

    .line 73
    :cond_24
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsPanoMarkAlwaysOnTop()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 74
    :sswitch_16
    const-string v1, "setBackgroundColor"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    goto/16 :goto_95

    .line 75
    :cond_25
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_26

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_9

    :cond_26
    const-wide/16 v3, 0x0

    :goto_9
    double-to-float v1, v3

    .line 76
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_27

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_a

    :cond_27
    const-wide/16 v2, 0x0

    :goto_a
    double-to-float v2, v2

    .line 77
    invoke-virtual {v0, v12}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    if-eqz v3, :cond_28

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_b

    :cond_28
    const-wide/16 v4, 0x0

    :goto_b
    double-to-float v3, v4

    .line 78
    invoke-virtual {v0, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_29

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_29
    move-wide/from16 v4, v49

    double-to-float v0, v4

    .line 79
    invoke-static {v1, v2, v3, v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetBackgroundColor(FFFF)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 80
    :sswitch_17
    const-string v1, "setVideoMeshOverlayHalfFov"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2a

    goto/16 :goto_95

    .line 81
    :cond_2a
    const-string v1, "halfFovDeg"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_2b

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_c

    :cond_2b
    const-wide/high16 v0, 0x404e000000000000L    # 60.0

    :goto_c
    double-to-float v0, v0

    .line 82
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVideoMeshOverlayHalfFov(F)V

    const/4 v1, 0x0

    .line 83
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 84
    :sswitch_18
    const-string v1, "setBuildTakeRatio"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2c

    goto/16 :goto_95

    .line 85
    :cond_2c
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_2d

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_d

    :cond_2d
    const-wide/16 v4, 0x0

    .line 86
    :goto_d
    invoke-static {v4, v5}, Lcom/mindcloudgo/go/McgNative;->nativeSetBuildTakeRatio(D)V

    .line 87
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 88
    :sswitch_19
    const-string v1, "getVideoMeasureProjection"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2e

    goto/16 :goto_95

    .line 89
    :cond_2e
    const-string v1, "enableMask"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_2f

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_e

    :cond_2f
    const/4 v9, 0x0

    .line 90
    :goto_e
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeGetVideoMeasureProjection(I)[B

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 91
    :sswitch_1a
    const-string v1, "setRenderMode"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_30

    goto/16 :goto_95

    :cond_30
    move-object/from16 v1, v52

    .line 92
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_31

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_f

    :cond_31
    const/4 v9, 0x0

    .line 93
    :goto_f
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_32

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_10

    :cond_32
    const-wide/16 v3, 0x0

    :goto_10
    double-to-float v1, v3

    .line 94
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_33

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_11

    :cond_33
    const-wide/16 v2, 0x0

    :goto_11
    double-to-float v2, v2

    .line 95
    invoke-virtual {v0, v12}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_34

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_12

    :cond_34
    const-wide/16 v4, 0x0

    :goto_12
    double-to-float v0, v4

    .line 96
    invoke-static {v9, v1, v2, v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetRenderMode(IFFF)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 97
    :sswitch_1b
    const-string v0, "isForestRulerVisible"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_35

    goto/16 :goto_95

    .line 98
    :cond_35
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsForestRulerVisible()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 99
    :sswitch_1c
    const-string v1, "dumpDebugData"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_36

    goto/16 :goto_95

    :cond_36
    move-object/from16 v1, v51

    .line 100
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_37

    goto :goto_13

    :cond_37
    move-object v15, v0

    .line 101
    :goto_13
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_38

    .line 102
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeDumpDebugData(Ljava/lang/String;)V

    .line 103
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 104
    :cond_38
    const-string v0, "INVALID_PATH"

    const-string v1, "Dump path is empty"

    const/4 v2, 0x0

    invoke-virtual {v7, v0, v1, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    .line 105
    :sswitch_1d
    const-string v1, "setDyDOMOverlayOpacity"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    goto/16 :goto_95

    .line 106
    :cond_39
    const-string v1, "opacity"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_3a

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_3a
    move-wide/from16 v0, v49

    double-to-float v0, v0

    .line 107
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetDyDOMOverlayOpacity(F)V

    .line 108
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 109
    :sswitch_1e
    const-string v0, "getPointSize"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3b

    goto/16 :goto_95

    .line 110
    :cond_3b
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPointSize()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 111
    :sswitch_1f
    const-string v1, "setForestViewRotation"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3c

    goto/16 :goto_95

    .line 112
    :cond_3c
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_3d

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_14

    :cond_3d
    const-wide/16 v4, 0x0

    :goto_14
    double-to-float v0, v4

    .line 113
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestViewRotation(F)V

    .line 114
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 115
    :sswitch_20
    const-string v1, "saveCroppedProject"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3e

    goto/16 :goto_95

    .line 116
    :cond_3e
    const-string v1, "savePath"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_3f

    goto :goto_15

    :cond_3f
    move-object v15, v0

    .line 117
    :goto_15
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeSaveCroppedProject(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 118
    :sswitch_21
    const-string v1, "renameForestMark"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_40

    goto/16 :goto_95

    .line 119
    :cond_40
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_41

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v9

    :goto_16
    move-object/from16 v1, v48

    goto :goto_17

    :cond_41
    const/4 v9, 0x0

    goto :goto_16

    .line 120
    :goto_17
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 121
    invoke-static {v9, v0}, Lcom/mindcloudgo/go/McgNative;->nativeRenameForestMark(ILjava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 122
    :sswitch_22
    const-string v0, "getDownsampleResolution"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_42

    goto/16 :goto_95

    .line 123
    :cond_42
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetDownsampleResolution()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 124
    :sswitch_23
    const-string v0, "isFollowEnabled"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_43

    goto/16 :goto_95

    .line 125
    :cond_43
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsFollowEnabled()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 126
    :sswitch_24
    const-string v1, "setFpvBackOffset"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_44

    goto/16 :goto_95

    .line 127
    :cond_44
    const-string v1, "offset"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_45

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_18

    :cond_45
    const-wide/16 v4, 0x0

    :goto_18
    double-to-float v0, v4

    .line 128
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetFpvBackOffset(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 129
    :sswitch_25
    const-string v1, "setVideoMeshOverlayLineWidth"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_46

    goto/16 :goto_95

    .line 130
    :cond_46
    const-string v1, "lineWidth"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_47

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_47
    move-wide/from16 v0, v49

    double-to-float v0, v0

    .line 131
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVideoMeshOverlayLineWidth(F)V

    const/4 v1, 0x0

    .line 132
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 133
    :sswitch_26
    const-string v0, "isConnecting"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_48

    goto/16 :goto_95

    .line 134
    :cond_48
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-eqz v0, :cond_49

    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnecting()I

    move-result v9

    goto :goto_19

    :cond_49
    const/4 v9, 0x0

    :goto_19
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 135
    :sswitch_27
    const-string v1, "setAlpha"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4a

    goto/16 :goto_95

    .line 136
    :cond_4a
    const-string v1, "alpha"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_4b

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_4b
    move-wide/from16 v0, v49

    double-to-float v0, v0

    .line 137
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetAlpha(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 138
    :sswitch_28
    const-string v0, "getClipBoxEditMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4c

    goto/16 :goto_95

    .line 139
    :cond_4c
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetClipBoxEditMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 140
    :sswitch_29
    const-string v1, "setEdlRadius"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4d

    goto/16 :goto_95

    .line 141
    :cond_4d
    const-string v1, "radius"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_4e

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_1a

    :cond_4e
    const-wide/high16 v0, 0x4008000000000000L    # 3.0

    :goto_1a
    double-to-float v0, v0

    .line 142
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetEdlRadius(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 143
    :sswitch_2a
    const-string v0, "clearPreviewCloud"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4f

    goto/16 :goto_95

    .line 144
    :cond_4f
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearPreviewCloud()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 145
    :sswitch_2b
    const-string v0, "exitForestAnnotation"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_50

    goto/16 :goto_95

    .line 146
    :cond_50
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeExitForestAnnotation()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 147
    :sswitch_2c
    const-string v0, "getPlaybackPoseCount"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_51

    goto/16 :goto_95

    .line 148
    :cond_51
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPlaybackPoseCount()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 149
    :sswitch_2d
    const-string v0, "getMaxDisplayHeight"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_52

    goto/16 :goto_95

    .line 150
    :cond_52
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetMaxDisplayHeight()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 151
    :sswitch_2e
    const-string v0, "undoMeasurePoint"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_53

    goto/16 :goto_95

    .line 152
    :cond_53
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeUndoMeasurePoint()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 153
    :sswitch_2f
    const-string v0, "getCropState"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_54

    goto/16 :goto_95

    .line 154
    :cond_54
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetCropState()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 155
    :sswitch_30
    const-string v1, "setVideoMeshOverlayRange"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_55

    goto/16 :goto_95

    .line 156
    :cond_55
    const-string v1, "maxDist"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_56

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v26

    :cond_56
    move-wide/from16 v0, v26

    double-to-float v0, v0

    .line 157
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVideoMeshOverlayRange(F)V

    const/4 v1, 0x0

    .line 158
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 159
    :sswitch_31
    const-string v1, "setControlPointVisible"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_57

    goto/16 :goto_95

    :cond_57
    move-object/from16 v1, v47

    .line 160
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_58

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v13

    goto :goto_1b

    :cond_58
    const/4 v13, 0x1

    .line 161
    :goto_1b
    invoke-static {v13}, Lcom/mindcloudgo/go/McgNative;->nativeSetControlPointVisible(I)V

    .line 162
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 163
    :sswitch_32
    const-string v1, "setVideoMeshOverlayColor"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    goto/16 :goto_95

    .line 164
    :cond_59
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_5a

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_1c

    :cond_5a
    move-wide/from16 v3, v49

    :goto_1c
    double-to-float v1, v3

    .line 165
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_5b

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_1d

    :cond_5b
    move-wide/from16 v2, v49

    :goto_1d
    double-to-float v2, v2

    .line 166
    invoke-virtual {v0, v12}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    if-eqz v3, :cond_5c

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_5c
    move-wide/from16 v3, v49

    double-to-float v3, v3

    .line 167
    invoke-virtual {v0, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_5d

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_1e

    :cond_5d
    const-wide v4, 0x3feb333333333333L    # 0.85

    :goto_1e
    double-to-float v0, v4

    .line 168
    invoke-static {v1, v2, v3, v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVideoMeshOverlayColor(FFFF)V

    const/4 v1, 0x0

    .line 169
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 170
    :sswitch_33
    const-string v1, "setForestMarkMode"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5e

    goto/16 :goto_95

    .line 171
    :cond_5e
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_5f

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_1f

    :cond_5f
    const/4 v9, 0x0

    .line 172
    :goto_1f
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestMarkMode(I)V

    .line 173
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 174
    :sswitch_34
    const-string v1, "locateControlPoint"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_60

    goto/16 :goto_95

    .line 175
    :cond_60
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_61

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_20

    :cond_61
    const/4 v9, 0x0

    .line 176
    :goto_20
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeLocateControlPoint(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_35
    move-object/from16 v2, v44

    move-object/from16 v1, v48

    .line 177
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_62

    goto/16 :goto_95

    :cond_62
    move-object/from16 v6, v28

    move-object/from16 v8, v32

    move-object/from16 v3, v37

    move-object/from16 v5, v45

    move-object/from16 v4, v46

    goto/16 :goto_7b

    :sswitch_36
    const-string v1, "panoPick"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_63

    goto/16 :goto_95

    :cond_63
    move-object/from16 v4, v46

    .line 178
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_64

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    goto :goto_21

    :cond_64
    const-wide/16 v1, 0x0

    :goto_21
    double-to-float v1, v1

    move-object/from16 v5, v45

    .line 179
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_65

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_22

    :cond_65
    const-wide/16 v4, 0x0

    :goto_22
    double-to-float v0, v4

    .line 180
    invoke-static {v1, v0}, Lcom/mindcloudgo/go/McgNative;->nativePanoPick(FF)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 181
    :sswitch_37
    const-string v1, "setEdlEnabled"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_66

    goto/16 :goto_95

    :cond_66
    move-object/from16 v1, v41

    .line 182
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_67

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_23

    :cond_67
    const/4 v9, 0x0

    .line 183
    :goto_23
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetEdlEnabled(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 184
    :sswitch_38
    const-string v0, "isForestGridVisible"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_68

    goto/16 :goto_95

    .line 185
    :cond_68
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsForestGridVisible()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 186
    :sswitch_39
    const-string v0, "undoLastPanoMark"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_69

    goto/16 :goto_95

    .line 187
    :cond_69
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeUndoLastPanoMark()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 188
    :sswitch_3a
    const-string v1, "setVoxelSize"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6a

    goto/16 :goto_95

    .line 189
    :cond_6a
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_6b

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_24

    :cond_6b
    const-wide/16 v4, 0x0

    :goto_24
    double-to-float v0, v4

    .line 190
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVoxelSize(F)V

    .line 191
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 192
    :sswitch_3b
    const-string v1, "removeControlPoint"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6c

    goto/16 :goto_95

    .line 193
    :cond_6c
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_6d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_25

    :cond_6d
    const/4 v9, 0x0

    .line 194
    :goto_25
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeRemoveControlPoint(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 195
    :sswitch_3c
    const-string v0, "exitVideoMeasureMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6e

    goto/16 :goto_95

    .line 196
    :cond_6e
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeExitVideoMeasureMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 197
    :sswitch_3d
    const-string v0, "isTrajectoryVisible"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6f

    goto/16 :goto_95

    .line 198
    :cond_6f
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsTrajectoryVisible()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 199
    :sswitch_3e
    const-string v1, "setForestZoomVelocity"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_70

    goto/16 :goto_95

    .line 200
    :cond_70
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_71

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_71
    move-wide/from16 v0, v49

    double-to-float v0, v0

    .line 201
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestZoomVelocity(F)V

    .line 202
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 203
    :sswitch_3f
    const-string v1, "setForestSliceThickness"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_72

    goto/16 :goto_95

    .line 204
    :cond_72
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_73

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_26

    :cond_73
    const-wide/16 v4, 0x0

    :goto_26
    double-to-float v0, v4

    .line 205
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestSliceThickness(F)V

    .line 206
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 207
    :sswitch_40
    const-string v0, "isForestMarkMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_74

    goto/16 :goto_95

    .line 208
    :cond_74
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsForestMarkMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 209
    :sswitch_41
    const-string v1, "setForestRulerVisible"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_75

    goto/16 :goto_95

    .line 210
    :cond_75
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_76

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_27

    :cond_76
    const/4 v9, 0x0

    .line 211
    :goto_27
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestRulerVisible(I)V

    .line 212
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 213
    :sswitch_42
    const-string v1, "connect"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_77

    goto/16 :goto_95

    .line 214
    :cond_77
    iget-boolean v1, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-nez v1, :cond_78

    move-object/from16 v1, v40

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 215
    :cond_78
    const-string v1, "deviceType"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_79

    const-string v1, "unknown"

    :cond_79
    move-object/from16 v2, v39

    .line 216
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_7a

    move-object v2, v15

    .line 217
    :cond_7a
    const-string v3, "pcPort"

    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_7b

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_28

    :cond_7b
    const/16 v3, 0x1f40

    .line 218
    :goto_28
    const-string v4, "posePort"

    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    if-eqz v4, :cond_7c

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_29

    :cond_7c
    const/16 v4, 0x2328

    .line 219
    :goto_29
    const-string v5, "controlPort"

    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    if-eqz v5, :cond_7d

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_2a

    :cond_7d
    const/4 v5, 0x0

    .line 220
    :goto_2a
    const-string v8, "protocol"

    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_7e

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_2b

    :cond_7e
    const/4 v9, 0x0

    .line 221
    :goto_2b
    new-instance v10, Ljava/lang/Thread;

    .line 222
    new-instance v0, LL2/s;

    move-object v8, v7

    move-object v7, v6

    move v6, v9

    invoke-direct/range {v0 .. v8}, LL2/s;-><init>(Ljava/lang/String;Ljava/lang/String;IIIILcom/mindcloudgo/go/MainActivity;LM2/f;)V

    .line 223
    invoke-direct {v10, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 224
    invoke-virtual {v10}, Ljava/lang/Thread;->start()V

    return-void

    .line 225
    :sswitch_43
    const-string v0, "clearMeasure"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7f

    goto/16 :goto_95

    .line 226
    :cond_7f
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearMeasure()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 227
    :sswitch_44
    const-string v0, "getRenderMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_80

    goto/16 :goto_95

    .line 228
    :cond_80
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetRenderMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 229
    :sswitch_45
    const-string v0, "getSseThreshold"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_81

    goto/16 :goto_95

    .line 230
    :cond_81
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetSseThreshold()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 231
    :sswitch_46
    const-string v1, "setForestRingRadii"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_82

    goto/16 :goto_95

    .line 232
    :cond_82
    const-string v1, "r0"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_83

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v26

    :cond_83
    move-wide/from16 v1, v26

    double-to-float v1, v1

    .line 233
    const-string v2, "r1"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_84

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_2c

    :cond_84
    const-wide/high16 v2, 0x4034000000000000L    # 20.0

    :goto_2c
    double-to-float v2, v2

    .line 234
    const-string v3, "r2"

    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_85

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_2d

    :cond_85
    const-wide/high16 v3, 0x4039000000000000L    # 25.0

    :goto_2d
    double-to-float v0, v3

    .line 235
    invoke-static {v1, v2, v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestRingRadii(FFF)V

    .line 236
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 237
    :sswitch_47
    const-string v1, "setMaxPointBudget"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_86

    goto/16 :goto_95

    .line 238
    :cond_86
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    if-nez v0, :cond_87

    move-object v0, v10

    :cond_87
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    .line 239
    invoke-static {v0, v1}, Lcom/mindcloudgo/go/McgNative;->nativeSetMaxPointBudget(J)V

    .line 240
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 241
    :sswitch_48
    const-string v0, "getBackgroundColor"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_88

    goto/16 :goto_95

    :cond_88
    const/4 v0, 0x4

    .line 242
    new-array v1, v0, [F

    .line 243
    invoke-static {v1}, Lcom/mindcloudgo/go/McgNative;->nativeGetBackgroundColor([F)I

    .line 244
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v9, 0x0

    :goto_2e
    if-ge v9, v0, :cond_89

    .line 245
    aget v3, v1, v9

    float-to-double v3, v3

    .line 246
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    .line 247
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, 0x1

    goto :goto_2e

    .line 248
    :cond_89
    invoke-virtual {v7, v2}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 249
    :sswitch_49
    const-string v0, "getStatus"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8a

    goto/16 :goto_95

    .line 250
    :cond_8a
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-nez v0, :cond_8b

    invoke-virtual {v7, v15}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 251
    :cond_8b
    :try_start_0
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetStatus()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_70

    .line 252
    :catch_0
    invoke-virtual {v7, v15}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_70

    .line 253
    :sswitch_4a
    const-string v0, "stopClipBoxEdit"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8c

    goto/16 :goto_95

    .line 254
    :cond_8c
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeStopClipBoxEdit()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 255
    :sswitch_4b
    const-string v0, "clearAllForestMarks"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8d

    goto/16 :goto_95

    .line 256
    :cond_8d
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearAllForestMarks()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 257
    :sswitch_4c
    const-string v0, "isPanoMarkVisible"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8e

    goto/16 :goto_95

    .line 258
    :cond_8e
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsPanoMarkVisible()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 259
    :sswitch_4d
    const-string v0, "resetOdometry"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8f

    goto/16 :goto_95

    .line 260
    :cond_8f
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-eqz v0, :cond_90

    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeResetOdometry()V

    .line 261
    :cond_90
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 262
    :sswitch_4e
    const-string v1, "setForestMarkVisible"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_91

    goto/16 :goto_95

    .line 263
    :cond_91
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_92

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v13

    goto :goto_2f

    :cond_92
    const/4 v13, 0x1

    .line 264
    :goto_2f
    invoke-static {v13}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestMarkVisible(I)V

    .line 265
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 266
    :sswitch_4f
    const-string v0, "stopPlayback"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_93

    goto/16 :goto_95

    .line 267
    :cond_93
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeStopPlayback()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 268
    :sswitch_50
    const-string v0, "undoCropPoint"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_94

    goto/16 :goto_95

    .line 269
    :cond_94
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeUndoCropPoint()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_51
    move-object/from16 v5, v45

    move-object/from16 v4, v46

    .line 270
    const-string v1, "panoLookAt"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_95

    goto/16 :goto_95

    .line 271
    :cond_95
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_96

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    goto :goto_30

    :cond_96
    const-wide/16 v1, 0x0

    :goto_30
    double-to-float v1, v1

    .line 272
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_97

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_31

    :cond_97
    const-wide/16 v4, 0x0

    :goto_31
    double-to-float v0, v4

    .line 273
    invoke-static {v1, v0}, Lcom/mindcloudgo/go/McgNative;->nativePanoLookAt(FF)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 274
    :sswitch_52
    const-string v0, "getFpvPitchAngle"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_98

    goto/16 :goto_95

    .line 275
    :cond_98
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetFpvPitchAngle()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 276
    :sswitch_53
    const-string v0, "isControlPointVisible"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_99

    goto/16 :goto_95

    .line 277
    :cond_99
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsControlPointVisible()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 278
    :sswitch_54
    const-string v1, "setElevationRange"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9a

    goto/16 :goto_95

    .line 279
    :cond_9a
    const-string v1, "minZ"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_9b

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_32

    :cond_9b
    const-wide/16 v4, 0x0

    :goto_32
    double-to-float v1, v4

    .line 280
    const-string v2, "maxZ"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_9c

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v22

    :cond_9c
    move-wide/from16 v2, v22

    double-to-float v0, v2

    .line 281
    invoke-static {v1, v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetElevationRange(FF)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 282
    :sswitch_55
    const-string v0, "isDyDOMOverlayEnabled"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9d

    goto/16 :goto_95

    .line 283
    :cond_9d
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDyDOMOverlayEnabled()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 284
    :sswitch_56
    const-string v0, "getPlaybackProgress"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9e

    goto/16 :goto_95

    .line 285
    :cond_9e
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPlaybackProgress()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 286
    :sswitch_57
    const-string v0, "resumePlayback"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9f

    goto/16 :goto_95

    .line 287
    :cond_9f
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeResumePlayback()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 288
    :sswitch_58
    const-string v0, "clearPanoPickPoint"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a0

    goto/16 :goto_95

    .line 289
    :cond_a0
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearPanoPickPoint()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 290
    :sswitch_59
    const-string v1, "setCadSliceThickness"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a1

    goto/16 :goto_95

    .line 291
    :cond_a1
    const-string v1, "meters"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_a2

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_33

    :cond_a2
    const-wide v0, 0x3fb999999999999aL    # 0.1

    :goto_33
    double-to-float v0, v0

    .line 292
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetCadSliceThickness(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_5a
    move-object/from16 v1, v41

    .line 293
    const-string v2, "setFollowEnabled"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a3

    goto/16 :goto_95

    .line 294
    :cond_a3
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_a4

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_34

    :cond_a4
    const/4 v9, 0x0

    .line 295
    :goto_34
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetFollowEnabled(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 296
    :sswitch_5b
    const-string v0, "isConnected"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a5

    goto/16 :goto_95

    .line 297
    :cond_a5
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-eqz v0, :cond_a6

    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsDeviceConnected()I

    move-result v9

    goto :goto_35

    :cond_a6
    const/4 v9, 0x0

    :goto_35
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 298
    :sswitch_5c
    const-string v0, "disconnect"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a7

    goto/16 :goto_95

    .line 299
    :cond_a7
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-nez v0, :cond_a8

    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 300
    :cond_a8
    new-instance v0, Ljava/lang/Thread;

    .line 301
    new-instance v1, LL2/t;

    const/4 v2, 0x0

    invoke-direct {v1, v6, v7, v2}, LL2/t;-><init>(Lcom/mindcloudgo/go/MainActivity;LM2/f;I)V

    .line 302
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 303
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void

    .line 304
    :sswitch_5d
    const-string v0, "startCadConversion"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a9

    goto/16 :goto_95

    .line 305
    :cond_a9
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeStartCadConversion()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 306
    :sswitch_5e
    const-string v0, "isVideoMeshOverlayEnabled"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_aa

    goto/16 :goto_95

    .line 307
    :cond_aa
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsVideoMeshOverlayEnabled()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 308
    :sswitch_5f
    const-string v0, "registerPanoMarkCallbacks"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_ab

    goto/16 :goto_95

    .line 309
    :cond_ab
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeRegisterPanoMarkCallbacks()V

    .line 310
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 311
    :sswitch_60
    const-string v1, "setPanoMarkVisible"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_ac

    goto/16 :goto_95

    .line 312
    :cond_ac
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_ad

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v13

    goto :goto_36

    :cond_ad
    const/4 v13, 0x1

    .line 313
    :goto_36
    invoke-static {v13}, Lcom/mindcloudgo/go/McgNative;->nativeSetPanoMarkVisible(I)V

    .line 314
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 315
    :sswitch_61
    const-string v0, "addControlPoint"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_ae

    goto/16 :goto_95

    .line 316
    :cond_ae
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeAddControlPoint()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 317
    :sswitch_62
    const-string v0, "getForestCloudZRange"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_af

    goto/16 :goto_95

    .line 318
    :cond_af
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetForestCloudZRange()[F

    move-result-object v0

    if-eqz v0, :cond_b0

    .line 319
    invoke-static {v0}, Lx3/f;->x([F)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_b0
    const/4 v1, 0x0

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 320
    :sswitch_63
    const-string v1, "setPlaybackSpeed"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b1

    goto/16 :goto_95

    .line 321
    :cond_b1
    const-string v1, "speed"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_b2

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_b2
    move-wide/from16 v0, v49

    double-to-float v0, v0

    .line 322
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetPlaybackSpeed(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 323
    :sswitch_64
    const-string v1, "getVideoMeasureFrameThumbnail"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b3

    goto/16 :goto_95

    :cond_b3
    move-object/from16 v1, v38

    .line 324
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_b4

    goto :goto_37

    :cond_b4
    move-object v15, v0

    .line 325
    :goto_37
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeGetVideoMeasureFrameThumbnail(Ljava/lang/String;)[B

    move-result-object v0

    if-eqz v0, :cond_b5

    .line 326
    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_b5
    const/4 v1, 0x0

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 327
    :sswitch_65
    const-string v0, "getPlaybackSmoothWindow"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b6

    goto/16 :goto_95

    .line 328
    :cond_b6
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPlaybackSmoothWindow()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_66
    move-object/from16 v5, v45

    move-object/from16 v4, v46

    move-object/from16 v1, v48

    .line 329
    const-string v2, "addVideoMeasurePoint"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b7

    goto/16 :goto_95

    .line 330
    :cond_b7
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_b8

    move-object/from16 v16, v15

    goto :goto_38

    :cond_b8
    move-object/from16 v16, v1

    .line 331
    :goto_38
    invoke-static {v0, v3}, Lcom/mindcloudgo/go/MainActivity;->n(Lh3/m;Ljava/lang/String;)D

    move-result-wide v17

    invoke-static {v0, v8}, Lcom/mindcloudgo/go/MainActivity;->n(Lh3/m;Ljava/lang/String;)D

    move-result-wide v19

    invoke-static {v0, v4}, Lcom/mindcloudgo/go/MainActivity;->n(Lh3/m;Ljava/lang/String;)D

    move-result-wide v21

    invoke-static {v0, v5}, Lcom/mindcloudgo/go/MainActivity;->n(Lh3/m;Ljava/lang/String;)D

    move-result-wide v23

    move-object/from16 v3, v37

    invoke-static {v0, v3}, Lcom/mindcloudgo/go/MainActivity;->n(Lh3/m;Ljava/lang/String;)D

    move-result-wide v25

    .line 332
    const-string v1, "north"

    invoke-static {v0, v1}, Lcom/mindcloudgo/go/MainActivity;->n(Lh3/m;Ljava/lang/String;)D

    move-result-wide v27

    const-string v1, "east"

    invoke-static {v0, v1}, Lcom/mindcloudgo/go/MainActivity;->n(Lh3/m;Ljava/lang/String;)D

    move-result-wide v29

    const-string v1, "height"

    invoke-static {v0, v1}, Lcom/mindcloudgo/go/MainActivity;->n(Lh3/m;Ljava/lang/String;)D

    move-result-wide v31

    .line 333
    const-string v1, "crs"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_b9

    move-object/from16 v33, v15

    goto :goto_39

    :cond_b9
    move-object/from16 v33, v0

    .line 334
    :goto_39
    invoke-static/range {v16 .. v33}, Lcom/mindcloudgo/go/McgNative;->nativeAddVideoMeasurePoint(Ljava/lang/String;DDDDDDDDLjava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 335
    :sswitch_67
    const-string v1, "locateForestMark"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_ba

    goto/16 :goto_95

    .line 336
    :cond_ba
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_bb

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_3a

    :cond_bb
    const/4 v9, 0x0

    .line 337
    :goto_3a
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeLocateForestMark(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 338
    :sswitch_68
    const-string v1, "loadLAS"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_bc

    goto/16 :goto_95

    .line 339
    :cond_bc
    invoke-virtual {v0, v14}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_bd

    move-object v1, v15

    :cond_bd
    move-object/from16 v2, v36

    .line 340
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_be

    goto :goto_3b

    :cond_be
    move-object v15, v0

    .line 341
    :goto_3b
    invoke-static {v1, v15}, Lcom/mindcloudgo/go/McgNative;->nativeLoadLAS(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 342
    :sswitch_69
    const-string v0, "isForestAnnotationActive"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_bf

    goto/16 :goto_95

    .line 343
    :cond_bf
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsForestAnnotationActive()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 344
    :sswitch_6a
    const-string v0, "getDyDOMOverlayOpacity"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c0

    goto/16 :goto_95

    .line 345
    :cond_c0
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetDyDOMOverlayOpacity()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 346
    :sswitch_6b
    const-string v0, "resetClipBox"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c1

    goto/16 :goto_95

    .line 347
    :cond_c1
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeResetClipBox()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 348
    :sswitch_6c
    const-string v0, "clearCropPoints"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c2

    goto/16 :goto_95

    .line 349
    :cond_c2
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearCropPoints()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 350
    :sswitch_6d
    const-string v1, "setRtkInfo"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c3

    goto/16 :goto_95

    .line 351
    :cond_c3
    const-string v1, "lon"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_c4

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    move-wide v11, v1

    goto :goto_3c

    :cond_c4
    const-wide/16 v11, 0x0

    .line 352
    :goto_3c
    const-string v1, "lat"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_c5

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    move-wide v13, v1

    goto :goto_3d

    :cond_c5
    const-wide/16 v13, 0x0

    .line 353
    :goto_3d
    const-string v1, "alt"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_c6

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    move-wide v15, v4

    goto :goto_3e

    :cond_c6
    const-wide/16 v15, 0x0

    .line 354
    :goto_3e
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-eqz v0, :cond_c7

    invoke-static/range {v11 .. v16}, Lcom/mindcloudgo/go/McgNative;->nativeSetRtkInfo(DDD)V

    .line 355
    :cond_c7
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_6e
    move-object/from16 v1, v51

    .line 356
    const-string v2, "loadCalibrationFile"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c8

    goto/16 :goto_95

    .line 357
    :cond_c8
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_c9

    goto :goto_3f

    :cond_c9
    move-object v15, v0

    .line 358
    :goto_3f
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-eqz v0, :cond_ca

    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeLoadCalibrationFile(Ljava/lang/String;)I

    move-result v1

    goto :goto_40

    :cond_ca
    const/4 v1, -0x1

    :goto_40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 359
    :sswitch_6f
    const-string v1, "setXRayParams"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_cb

    goto/16 :goto_95

    .line 360
    :cond_cb
    const-string v1, "range"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_cc

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    goto :goto_41

    :cond_cc
    move-wide/from16 v1, v49

    :goto_41
    double-to-float v1, v1

    .line 361
    const-string v2, "whitePoint"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_cd

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_42

    :cond_cd
    const-wide v2, 0x401ccccccccccccdL    # 7.2

    :goto_42
    double-to-float v2, v2

    .line 362
    const-string v3, "contrast"

    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    if-eqz v3, :cond_ce

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_43

    :cond_ce
    const-wide v3, 0x3ff3333333333333L    # 1.2

    :goto_43
    double-to-float v3, v3

    .line 363
    const-string v4, "pointScale"

    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_cf

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_cf
    move-wide/from16 v4, v49

    double-to-float v0, v4

    .line 364
    invoke-static {v1, v2, v3, v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetXRayParams(FFFF)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_70
    move-object/from16 v1, v51

    .line 365
    const-string v2, "debugDumpTree"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d0

    goto/16 :goto_95

    .line 366
    :cond_d0
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_d1

    goto :goto_44

    :cond_d1
    move-object v15, v0

    .line 367
    :goto_44
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeDebugDumpTree(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 368
    :sswitch_71
    const-string v1, "addPanoMark"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d2

    goto/16 :goto_95

    .line 369
    :cond_d2
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_d3

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_45

    :cond_d3
    const/4 v9, 0x0

    .line 370
    :goto_45
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeAddPanoMark(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 371
    :sswitch_72
    const-string v0, "startClipBoxEdit"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d4

    goto/16 :goto_95

    .line 372
    :cond_d4
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeStartClipBoxEdit()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 373
    :sswitch_73
    const-string v1, "setMeasureUnit"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d5

    goto/16 :goto_95

    .line 374
    :cond_d5
    const-string v1, "unit"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_d6

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_46

    :cond_d6
    const/4 v9, 0x0

    .line 375
    :goto_46
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetMeasureUnit(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 376
    :sswitch_74
    const-string v0, "isXRayEnabled"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d7

    goto/16 :goto_95

    .line 377
    :cond_d7
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsXRayEnabled()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 378
    :sswitch_75
    const-string v1, "seekPlayback"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d8

    goto/16 :goto_95

    .line 379
    :cond_d8
    const-string v1, "progress"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_d9

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_47

    :cond_d9
    const-wide/16 v4, 0x0

    :goto_47
    double-to-float v0, v4

    .line 380
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSeekPlayback(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 381
    :sswitch_76
    const-string v0, "getEdlStrength"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_da

    goto/16 :goto_95

    .line 382
    :cond_da
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetEdlStrength()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 383
    :sswitch_77
    const-string v1, "forwardTouchEvent"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_db

    goto/16 :goto_95

    .line 384
    :cond_db
    invoke-virtual/range {p0 .. p1}, Lcom/mindcloudgo/go/MainActivity;->o(Lh3/m;)V

    const/4 v1, 0x0

    .line 385
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 386
    :sswitch_78
    const-string v0, "pausePlayback"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_dc

    goto/16 :goto_95

    .line 387
    :cond_dc
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativePausePlayback()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 388
    :sswitch_79
    const-string v1, "getControlPoint"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_dd

    goto/16 :goto_95

    .line 389
    :cond_dd
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_de

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_48

    :cond_de
    const/4 v9, 0x0

    .line 390
    :goto_48
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeGetControlPoint(I)[D

    move-result-object v0

    .line 391
    invoke-static {v0}, Lx3/f;->w([D)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 392
    :sswitch_7a
    const-string v0, "stopLasSimulation"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_df

    goto/16 :goto_95

    .line 393
    :cond_df
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeStopLasSimulation()V

    .line 394
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 395
    :sswitch_7b
    const-string v0, "getForestRingRadii"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e0

    goto/16 :goto_95

    .line 396
    :cond_e0
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetForestRingRadii()[F

    move-result-object v0

    if-eqz v0, :cond_e1

    .line 397
    invoke-static {v0}, Lx3/f;->x([F)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_e1
    const/4 v1, 0x0

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 398
    :sswitch_7c
    const-string v0, "clearAllControlPoints"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e2

    goto/16 :goto_95

    .line 399
    :cond_e2
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearAllControlPoints()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 400
    :sswitch_7d
    const-string v0, "enterCadMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e3

    goto/16 :goto_95

    .line 401
    :cond_e3
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeEnterCadMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 402
    :sswitch_7e
    const-string v0, "saveVideoMeasureFrame"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e4

    goto/16 :goto_95

    .line 403
    :cond_e4
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeSaveVideoMeasureFrame()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 404
    :sswitch_7f
    const-string v1, "setRamOctreeMergeCount"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e5

    goto/16 :goto_95

    .line 405
    :cond_e5
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_e6

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_49

    :cond_e6
    const/4 v9, 0x0

    .line 406
    :goto_49
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetRamOctreeMergeCount(I)V

    .line 407
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 408
    :sswitch_80
    const-string v0, "getEdlRadius"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e7

    goto/16 :goto_95

    .line 409
    :cond_e7
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetEdlRadius()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 410
    :sswitch_81
    const-string v1, "setMaxDisplayHeight"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e8

    goto/16 :goto_95

    .line 411
    :cond_e8
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_e9

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_4a

    :cond_e9
    const-wide/16 v4, 0x0

    :goto_4a
    double-to-float v0, v4

    .line 412
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetMaxDisplayHeight(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 413
    :sswitch_82
    const-string v0, "closeCutaway"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_ea

    goto/16 :goto_95

    .line 414
    :cond_ea
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeCloseCutaway()V

    .line 415
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_83
    move-object/from16 v1, v51

    .line 416
    const-string v2, "debugLoadTree"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_eb

    goto/16 :goto_95

    .line 417
    :cond_eb
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_ec

    goto :goto_4b

    :cond_ec
    move-object v15, v0

    .line 418
    :goto_4b
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeDebugLoadTree(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 419
    :sswitch_84
    const-string v0, "getPlaybackDuration"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_ed

    goto/16 :goto_95

    .line 420
    :cond_ed
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPlaybackDuration()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 421
    :sswitch_85
    const-string v1, "exportSurveyCrs"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_ee

    goto/16 :goto_95

    :cond_ee
    move-object/from16 v1, v35

    .line 422
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    move-object/from16 v2, v34

    .line 423
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [D

    if-eqz v1, :cond_f0

    .line 424
    invoke-static {v1}, LT3/o;->a0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_ef

    goto :goto_4c

    :cond_ef
    if-nez v0, :cond_f1

    :cond_f0
    :goto_4c
    const/4 v2, 0x0

    goto :goto_4d

    .line 425
    :cond_f1
    :try_start_1
    invoke-static {v1, v0}, Lcom/mindcloudgo/go/McgNative;->nativeExportSurveyCrs(Ljava/lang/String;[D)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_70

    :catch_1
    move-exception v0

    .line 426
    const-string v1, "crs_export_failed"

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v7, v1, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_70

    .line 427
    :goto_4d
    const-string v0, "invalid_crs_request"

    const-string v1, "Missing CRS request"

    invoke-virtual {v7, v0, v1, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_70

    :sswitch_86
    move-object/from16 v1, v40

    .line 428
    const-string v2, "exportProjectCloud"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f2

    goto/16 :goto_95

    .line 429
    :cond_f2
    iget-boolean v2, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-nez v2, :cond_f3

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_f3
    move-object/from16 v8, v32

    .line 430
    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_f4

    move-object v1, v15

    .line 431
    :cond_f4
    const-string v2, "targetDir"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_f5

    move-object v2, v15

    .line 432
    :cond_f5
    const-string v3, "format"

    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_f6

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v9

    move v3, v9

    goto :goto_4e

    :cond_f6
    const/4 v3, 0x0

    .line 433
    :goto_4e
    const-string v4, "downsampleCm"

    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    if-eqz v4, :cond_f7

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_4f

    :cond_f7
    const-wide/16 v4, 0x0

    :goto_4f
    double-to-float v4, v4

    .line 434
    const-string v5, "bCompress"

    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_f8

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v13

    move v5, v13

    goto :goto_50

    :cond_f8
    const/4 v5, 0x1

    .line 435
    :goto_50
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeRegisterProjectExportCallback()V

    .line 436
    new-instance v8, Ljava/lang/Thread;

    .line 437
    new-instance v0, LL2/u;

    invoke-direct/range {v0 .. v7}, LL2/u;-><init>(Ljava/lang/String;Ljava/lang/String;IFILcom/mindcloudgo/go/MainActivity;LM2/f;)V

    .line 438
    invoke-direct {v8, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 439
    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    return-void

    :sswitch_87
    move-object/from16 v2, v36

    .line 440
    const-string v1, "loadOctree"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f9

    goto/16 :goto_95

    .line 441
    :cond_f9
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_fa

    goto :goto_51

    :cond_fa
    move-object v15, v0

    .line 442
    :goto_51
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeLoadOctree(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 443
    :sswitch_88
    const-string v0, "clearRendererScene"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_fb

    goto/16 :goto_95

    .line 444
    :cond_fb
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearRendererScene()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 445
    :sswitch_89
    const-string v1, "enableDyDOMOverlay"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_fc

    goto/16 :goto_95

    .line 446
    :cond_fc
    const-string v1, "scene"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_fd

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_52

    :cond_fd
    const/4 v1, 0x0

    .line 447
    :goto_52
    const-string v2, "highlightMode"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_fe

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_53

    :cond_fe
    const/4 v9, 0x0

    .line 448
    :goto_53
    invoke-static {v1, v9}, Lcom/mindcloudgo/go/McgNative;->nativeEnableDyDOMOverlay(II)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 449
    :sswitch_8a
    const-string v0, "getBuildThreshold"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_ff

    goto/16 :goto_95

    .line 450
    :cond_ff
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetBuildThreshold()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 451
    :sswitch_8b
    const-string v0, "disableDyDOMOverlay"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_100

    goto/16 :goto_95

    .line 452
    :cond_100
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDisableDyDOMOverlay()V

    .line 453
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 454
    :sswitch_8c
    const-string v1, "setVideoMeshOverlay"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_101

    goto/16 :goto_95

    .line 455
    :cond_101
    const-string v1, "enable"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    .line 456
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVideoMeshOverlay(I)V

    const/4 v1, 0x0

    .line 457
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 458
    :sswitch_8d
    const-string v0, "isClipBoxEnabled"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_102

    goto/16 :goto_95

    .line 459
    :cond_102
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsClipBoxEnabled()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_8e
    move-object/from16 v1, v51

    .line 460
    const-string v2, "openProject"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_103

    goto/16 :goto_95

    .line 461
    :cond_103
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_104

    goto :goto_54

    :cond_104
    move-object v15, v0

    .line 462
    :goto_54
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeOpenProject(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_8f
    move-object/from16 v1, v51

    .line 463
    const-string v2, "deleteProject"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_105

    goto/16 :goto_95

    .line 464
    :cond_105
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_106

    goto :goto_55

    :cond_106
    move-object v15, v0

    .line 465
    :goto_55
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeDeleteProject(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 466
    :sswitch_90
    const-string v1, "setHoleVisible"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_107

    goto/16 :goto_95

    .line 467
    :cond_107
    invoke-virtual/range {p0 .. p1}, Lcom/mindcloudgo/go/MainActivity;->r(Lh3/m;)V

    const/4 v1, 0x0

    .line 468
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 469
    :sswitch_91
    const-string v1, "removePanoMark"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_108

    goto/16 :goto_95

    .line 470
    :cond_108
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_109

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_56

    :cond_109
    const/4 v9, 0x0

    .line 471
    :goto_56
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeRemovePanoMark(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 472
    :sswitch_92
    const-string v1, "removePanoSubMark"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10a

    goto/16 :goto_95

    :cond_10a
    move-object/from16 v2, v31

    .line 473
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_10b

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_57

    :cond_10b
    const/4 v1, 0x0

    .line 474
    :goto_57
    const-string v2, "subId"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_10c

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_58

    :cond_10c
    const/4 v9, 0x0

    .line 475
    :goto_58
    invoke-static {v1, v9}, Lcom/mindcloudgo/go/McgNative;->nativeRemovePanoSubMark(II)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 476
    :sswitch_93
    const-string v0, "getVoxelSize"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10d

    goto/16 :goto_95

    .line 477
    :cond_10d
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetVoxelSize()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 478
    :sswitch_94
    const-string v0, "isForestRingsVisible"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10e

    goto/16 :goto_95

    .line 479
    :cond_10e
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsForestRingsVisible()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 480
    :sswitch_95
    const-string v1, "setHoleLayout"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10f

    goto/16 :goto_95

    .line 481
    :cond_10f
    invoke-virtual/range {p0 .. p1}, Lcom/mindcloudgo/go/MainActivity;->q(Lh3/m;)V

    const/4 v1, 0x0

    .line 482
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 483
    :sswitch_96
    const-string v0, "isLasSimulationRunning"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_110

    goto/16 :goto_95

    .line 484
    :cond_110
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsLasSimulationRunning()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 485
    :sswitch_97
    const-string v0, "getForestSliceHeightMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_111

    goto/16 :goto_95

    .line 486
    :cond_111
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetForestSliceHeightMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 487
    :sswitch_98
    const-string v0, "getControlPointList"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_112

    goto/16 :goto_95

    .line 488
    :cond_112
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetControlPointList()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 489
    :sswitch_99
    const-string v0, "getXRayParams"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_113

    goto/16 :goto_95

    .line 490
    :cond_113
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetXRayParams()[F

    move-result-object v0

    .line 491
    new-instance v1, Ljava/util/ArrayList;

    array-length v2, v0

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 492
    array-length v2, v0

    const/4 v9, 0x0

    :goto_59
    if-ge v9, v2, :cond_114

    aget v3, v0, v9

    float-to-double v3, v3

    .line 493
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    .line 494
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, 0x1

    goto :goto_59

    .line 495
    :cond_114
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 496
    :sswitch_9a
    const-string v1, "setForestGridVisible"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_115

    goto/16 :goto_95

    .line 497
    :cond_115
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_116

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_5a

    :cond_116
    const/4 v9, 0x0

    .line 498
    :goto_5a
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestGridVisible(I)V

    .line 499
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 500
    :sswitch_9b
    const-string v0, "isMaxDisplayHeightEnabled"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_117

    goto/16 :goto_95

    .line 501
    :cond_117
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsMaxDisplayHeightEnabled()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 502
    :sswitch_9c
    const-string v0, "getPointCloudCounts"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_118

    goto/16 :goto_95

    .line 503
    :cond_118
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-nez v0, :cond_119

    move-object/from16 v0, v30

    filled-new-array {v0, v0, v0}, [Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0}, Lx3/h;->o([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_119
    move-object/from16 v0, v30

    .line 504
    :try_start_2
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPointCloudCounts()[J

    move-result-object v1

    .line 505
    invoke-static {v1}, Lx3/f;->z([J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto/16 :goto_70

    .line 506
    :catch_2
    filled-new-array {v0, v0, v0}, [Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0}, Lx3/h;->o([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_70

    :sswitch_9d
    move-object/from16 v1, v47

    .line 507
    const-string v2, "setTrajectoryVisible"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11a

    goto/16 :goto_95

    .line 508
    :cond_11a
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_11b

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v13

    goto :goto_5b

    :cond_11b
    const/4 v13, 0x1

    .line 509
    :goto_5b
    invoke-static {v13}, Lcom/mindcloudgo/go/McgNative;->nativeSetTrajectoryVisible(I)V

    .line 510
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 511
    :sswitch_9e
    const-string v0, "isSearchPaused"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11c

    goto/16 :goto_95

    .line 512
    :cond_11c
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsSearchPaused()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 513
    :sswitch_9f
    const-string v0, "isClipBoxEditing"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11d

    goto/16 :goto_95

    .line 514
    :cond_11d
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsClipBoxEditing()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 515
    :sswitch_a0
    const-string v1, "setDownsampleResolution"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11e

    goto/16 :goto_95

    .line 516
    :cond_11e
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_11f

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_5c

    :cond_11f
    const-wide/16 v4, 0x0

    :goto_5c
    double-to-float v0, v4

    .line 517
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetDownsampleResolution(F)V

    .line 518
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 519
    :sswitch_a1
    const-string v0, "getVideoDecoderInfo"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_120

    goto/16 :goto_95

    .line 520
    :cond_120
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetVideoDecoderInfo()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 521
    :sswitch_a2
    const-string v0, "panoEnd"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_121

    goto/16 :goto_95

    .line 522
    :cond_121
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativePanoEnd()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_a3
    move-object/from16 v2, v39

    .line 523
    const-string v1, "enableVideoMode"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_122

    goto/16 :goto_95

    .line 524
    :cond_122
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_123

    const-string v1, "10.42.0.1"

    .line 525
    :cond_123
    const-string v2, "videoPort"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_124

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_5d

    :cond_124
    const/16 v2, 0x1f43

    .line 526
    :goto_5d
    const-string v3, "codecHint"

    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_125

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_5e

    :cond_125
    const/4 v0, 0x2

    .line 527
    :goto_5e
    invoke-static {v1, v2, v0}, Lcom/mindcloudgo/go/McgNative;->nativeEnableVideoMode(Ljava/lang/String;II)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 528
    :sswitch_a4
    const-string v1, "setFov"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_126

    goto/16 :goto_95

    .line 529
    :cond_126
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    if-nez v0, :cond_127

    const-wide v0, 0x4046800000000000L    # 45.0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    :cond_127
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    .line 530
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetFov(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 531
    :sswitch_a5
    const-string v1, "cropPointCloud"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_128

    goto/16 :goto_95

    .line 532
    :cond_128
    const-string v1, "cropMode"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_129

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_5f

    :cond_129
    const/4 v9, 0x0

    .line 533
    :goto_5f
    const-string v1, "cacheDir"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_12a

    goto :goto_60

    :cond_12a
    move-object v15, v0

    .line 534
    :goto_60
    invoke-static {v9, v15}, Lcom/mindcloudgo/go/McgNative;->nativeCropPointCloud(ILjava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 535
    :sswitch_a6
    const-string v0, "enterCropMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12b

    goto/16 :goto_95

    .line 536
    :cond_12b
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeEnterCropMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 537
    :sswitch_a7
    const-string v1, "removeForestMark"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12c

    goto/16 :goto_95

    .line 538
    :cond_12c
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_12d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_61

    :cond_12d
    const/4 v9, 0x0

    .line 539
    :goto_61
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeRemoveForestMark(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 540
    :sswitch_a8
    const-string v1, "setTrajectoryColor"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12e

    goto/16 :goto_95

    .line 541
    :cond_12e
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_12f

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_62

    :cond_12f
    const-wide/16 v3, 0x0

    :goto_62
    double-to-float v1, v3

    .line 542
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_130

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_63

    :cond_130
    const-wide/16 v2, 0x0

    :goto_63
    double-to-float v2, v2

    .line 543
    invoke-virtual {v0, v12}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    if-eqz v3, :cond_131

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_64

    :cond_131
    const-wide/16 v4, 0x0

    :goto_64
    double-to-float v3, v4

    .line 544
    invoke-virtual {v0, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_132

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_132
    move-wide/from16 v4, v49

    double-to-float v0, v4

    .line 545
    invoke-static {v1, v2, v3, v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetTrajectoryColor(FFFF)V

    .line 546
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 547
    :sswitch_a9
    const-string v0, "getMaxPreviewBuffer"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_133

    goto/16 :goto_95

    .line 548
    :cond_133
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetMaxPreviewBuffer()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 549
    :sswitch_aa
    const-string v0, "getVideoMeasurePointList"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_134

    goto/16 :goto_95

    .line 550
    :cond_134
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetVideoMeasurePointList()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 551
    :sswitch_ab
    const-string v0, "isVideoModeEnabled"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_135

    goto/16 :goto_95

    .line 552
    :cond_135
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsVideoModeEnabled()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 553
    :sswitch_ac
    const-string v0, "getVideoMeasurePickMarkList"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_136

    goto/16 :goto_95

    .line 554
    :cond_136
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetVideoMeasurePickMarkList()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_ad
    move-object/from16 v1, v41

    .line 555
    const-string v2, "setXRayEnabled"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_137

    goto/16 :goto_95

    .line 556
    :cond_137
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_138

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_65

    :cond_138
    const/4 v9, 0x0

    .line 557
    :goto_65
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetXRayEnabled(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 558
    :sswitch_ae
    const-string v0, "getForestViewRotation"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_139

    goto/16 :goto_95

    .line 559
    :cond_139
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetForestViewRotation()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 560
    :sswitch_af
    const-string v0, "getViewMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13a

    goto/16 :goto_95

    .line 561
    :cond_13a
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetViewMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 562
    :sswitch_b0
    const-string v0, "getFpvBackOffset"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13b

    goto/16 :goto_95

    .line 563
    :cond_13b
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetFpvBackOffset()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 564
    :sswitch_b1
    const-string v0, "getForestSliceThickness"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13c

    goto/16 :goto_95

    .line 565
    :cond_13c
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetForestSliceThickness()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_b2
    move-object/from16 v1, v52

    .line 566
    const-string v2, "setViewMode"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_13d

    goto/16 :goto_95

    .line 567
    :cond_13d
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_13e

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_66

    :cond_13e
    const/4 v9, 0x0

    .line 568
    :goto_66
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetViewMode(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_b3
    move-object/from16 v8, v32

    move-object/from16 v3, v37

    move-object/from16 v2, v44

    move-object/from16 v5, v45

    move-object/from16 v4, v46

    move-object/from16 v1, v48

    .line 569
    const-string v6, "writePhysicalRtkMark"

    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_13f

    goto/16 :goto_95

    :cond_13f
    move-object/from16 v6, v28

    goto/16 :goto_7b

    :sswitch_b4
    const-string v1, "setMeasureFontSize"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_140

    goto/16 :goto_95

    :cond_140
    move-object/from16 v1, v33

    .line 570
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_141

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_67

    :cond_141
    const-wide/high16 v0, 0x4030000000000000L    # 16.0

    .line 571
    :goto_67
    invoke-static {v0, v1}, Lcom/mindcloudgo/go/McgNative;->nativeSetMeasureFontSize(D)V

    .line 572
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_b5
    move-object/from16 v1, v51

    .line 573
    const-string v2, "setMeasureFontPath"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_142

    goto/16 :goto_95

    .line 574
    :cond_142
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_143

    goto :goto_68

    :cond_143
    move-object v15, v0

    .line 575
    :goto_68
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeSetMeasureFontPath(Ljava/lang/String;)V

    .line 576
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 577
    :sswitch_b6
    const-string v1, "setFpvPitchAngle"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_144

    goto/16 :goto_95

    .line 578
    :cond_144
    const-string v1, "angle"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_145

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_69

    :cond_145
    const-wide/high16 v0, 0x402e000000000000L    # 15.0

    :goto_69
    double-to-float v0, v0

    .line 579
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetFpvPitchAngle(F)V

    .line 580
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_b7
    move-object/from16 v1, v33

    .line 581
    const-string v2, "setPointSize"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_146

    goto/16 :goto_95

    .line 582
    :cond_146
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_147

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_6a

    :cond_147
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    :goto_6a
    double-to-float v0, v0

    .line 583
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetPointSize(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 584
    :sswitch_b8
    const-string v0, "disableVideoMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_148

    goto/16 :goto_95

    .line 585
    :cond_148
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDisableVideoMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 586
    :sswitch_b9
    const-string v1, "setForestRingsVisible"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_149

    goto/16 :goto_95

    .line 587
    :cond_149
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_14a

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_6b

    :cond_14a
    const/4 v9, 0x0

    .line 588
    :goto_6b
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestRingsVisible(I)V

    .line 589
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 590
    :sswitch_ba
    const-string v0, "exitCropMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14b

    goto/16 :goto_95

    .line 591
    :cond_14b
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeExitCropMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 592
    :sswitch_bb
    const-string v0, "getForestSliceHeight"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14c

    goto/16 :goto_95

    .line 593
    :cond_14c
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetForestSliceHeight()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 594
    :sswitch_bc
    const-string v1, "panoBegin"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14d

    goto/16 :goto_95

    .line 595
    :cond_14d
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_14e

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_6c

    :cond_14e
    const/4 v9, 0x0

    .line 596
    :goto_6c
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativePanoBegin(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 597
    :sswitch_bd
    const-string v0, "getFov"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14f

    goto/16 :goto_95

    .line 598
    :cond_14f
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetFov()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_be
    move-object/from16 v1, v33

    .line 599
    const-string v2, "setPanoMarkSize"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_150

    goto/16 :goto_95

    .line 600
    :cond_150
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_151

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_6d

    :cond_151
    const-wide v0, 0x3fc999999999999aL    # 0.2

    .line 601
    :goto_6d
    invoke-static {v0, v1}, Lcom/mindcloudgo/go/McgNative;->nativeSetPanoMarkSize(D)V

    .line 602
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_bf
    move-object/from16 v1, v38

    .line 603
    const-string v2, "deleteVideoMeasureFrame"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_152

    goto/16 :goto_95

    .line 604
    :cond_152
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_153

    goto :goto_6e

    :cond_153
    move-object v15, v0

    .line 605
    :goto_6e
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeDeleteVideoMeasureFrame(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 606
    :sswitch_c0
    const-string v1, "setBuildThreshold"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_154

    goto/16 :goto_95

    .line 607
    :cond_154
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    if-nez v0, :cond_155

    move-object v0, v10

    :cond_155
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    .line 608
    invoke-static {v0, v1}, Lcom/mindcloudgo/go/McgNative;->nativeSetBuildThreshold(J)V

    .line 609
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 610
    :sswitch_c1
    const-string v0, "getRamOctreeMaxCount"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_156

    goto/16 :goto_95

    .line 611
    :cond_156
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetRamOctreeMaxCount()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 612
    :sswitch_c2
    const-string v1, "setForestSliceHeightMode"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_157

    goto/16 :goto_95

    .line 613
    :cond_157
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_158

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_6f

    :cond_158
    const/4 v9, 0x0

    .line 614
    :goto_6f
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestSliceHeightMode(I)V

    .line 615
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 616
    :sswitch_c3
    const-string v0, "getOdometryData"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_159

    goto/16 :goto_95

    .line 617
    :cond_159
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-nez v0, :cond_15a

    move-object/from16 v0, v29

    filled-new-array {v0, v0, v0}, [Ljava/lang/Double;

    move-result-object v0

    invoke-static {v0}, Lx3/h;->o([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_15a
    move-object/from16 v0, v29

    .line 618
    :try_start_3
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetOdometryData()[D

    move-result-object v1

    .line 619
    invoke-static {v1}, Lx3/f;->w([D)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_70

    .line 620
    :catch_3
    filled-new-array {v0, v0, v0}, [Ljava/lang/Double;

    move-result-object v0

    invoke-static {v0}, Lx3/h;->o([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    :goto_70
    return-void

    .line 621
    :sswitch_c4
    const-string v0, "getRamOctreeMergeCount"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15b

    goto/16 :goto_95

    .line 622
    :cond_15b
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetRamOctreeMergeCount()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_c5
    move-object/from16 v1, v38

    .line 623
    const-string v2, "loadVideoMeasureFrame"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_15c

    goto/16 :goto_95

    .line 624
    :cond_15c
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_15d

    goto :goto_71

    :cond_15d
    move-object v15, v0

    .line 625
    :goto_71
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeLoadVideoMeasureFrame(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 626
    :sswitch_c6
    const-string v0, "exitCadMode"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    goto/16 :goto_95

    .line 627
    :cond_15e
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeExitCadMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 628
    :sswitch_c7
    const-string v0, "computeCutaway"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15f

    goto/16 :goto_95

    .line 629
    :cond_15f
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeComputeCutaway()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 630
    :sswitch_c8
    const-string v0, "isEdlEnabled"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_160

    goto/16 :goto_95

    .line 631
    :cond_160
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsEdlEnabled()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 632
    :sswitch_c9
    const-string v0, "getProjectPath"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_161

    goto/16 :goto_95

    .line 633
    :cond_161
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetProjectPath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_ca
    move-object/from16 v1, v47

    .line 634
    const-string v2, "setVideoHoleVisible"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_162

    goto/16 :goto_95

    .line 635
    :cond_162
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    if-eqz v0, :cond_163

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    goto :goto_72

    :cond_163
    const/4 v13, 0x1

    :goto_72
    if-eqz v13, :cond_164

    .line 636
    iget-object v0, v6, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    if-eqz v0, :cond_164

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-eqz v0, :cond_164

    .line 637
    instance-of v1, v0, Landroid/widget/FrameLayout$LayoutParams;

    if-eqz v1, :cond_164

    .line 638
    iget-object v1, v6, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    if-eqz v1, :cond_164

    .line 639
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v2, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(Landroid/widget/FrameLayout$LayoutParams;)V

    .line 640
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 641
    :cond_164
    iget-object v0, v6, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    if-eqz v0, :cond_166

    if-eqz v13, :cond_165

    const/4 v9, 0x0

    goto :goto_73

    :cond_165
    const/16 v9, 0x8

    :goto_73
    invoke-virtual {v0, v9}, Landroid/view/View;->setVisibility(I)V

    :cond_166
    const/4 v1, 0x0

    .line 642
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_cb
    move-object/from16 v2, v34

    move-object/from16 v1, v35

    .line 643
    const-string v3, "projectSurveyEnu"

    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_167

    goto/16 :goto_95

    .line 644
    :cond_167
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 645
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [D

    if-eqz v1, :cond_16a

    .line 646
    invoke-static {v1}, LT3/o;->a0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_168

    goto :goto_74

    :cond_168
    if-nez v0, :cond_169

    goto :goto_74

    .line 647
    :cond_169
    invoke-static {v1, v0}, Lcom/mindcloudgo/go/McgNative;->nativeProjectSurveyEnu(Ljava/lang/String;[D)[D

    move-result-object v0

    invoke-static {v0}, Lx3/f;->w([D)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 648
    :cond_16a
    :goto_74
    const-string v0, "invalid_projection_request"

    const-string v1, "Missing projection request"

    const/4 v2, 0x0

    invoke-virtual {v7, v0, v1, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    .line 649
    :sswitch_cc
    const-string v0, "closeProject"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16b

    goto/16 :goto_95

    .line 650
    :cond_16b
    new-instance v0, Ljava/lang/Thread;

    .line 651
    new-instance v1, LL2/t;

    const/4 v2, 0x1

    invoke-direct {v1, v6, v7, v2}, LL2/t;-><init>(Lcom/mindcloudgo/go/MainActivity;LM2/f;I)V

    .line 652
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 653
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void

    .line 654
    :sswitch_cd
    const-string v0, "getBuildTakeRatio"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16c

    goto/16 :goto_95

    .line 655
    :cond_16c
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetBuildTakeRatio()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 656
    :sswitch_ce
    const-string v0, "clearAllPanoMarks"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16d

    goto/16 :goto_95

    .line 657
    :cond_16d
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearAllPanoMarks()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_cf
    move-object/from16 v1, v48

    .line 658
    const-string v2, "renameVideoMeasurePoint"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_16e

    goto/16 :goto_95

    .line 659
    :cond_16e
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_16f

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_75

    :cond_16f
    const/4 v9, 0x0

    .line 660
    :goto_75
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_170

    goto :goto_76

    :cond_170
    move-object v15, v0

    .line 661
    :goto_76
    invoke-static {v9, v15}, Lcom/mindcloudgo/go/McgNative;->nativeRenameVideoMeasurePoint(ILjava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 662
    :sswitch_d0
    const-string v1, "setCadSlicePosition"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_171

    goto/16 :goto_95

    .line 663
    :cond_171
    const-string v1, "normalized"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_172

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v15

    move-wide v0, v15

    goto :goto_77

    :cond_172
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    :goto_77
    double-to-float v0, v0

    .line 664
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetCadSlicePosition(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 665
    :sswitch_d1
    const-string v0, "getRtkInfo"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_173

    goto/16 :goto_95

    .line 666
    :cond_173
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetRtkInfo()[D

    move-result-object v0

    invoke-static {v0}, Lx3/f;->w([D)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 667
    :sswitch_d2
    const-string v1, "setSearchPaused"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_174

    goto/16 :goto_95

    .line 668
    :cond_174
    const-string v1, "paused"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_175

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_78

    :cond_175
    const/4 v9, 0x0

    .line 669
    :goto_78
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetSearchPaused(I)V

    .line 670
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 671
    :sswitch_d3
    const-string v0, "clearMaxDisplayHeight"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_176

    goto/16 :goto_95

    .line 672
    :cond_176
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeClearMaxDisplayHeight()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 673
    :sswitch_d4
    const-string v1, "setEdlStrength"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_177

    goto/16 :goto_95

    .line 674
    :cond_177
    const-string v1, "strength"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_178

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v22

    :cond_178
    move-wide/from16 v0, v22

    double-to-float v0, v0

    .line 675
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetEdlStrength(F)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 676
    :sswitch_d5
    const-string v0, "disableMeasure"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_179

    goto/16 :goto_95

    .line 677
    :cond_179
    sget-object v0, Lcom/mindcloudgo/go/McgNative;->o:LL2/d0;

    if-eqz v0, :cond_17a

    const/4 v2, 0x0

    .line 678
    invoke-virtual {v0, v2}, LL2/d0;->setMagnifierEnabled(Z)V

    .line 679
    :cond_17a
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDisableMeasure()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_d6
    move-object/from16 v1, v38

    .line 680
    const-string v2, "getVideoMeasureFrameImageSize"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_17b

    goto/16 :goto_95

    .line 681
    :cond_17b
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_17c

    goto :goto_79

    :cond_17c
    move-object v15, v0

    .line 682
    :goto_79
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeGetVideoMeasureFrameImageSize(Ljava/lang/String;)[I

    move-result-object v0

    if-eqz v0, :cond_17d

    .line 683
    invoke-static {v0}, Lx3/f;->y([I)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_17d
    const/4 v1, 0x0

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 684
    :sswitch_d7
    const-string v1, "setForestSliceHeight"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17e

    goto/16 :goto_95

    .line 685
    :cond_17e
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_17f

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_7a

    :cond_17f
    const-wide/16 v4, 0x0

    :goto_7a
    double-to-float v0, v4

    .line 686
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestSliceHeight(F)V

    .line 687
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_d8
    move-object/from16 v6, v28

    move-object/from16 v8, v32

    move-object/from16 v3, v37

    move-object/from16 v2, v44

    move-object/from16 v5, v45

    move-object/from16 v4, v46

    move-object/from16 v1, v48

    .line 688
    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_180

    goto/16 :goto_95

    .line 689
    :cond_180
    :goto_7b
    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 690
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetProjectPath()Ljava/lang/String;

    move-result-object v9

    if-eqz v8, :cond_18d

    .line 691
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_181

    goto/16 :goto_80

    :cond_181
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_182

    goto/16 :goto_80

    .line 692
    :cond_182
    new-instance v10, Ljava/io/File;

    invoke-direct {v10, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    move-result-object v8

    const-string v10, "getAbsoluteFile(...)"

    invoke-static {v8, v10}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, LG3/l;->R(Ljava/io/File;)Ljava/io/File;

    move-result-object v8

    invoke-virtual {v8}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v8

    .line 693
    new-instance v11, Ljava/io/File;

    invoke-direct {v11, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    move-result-object v9

    invoke-static {v9, v10}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v9}, LG3/l;->R(Ljava/io/File;)Ljava/io/File;

    move-result-object v9

    invoke-virtual {v9}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v9

    .line 694
    invoke-static {v8, v9}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_183

    goto/16 :goto_80

    .line 695
    :cond_183
    iget-object v8, v0, Lh3/m;->a:Ljava/lang/String;

    .line 696
    invoke-static {v8, v6}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_184

    const/16 v16, 0x0

    invoke-static/range {v16 .. v16}, Lcom/mindcloudgo/go/McgNative;->nativeReadRtkMark(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_184
    const/16 v16, 0x0

    .line 697
    invoke-static {v8, v2}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_186

    .line 698
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_185

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_7c

    :cond_185
    move/from16 v9, v16

    .line 699
    :goto_7c
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeRemoveRtkMark(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 700
    :cond_186
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_187

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v9

    move/from16 v16, v9

    .line 701
    :cond_187
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_188

    move-object/from16 v17, v15

    goto :goto_7d

    :cond_188
    move-object/from16 v17, v1

    .line 702
    :goto_7d
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_189

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    move-wide/from16 v18, v1

    goto :goto_7e

    :cond_189
    move-wide/from16 v18, v42

    .line 703
    :goto_7e
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_18a

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    move-wide/from16 v20, v1

    goto :goto_7f

    :cond_18a
    move-wide/from16 v20, v42

    .line 704
    :goto_7f
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_18b

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v42

    :cond_18b
    move-wide/from16 v22, v42

    .line 705
    const-string v1, "json"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_18c

    const-string v0, "{}"

    :cond_18c
    move-object/from16 v24, v0

    .line 706
    invoke-static/range {v16 .. v24}, Lcom/mindcloudgo/go/McgNative;->nativeWriteRtkMark(ILjava/lang/String;DDDLjava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 707
    :cond_18d
    :goto_80
    const-string v0, "RTK_PROJECT"

    const-string v1, "RTK project changed"

    const/4 v2, 0x0

    invoke-virtual {v7, v0, v1, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    .line 708
    :sswitch_d9
    const-string v1, "setPlaybackSmoothWindow"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18e

    goto/16 :goto_95

    .line 709
    :cond_18e
    const-string v1, "windowSize"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_18f

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_81

    :cond_18f
    const/4 v0, 0x5

    .line 710
    :goto_81
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetPlaybackSmoothWindow(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 711
    :sswitch_da
    const-string v0, "disableClipBox"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_190

    goto/16 :goto_95

    .line 712
    :cond_190
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeDisableClipBox()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 713
    :sswitch_db
    const-string v0, "isForestMarkVisible"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_191

    goto/16 :goto_95

    .line 714
    :cond_191
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeIsForestMarkVisible()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 715
    :sswitch_dc
    const-string v1, "setVideoMeshOverlayDimAlpha"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_192

    goto/16 :goto_95

    .line 716
    :cond_192
    const-string v1, "dimAlpha"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_193

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v15

    move-wide v0, v15

    goto :goto_82

    :cond_193
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    :goto_82
    double-to-float v0, v0

    .line 717
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVideoMeshOverlayDimAlpha(F)V

    const/4 v1, 0x0

    .line 718
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 719
    :sswitch_dd
    const-string v0, "getDyDOMOverlayGeneratedCount"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_194

    goto/16 :goto_95

    .line 720
    :cond_194
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetDyDOMOverlayGeneratedCount()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_de
    move-object/from16 v2, v31

    move-object/from16 v3, v37

    move-object/from16 v5, v45

    move-object/from16 v4, v46

    move-object/from16 v1, v48

    const/16 v16, 0x0

    .line 721
    const-string v6, "addPanoSubMark"

    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_195

    goto/16 :goto_95

    .line 722
    :cond_195
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_196

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v9

    move/from16 v20, v9

    goto :goto_83

    :cond_196
    move/from16 v20, v16

    .line 723
    :goto_83
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_197

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v8

    move-wide/from16 v21, v8

    goto :goto_84

    :cond_197
    const-wide/16 v21, 0x0

    .line 724
    :goto_84
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_198

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    move-wide/from16 v23, v4

    goto :goto_85

    :cond_198
    const-wide/16 v23, 0x0

    .line 725
    :goto_85
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_199

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    move-wide/from16 v25, v2

    goto :goto_86

    :cond_199
    const-wide/16 v25, 0x0

    .line 726
    :goto_86
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v27, v1

    check-cast v27, Ljava/lang/String;

    .line 727
    const-string v1, "pixelU"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_19a

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    goto :goto_87

    :cond_19a
    const-wide/16 v1, 0x0

    :goto_87
    double-to-float v1, v1

    .line 728
    const-string v2, "pixelV"

    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_19b

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_88

    :cond_19b
    const-wide/16 v4, 0x0

    :goto_88
    double-to-float v0, v4

    move/from16 v29, v0

    move/from16 v28, v1

    .line 729
    invoke-static/range {v20 .. v29}, Lcom/mindcloudgo/go/McgNative;->nativeAddPanoSubMark(IDDDLjava/lang/String;FF)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_df
    const/16 v16, 0x0

    .line 730
    const-string v1, "locatePanoMark"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19c

    goto/16 :goto_95

    .line 731
    :cond_19c
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_19d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_89

    :cond_19d
    move/from16 v9, v16

    .line 732
    :goto_89
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeLocatePanoMark(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_e0
    move-object/from16 v3, v37

    move-object/from16 v5, v45

    move-object/from16 v4, v46

    move-object/from16 v1, v48

    const/16 v16, 0x0

    .line 733
    const-string v2, "addForestMark"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_19e

    goto/16 :goto_95

    .line 734
    :cond_19e
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_19f

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v8

    move-wide/from16 v20, v8

    goto :goto_8a

    :cond_19f
    const-wide/16 v20, 0x0

    .line 735
    :goto_8a
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_1a0

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    move-wide/from16 v22, v4

    goto :goto_8b

    :cond_1a0
    const-wide/16 v22, 0x0

    .line 736
    :goto_8b
    invoke-virtual {v0, v3}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_1a1

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    move-wide/from16 v24, v4

    goto :goto_8c

    :cond_1a1
    const-wide/16 v24, 0x0

    .line 737
    :goto_8c
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v26, v1

    check-cast v26, Ljava/lang/String;

    .line 738
    const-string v1, "keep"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_1a2

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    move/from16 v27, v9

    goto :goto_8d

    :cond_1a2
    move/from16 v27, v16

    .line 739
    :goto_8d
    invoke-static/range {v20 .. v27}, Lcom/mindcloudgo/go/McgNative;->nativeAddForestMark(DDDLjava/lang/String;I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_e1
    const/16 v16, 0x0

    .line 740
    const-string v1, "setPanoMarkAlwaysOnTop"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a3

    goto/16 :goto_95

    .line 741
    :cond_1a3
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_1a4

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_8e

    :cond_1a4
    move/from16 v9, v16

    .line 742
    :goto_8e
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetPanoMarkAlwaysOnTop(I)V

    .line 743
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 744
    :sswitch_e2
    const-string v0, "getVideoMeasureFrameList"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a5

    goto/16 :goto_95

    .line 745
    :cond_1a5
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetVideoMeasureFrameList()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_e3
    move-object/from16 v1, v51

    .line 746
    const-string v2, "loadTestConfig"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1a6

    goto/16 :goto_95

    .line 747
    :cond_1a6
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_1a7

    goto :goto_8f

    :cond_1a7
    move-object v15, v0

    .line 748
    :goto_8f
    invoke-static {v15}, Lcom/mindcloudgo/go/McgNative;->nativeLoadTestConfig(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_e4
    const/16 v16, 0x0

    .line 749
    const-string v1, "setRamOctreeMaxCount"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a8

    goto/16 :goto_95

    .line 750
    :cond_1a8
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_1a9

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_90

    :cond_1a9
    move/from16 v9, v16

    .line 751
    :goto_90
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetRamOctreeMaxCount(I)V

    .line 752
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 753
    :sswitch_e5
    const-string v0, "getCloudZRange"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1aa

    goto/16 :goto_95

    .line 754
    :cond_1aa
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetCloudZRange()[F

    move-result-object v0

    if-eqz v0, :cond_1ab

    .line 755
    invoke-static {v0}, Lx3/f;->x([F)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :cond_1ab
    const/4 v1, 0x0

    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    :sswitch_e6
    move-object/from16 v1, v52

    const/16 v16, 0x0

    .line 756
    const-string v2, "setClipBoxEditMode"

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1ac

    goto/16 :goto_95

    .line 757
    :cond_1ac
    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_1ad

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_91

    :cond_1ad
    move/from16 v9, v16

    .line 758
    :goto_91
    invoke-static {v9}, Lcom/mindcloudgo/go/McgNative;->nativeSetClipBoxEditMode(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 759
    :sswitch_e7
    const-string v1, "setVideoMeshOverlayWireframe"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1ae

    goto/16 :goto_95

    .line 760
    :cond_1ae
    const-string v1, "wireframe"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    .line 761
    invoke-static {v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetVideoMeshOverlayWireframe(I)V

    const/4 v1, 0x0

    .line 762
    invoke-virtual {v7, v1}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 763
    :sswitch_e8
    const-string v0, "getPlaybackState"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1af

    goto/16 :goto_95

    .line 764
    :cond_1af
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPlaybackState()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 765
    :sswitch_e9
    const-string v0, "getPlaybackSpeed"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b0

    goto/16 :goto_95

    .line 766
    :cond_1b0
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetPlaybackSpeed()F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 767
    :sswitch_ea
    const-string v1, "setForestRulerAndGridColor"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b1

    goto/16 :goto_95

    .line 768
    :cond_1b1
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_1b2

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_92

    :cond_1b2
    const-wide/16 v3, 0x0

    :goto_92
    double-to-float v1, v3

    .line 769
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    if-eqz v2, :cond_1b3

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_93

    :cond_1b3
    const-wide/16 v2, 0x0

    :goto_93
    double-to-float v2, v2

    .line 770
    invoke-virtual {v0, v12}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    if-eqz v3, :cond_1b4

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_94

    :cond_1b4
    const-wide/16 v4, 0x0

    :goto_94
    double-to-float v3, v4

    .line 771
    invoke-virtual {v0, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    if-eqz v0, :cond_1b5

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v49

    :cond_1b5
    move-wide/from16 v4, v49

    double-to-float v0, v4

    .line 772
    invoke-static {v1, v2, v3, v0}, Lcom/mindcloudgo/go/McgNative;->nativeSetForestRulerAndGridColor(FFFF)V

    .line 773
    invoke-virtual {v7, v10}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 774
    :sswitch_eb
    const-string v0, "enterForestAnnotation"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b6

    goto :goto_95

    .line 775
    :cond_1b6
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeEnterForestAnnotation()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 776
    :sswitch_ec
    const-string v0, "getForestMarkList"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b7

    goto :goto_95

    .line 777
    :cond_1b7
    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetForestMarkList()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 778
    :sswitch_ed
    const-string v0, "getCalibFilePath"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b8

    goto :goto_95

    .line 779
    :cond_1b8
    iget-boolean v0, v6, Lcom/mindcloudgo/go/MainActivity;->p:Z

    if-eqz v0, :cond_1b9

    invoke-static {}, Lcom/mindcloudgo/go/McgNative;->nativeGetCalibFilePath()Ljava/lang/String;

    move-result-object v15

    :cond_1b9
    invoke-virtual {v7, v15}, LM2/f;->c(Ljava/lang/Object;)V

    return-void

    .line 780
    :cond_1ba
    :goto_95
    invoke-virtual {v7}, LM2/f;->a()V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x7ed6b56e -> :sswitch_ed
        -0x7e5c62c2 -> :sswitch_ec
        -0x7caa81dc -> :sswitch_eb
        -0x7aafbda3 -> :sswitch_ea
        -0x7a1370ca -> :sswitch_e9
        -0x7a11ac80 -> :sswitch_e8
        -0x7941b382 -> :sswitch_e7
        -0x77afd47a -> :sswitch_e6
        -0x76f2a5be -> :sswitch_e5
        -0x75d1b0e7 -> :sswitch_e4
        -0x75c24806 -> :sswitch_e3
        -0x756a372e -> :sswitch_e2
        -0x7411687a -> :sswitch_e1
        -0x73ff3ff5 -> :sswitch_e0
        -0x736d292f -> :sswitch_df
        -0x7337e606 -> :sswitch_de
        -0x72bab947 -> :sswitch_dd
        -0x718bdd80 -> :sswitch_dc
        -0x70135b82 -> :sswitch_db
        -0x6ecf3fad -> :sswitch_da
        -0x6ea07785 -> :sswitch_d9
        -0x6e0dd836 -> :sswitch_d8
        -0x6cfc9f46 -> :sswitch_d7
        -0x6bd03fb8 -> :sswitch_d6
        -0x6a317aaa -> :sswitch_d5
        -0x695b06b4 -> :sswitch_d4
        -0x684c560e -> :sswitch_d3
        -0x67c16588 -> :sswitch_d2
        -0x67b38d7f -> :sswitch_d1
        -0x64ee78c9 -> :sswitch_d0
        -0x647760b1 -> :sswitch_cf
        -0x63c93ec0 -> :sswitch_ce
        -0x638a9614 -> :sswitch_cd
        -0x629c21ff -> :sswitch_cc
        -0x627ccbe7 -> :sswitch_cb
        -0x61aabf67 -> :sswitch_ca
        -0x5e30ca58 -> :sswitch_c9
        -0x5c98f462 -> :sswitch_c8
        -0x5ad6d807 -> :sswitch_c7
        -0x59d12475 -> :sswitch_c6
        -0x58c2957c -> :sswitch_c5
        -0x5813562f -> :sswitch_c4
        -0x553a1217 -> :sswitch_c3
        -0x534ade83 -> :sswitch_c2
        -0x5167bd5b -> :sswitch_c1
        -0x504c3161 -> :sswitch_c0
        -0x4ebb53a1 -> :sswitch_bf
        -0x4c9f107e -> :sswitch_be
        -0x4a77c269 -> :sswitch_bd
        -0x499483a9 -> :sswitch_bc
        -0x4892abba -> :sswitch_bb
        -0x4866406f -> :sswitch_ba
        -0x482d4492 -> :sswitch_b9
        -0x4767314a -> :sswitch_b8
        -0x46fe6c91 -> :sswitch_b7
        -0x451cddc3 -> :sswitch_b6
        -0x438aa430 -> :sswitch_b5
        -0x43892854 -> :sswitch_b4
        -0x4249f9e0 -> :sswitch_b3
        -0x42295396 -> :sswitch_b2
        -0x400f940b -> :sswitch_b1
        -0x3d804550 -> :sswitch_b0
        -0x3ce1b4a2 -> :sswitch_af
        -0x3a9e780a -> :sswitch_ae
        -0x3a65d773 -> :sswitch_ad
        -0x39da2e3b -> :sswitch_ac
        -0x39055e13 -> :sswitch_ab
        -0x38a7548b -> :sswitch_aa
        -0x38a1bd66 -> :sswitch_a9
        -0x3838aaa6 -> :sswitch_a8
        -0x377dffd2 -> :sswitch_a7
        -0x36b74cb5 -> :sswitch_a6
        -0x360fcacb -> :sswitch_a5
        -0x35fd9af5 -> :sswitch_a4
        -0x35247585 -> :sswitch_a3
        -0x2f7e5ff7 -> :sswitch_a2
        -0x2e0d4cf3 -> :sswitch_a1
        -0x2cf035e6 -> :sswitch_a0
        -0x2c84d779 -> :sswitch_9f
        -0x2c5e00c0 -> :sswitch_9e
        -0x297f8b57 -> :sswitch_9d
        -0x286d0061 -> :sswitch_9c
        -0x2691fa8e -> :sswitch_9b
        -0x26838253 -> :sswitch_9a
        -0x2632cb52 -> :sswitch_99
        -0x25fff319 -> :sswitch_98
        -0x235d90f7 -> :sswitch_97
        -0x2330a7fc -> :sswitch_96
        -0x2304adf4 -> :sswitch_95
        -0x200695ca -> :sswitch_94
        -0x200673cf -> :sswitch_93
        -0x1f9121c9 -> :sswitch_92
        -0x1f5391fd -> :sswitch_91
        -0x1f438a30 -> :sswitch_90
        -0x1ea44912 -> :sswitch_8f
        -0x1e2b0a91 -> :sswitch_8e
        -0x1bed41d0 -> :sswitch_8d
        -0x1b6cc956 -> :sswitch_8c
        -0x1af6e5d5 -> :sswitch_8b
        -0x1842996d -> :sswitch_8a
        -0x171df3ba -> :sswitch_89
        -0x171137c4 -> :sswitch_88
        -0x149e9c08 -> :sswitch_87
        -0x147cdb90 -> :sswitch_86
        -0x143d1d2a -> :sswitch_85
        -0x14055bbb -> :sswitch_84
        -0xd393ee9 -> :sswitch_83
        -0xcebf8e8 -> :sswitch_82
        -0xccd19f9 -> :sswitch_81
        -0xb08e417 -> :sswitch_80
        -0x9ce96bb -> :sswitch_7f
        -0x7e1b133 -> :sswitch_7e
        -0x6aa776f -> :sswitch_7d
        -0x657a714 -> :sswitch_7c
        -0x2ec022e -> :sswitch_7b
        -0xa88e9d -> :sswitch_7a
        -0x9f9b57 -> :sswitch_79
        0x20a31 -> :sswitch_78
        0x5cf40 -> :sswitch_77
        0x3f85d8 -> :sswitch_76
        0x7810b3 -> :sswitch_75
        0x1530ac5 -> :sswitch_74
        0x423ce40 -> :sswitch_73
        0x4c0cf43 -> :sswitch_72
        0x5a38120 -> :sswitch_71
        0x645ff25 -> :sswitch_70
        0x7f182ba -> :sswitch_6f
        0xb52c8c0 -> :sswitch_6e
        0xbbdbff5 -> :sswitch_6d
        0xf23adc0 -> :sswitch_6c
        0xfe4940c -> :sswitch_6b
        0x109ff032 -> :sswitch_6a
        0x11ab5b1c -> :sswitch_69
        0x14106ed8 -> :sswitch_68
        0x14716d7c -> :sswitch_67
        0x1566f04c -> :sswitch_66
        0x170c596f -> :sswitch_65
        0x17d63938 -> :sswitch_64
        0x18c2f5aa -> :sswitch_63
        0x1953a265 -> :sswitch_62
        0x1a2db574 -> :sswitch_61
        0x1bd32551 -> :sswitch_60
        0x1e7199cc -> :sswitch_5f
        0x1e73476f -> :sswitch_5e
        0x1f863c3a -> :sswitch_5d
        0x1f9d589c -> :sswitch_5c
        0x23b734ff -> :sswitch_5b
        0x2488b10e -> :sswitch_5a
        0x2550cb26 -> :sswitch_59
        0x25df2d50 -> :sswitch_58
        0x25e98568 -> :sswitch_57
        0x270b18de -> :sswitch_56
        0x272b6d14 -> :sswitch_55
        0x2741c1e2 -> :sswitch_54
        0x27cc2d35 -> :sswitch_53
        0x280cbbc9 -> :sswitch_52
        0x28a51544 -> :sswitch_51
        0x2921cc5c -> :sswitch_50
        0x2a13203d -> :sswitch_4f
        0x2b884c46 -> :sswitch_4e
        0x2e2cf698 -> :sswitch_4d
        0x2f602b89 -> :sswitch_4c
        0x2f719875 -> :sswitch_4b
        0x2f8507a3 -> :sswitch_4a
        0x2fe4f2e8 -> :sswitch_49
        0x3119c89f -> :sswitch_48
        0x329d35f3 -> :sswitch_47
        0x33ea9746 -> :sswitch_46
        0x34c9ce5c -> :sswitch_45
        0x3569ec4f -> :sswitch_44
        0x36824651 -> :sswitch_43
        0x38b478ea -> :sswitch_42
        0x398e2f5b -> :sswitch_41
        0x39b7e117 -> :sswitch_40
        0x3a439b01 -> :sswitch_3f
        0x3a7f128f -> :sswitch_3e
        0x3ae4cce1 -> :sswitch_3d
        0x3b2dfde4 -> :sswitch_3c
        0x3b5f78d7 -> :sswitch_3b
        0x3c4d4ca5 -> :sswitch_3a
        0x3c59cd19 -> :sswitch_39
        0x3de0d5e5 -> :sswitch_38
        0x3e6114d6 -> :sswitch_37
        0x3fb74eb3 -> :sswitch_36
        0x48dd66db -> :sswitch_35
        0x4928caa5 -> :sswitch_34
        0x499a8e4f -> :sswitch_33
        0x4afaa2d9 -> :sswitch_32
        0x4b1d02fd -> :sswitch_31
        0x4bc7acb3 -> :sswitch_30
        0x4be4a52b -> :sswitch_2f
        0x4c0461d6 -> :sswitch_2e
        0x4f3650fb -> :sswitch_2d
        0x5051fa6d -> :sswitch_2c
        0x5090e46a -> :sswitch_2b
        0x5132263a -> :sswitch_2a
        0x514adc5d -> :sswitch_29
        0x51799212 -> :sswitch_28
        0x52b5721c -> :sswitch_27
        0x532f7b82 -> :sswitch_26
        0x535d2ea8 -> :sswitch_25
        0x55562124 -> :sswitch_24
        0x5591e546 -> :sswitch_23
        0x58bc9b0e -> :sswitch_22
        0x59f69e68 -> :sswitch_21
        0x5c0c2877 -> :sswitch_20
        0x5c8d0a02 -> :sswitch_1f
        0x5cadd2fb -> :sswitch_1e
        0x5ee4afa6 -> :sswitch_1d
        0x607a7109 -> :sswitch_1c
        0x61b4de23 -> :sswitch_1b
        0x638e3a5b -> :sswitch_1a
        0x63e87608 -> :sswitch_19
        0x646bd1f8 -> :sswitch_18
        0x6773f190 -> :sswitch_17
        0x67f06213 -> :sswitch_16
        0x689dc1be -> :sswitch_15
        0x68db89b6 -> :sswitch_14
        0x68f5c880 -> :sswitch_13
        0x6a1c54c4 -> :sswitch_12
        0x6aa6cde7 -> :sswitch_11
        0x6b12c968 -> :sswitch_10
        0x6b5ad7a6 -> :sswitch_f
        0x6df2979e -> :sswitch_e
        0x73776e7d -> :sswitch_d
        0x742757a8 -> :sswitch_c
        0x74bfd103 -> :sswitch_b
        0x74c6d2c9 -> :sswitch_a
        0x75e54324 -> :sswitch_9
        0x7609a958 -> :sswitch_8
        0x77957c9d -> :sswitch_7
        0x78a18c94 -> :sswitch_6
        0x7aa76e5b -> :sswitch_5
        0x7ab38e11 -> :sswitch_4
        0x7bb4fa3f -> :sswitch_3
        0x7cb2d1e5 -> :sswitch_2
        0x7d14c513 -> :sswitch_1
        0x7d17f476 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final n(Lh3/m;Ljava/lang/String;)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0

    .line 14
    :cond_0
    const-wide/high16 p0, 0x7ff8000000000000L    # Double.NaN

    .line 15
    .line 16
    return-wide p0
.end method

.method public static final onBenchmarkEventFromNative(IIJFJLjava/lang/String;)V
    .locals 9
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    move v1, p0

    move v2, p1

    move-wide v3, p2

    move v5, p4

    move-wide v6, p5

    move-object/from16 v8, p7

    invoke-virtual/range {v0 .. v8}, Lcom/mindcloudgo/go/MainActivity$Companion;->onBenchmarkEventFromNative(IIJFJLjava/lang/String;)V

    return-void
.end method

.method public static final onCadProgressFromNative(ILjava/lang/String;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/mindcloudgo/go/MainActivity$Companion;->onCadProgressFromNative(ILjava/lang/String;)V

    return-void
.end method

.method public static final onConnectStateFromNative(IILjava/lang/String;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1, p2}, Lcom/mindcloudgo/go/MainActivity$Companion;->onConnectStateFromNative(IILjava/lang/String;)V

    return-void
.end method

.method public static final onCropProgressFromNative(IILjava/lang/String;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1, p2}, Lcom/mindcloudgo/go/MainActivity$Companion;->onCropProgressFromNative(IILjava/lang/String;)V

    return-void
.end method

.method public static final onForestMarkEventFromNative(ILjava/lang/String;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/mindcloudgo/go/MainActivity$Companion;->onForestMarkEventFromNative(ILjava/lang/String;)V

    return-void
.end method

.method public static final onForestMarkPickFromNative(DDD)V
    .locals 7
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    move-wide v1, p0

    move-wide v3, p2

    move-wide v5, p4

    invoke-virtual/range {v0 .. v6}, Lcom/mindcloudgo/go/MainActivity$Companion;->onForestMarkPickFromNative(DDD)V

    return-void
.end method

.method public static final onPanoMarkEventFromNative(ILjava/lang/String;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/mindcloudgo/go/MainActivity$Companion;->onPanoMarkEventFromNative(ILjava/lang/String;)V

    return-void
.end method

.method public static final onPanoMarkPickFromNative(I)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0}, Lcom/mindcloudgo/go/MainActivity$Companion;->onPanoMarkPickFromNative(I)V

    return-void
.end method

.method public static final onPanoPickResultFromNative(IDDD)V
    .locals 8
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    move v1, p0

    move-wide v2, p1

    move-wide v4, p3

    move-wide v6, p5

    invoke-virtual/range {v0 .. v7}, Lcom/mindcloudgo/go/MainActivity$Companion;->onPanoPickResultFromNative(IDDD)V

    return-void
.end method

.method public static final onPanoPickStateFromNative(II)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/mindcloudgo/go/MainActivity$Companion;->onPanoPickStateFromNative(II)V

    return-void
.end method

.method public static final onPanoSubMarkPickFromNative(II)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/mindcloudgo/go/MainActivity$Companion;->onPanoSubMarkPickFromNative(II)V

    return-void
.end method

.method public static final onPlaybackEventFromNative(IFLjava/lang/String;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1, p2}, Lcom/mindcloudgo/go/MainActivity$Companion;->onPlaybackEventFromNative(IFLjava/lang/String;)V

    return-void
.end method

.method public static final onProjectExportProgressFromNative(ILjava/lang/String;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/mindcloudgo/go/MainActivity$Companion;->onProjectExportProgressFromNative(ILjava/lang/String;)V

    return-void
.end method

.method public static final onProjectProgressFromNative(I)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0}, Lcom/mindcloudgo/go/MainActivity$Companion;->onProjectProgressFromNative(I)V

    return-void
.end method

.method public static final onVideoMeasureModeEventFromNative(IIILjava/lang/String;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    sget-object v0, Lcom/mindcloudgo/go/MainActivity;->n0:Lcom/mindcloudgo/go/MainActivity$Companion;

    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/mindcloudgo/go/MainActivity$Companion;->onVideoMeasureModeEventFromNative(IIILjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final declared-synchronized l(LL2/X;LJ3/a;)Ljava/lang/Integer;
    .locals 5

    .line 1
    const-string v0, "Started id="

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/mindcloudgo/go/MainActivity;->R:LL2/X;

    .line 5
    .line 6
    invoke-static {v1, p1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-object v2

    .line 15
    :cond_0
    :try_start_1
    invoke-interface {p2}, LJ3/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p2

    .line 26
    :try_start_2
    invoke-static {p2}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    :goto_0
    invoke-static {p2}, Lw3/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    const-string v3, "UploadNetworkBinding"

    .line 37
    .line 38
    const-string v4, "Unable to apply temporary binding"

    .line 39
    .line 40
    invoke-static {v3, v4, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_1
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    :goto_1
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    instance-of v3, p2, Lw3/d;

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    move-object p2, v1

    .line 53
    :cond_2
    check-cast p2, Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-eqz p2, :cond_3

    .line 60
    .line 61
    const-string p2, "UploadNetworkBinding"

    .line 62
    .line 63
    iget v1, p1, LL2/X;->a:I

    .line 64
    .line 65
    iget-object v2, p1, LL2/X;->b:Landroid/net/Network;

    .line 66
    .line 67
    new-instance v3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v0, ", previous="

    .line 76
    .line 77
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {p2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    iget p1, p1, LL2/X;->a:I

    .line 91
    .line 92
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 96
    monitor-exit p0

    .line 97
    return-object p1

    .line 98
    :cond_3
    :try_start_3
    iput-object v2, p0, Lcom/mindcloudgo/go/MainActivity;->R:LL2/X;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 99
    .line 100
    monitor-exit p0

    .line 101
    return-object v2

    .line 102
    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 103
    throw p1
.end method

.method public final o(Lh3/m;)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "ownerId"

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    if-eqz v2, :cond_18

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    iget-wide v4, v1, Lcom/mindcloudgo/go/MainActivity;->k0:J

    .line 20
    .line 21
    cmp-long v2, v2, v4

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    goto/16 :goto_c

    .line 26
    .line 27
    :cond_0
    const-string v2, "action"

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v2, 0x2

    .line 43
    :goto_0
    const-string v4, "changedPointerId"

    .line 44
    .line 45
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Ljava/lang/Integer;

    .line 50
    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const/4 v4, -0x1

    .line 59
    :goto_1
    const-string v5, "pointerCount"

    .line 60
    .line 61
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Ljava/lang/Integer;

    .line 66
    .line 67
    if-eqz v5, :cond_3

    .line 68
    .line 69
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    move v12, v5

    .line 74
    goto :goto_2

    .line 75
    :cond_3
    const/4 v12, 0x0

    .line 76
    :goto_2
    if-gtz v12, :cond_4

    .line 77
    .line 78
    goto/16 :goto_c

    .line 79
    .line 80
    :cond_4
    const-string v5, "ids"

    .line 81
    .line 82
    invoke-virtual {v0, v5}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    check-cast v5, Ljava/util/List;

    .line 87
    .line 88
    if-nez v5, :cond_5

    .line 89
    .line 90
    goto/16 :goto_c

    .line 91
    .line 92
    :cond_5
    const-string v7, "xs"

    .line 93
    .line 94
    invoke-virtual {v0, v7}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    check-cast v7, Ljava/util/List;

    .line 99
    .line 100
    if-nez v7, :cond_6

    .line 101
    .line 102
    goto/16 :goto_c

    .line 103
    .line 104
    :cond_6
    const-string v8, "ys"

    .line 105
    .line 106
    invoke-virtual {v0, v8}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Ljava/util/List;

    .line 111
    .line 112
    if-nez v0, :cond_7

    .line 113
    .line 114
    goto/16 :goto_c

    .line 115
    .line 116
    :cond_7
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-lt v8, v12, :cond_18

    .line 121
    .line 122
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    if-lt v8, v12, :cond_18

    .line 127
    .line 128
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    if-ge v8, v12, :cond_8

    .line 133
    .line 134
    goto/16 :goto_c

    .line 135
    .line 136
    :cond_8
    iget-object v8, v1, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 137
    .line 138
    if-eqz v8, :cond_9

    .line 139
    .line 140
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    if-nez v8, :cond_9

    .line 145
    .line 146
    iget-object v8, v1, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_9
    iget-object v8, v1, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 150
    .line 151
    :goto_3
    if-eqz v8, :cond_18

    .line 152
    .line 153
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 154
    .line 155
    .line 156
    move-result v9

    .line 157
    if-eqz v9, :cond_a

    .line 158
    .line 159
    goto/16 :goto_c

    .line 160
    .line 161
    :cond_a
    new-array v13, v12, [Landroid/view/MotionEvent$PointerProperties;

    .line 162
    .line 163
    new-array v14, v12, [Landroid/view/MotionEvent$PointerCoords;

    .line 164
    .line 165
    const/4 v9, 0x0

    .line 166
    :goto_4
    const/4 v10, 0x1

    .line 167
    if-ge v9, v12, :cond_b

    .line 168
    .line 169
    new-instance v11, Landroid/view/MotionEvent$PointerProperties;

    .line 170
    .line 171
    invoke-direct {v11}, Landroid/view/MotionEvent$PointerProperties;-><init>()V

    .line 172
    .line 173
    .line 174
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v15

    .line 178
    check-cast v15, Ljava/lang/Number;

    .line 179
    .line 180
    invoke-virtual {v15}, Ljava/lang/Number;->intValue()I

    .line 181
    .line 182
    .line 183
    move-result v15

    .line 184
    iput v15, v11, Landroid/view/MotionEvent$PointerProperties;->id:I

    .line 185
    .line 186
    iput v10, v11, Landroid/view/MotionEvent$PointerProperties;->toolType:I

    .line 187
    .line 188
    aput-object v11, v13, v9

    .line 189
    .line 190
    new-instance v10, Landroid/view/MotionEvent$PointerCoords;

    .line 191
    .line 192
    invoke-direct {v10}, Landroid/view/MotionEvent$PointerCoords;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v11

    .line 199
    check-cast v11, Ljava/lang/Number;

    .line 200
    .line 201
    move-object/from16 v16, v7

    .line 202
    .line 203
    invoke-virtual {v11}, Ljava/lang/Number;->doubleValue()D

    .line 204
    .line 205
    .line 206
    move-result-wide v6

    .line 207
    double-to-float v6, v6

    .line 208
    iput v6, v10, Landroid/view/MotionEvent$PointerCoords;->x:F

    .line 209
    .line 210
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v6

    .line 214
    check-cast v6, Ljava/lang/Number;

    .line 215
    .line 216
    invoke-virtual {v6}, Ljava/lang/Number;->doubleValue()D

    .line 217
    .line 218
    .line 219
    move-result-wide v6

    .line 220
    double-to-float v6, v6

    .line 221
    iput v6, v10, Landroid/view/MotionEvent$PointerCoords;->y:F

    .line 222
    .line 223
    const/high16 v6, 0x3f800000    # 1.0f

    .line 224
    .line 225
    iput v6, v10, Landroid/view/MotionEvent$PointerCoords;->pressure:F

    .line 226
    .line 227
    iput v6, v10, Landroid/view/MotionEvent$PointerCoords;->size:F

    .line 228
    .line 229
    aput-object v10, v14, v9

    .line 230
    .line 231
    add-int/lit8 v9, v9, 0x1

    .line 232
    .line 233
    move-object/from16 v7, v16

    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_b
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 237
    .line 238
    .line 239
    move-result-wide v6

    .line 240
    move v9, v4

    .line 241
    const-wide/16 v23, 0x0

    .line 242
    .line 243
    if-eqz v2, :cond_c

    .line 244
    .line 245
    iget-wide v3, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 246
    .line 247
    cmp-long v3, v3, v23

    .line 248
    .line 249
    if-nez v3, :cond_d

    .line 250
    .line 251
    :cond_c
    iput-wide v6, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 252
    .line 253
    :cond_d
    const/4 v3, 0x6

    .line 254
    const/4 v4, 0x5

    .line 255
    if-eq v2, v4, :cond_e

    .line 256
    .line 257
    if-eq v2, v3, :cond_e

    .line 258
    .line 259
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 260
    .line 261
    .line 262
    move-result-object v9

    .line 263
    invoke-interface {v5, v9}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 264
    .line 265
    .line 266
    move-result v5

    .line 267
    if-gez v5, :cond_f

    .line 268
    .line 269
    const/4 v5, 0x0

    .line 270
    goto :goto_5

    .line 271
    :cond_e
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 272
    .line 273
    .line 274
    move-result-object v9

    .line 275
    invoke-interface {v5, v9}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    if-gez v5, :cond_f

    .line 280
    .line 281
    goto/16 :goto_c

    .line 282
    .line 283
    :cond_f
    :goto_5
    const/4 v9, 0x3

    .line 284
    if-eqz v2, :cond_15

    .line 285
    .line 286
    if-eq v2, v10, :cond_14

    .line 287
    .line 288
    const/4 v0, 0x2

    .line 289
    if-eq v2, v0, :cond_10

    .line 290
    .line 291
    if-eq v2, v9, :cond_13

    .line 292
    .line 293
    if-eq v2, v4, :cond_12

    .line 294
    .line 295
    if-eq v2, v3, :cond_11

    .line 296
    .line 297
    :cond_10
    move v11, v0

    .line 298
    :goto_6
    move-object v0, v8

    .line 299
    move v3, v9

    .line 300
    :goto_7
    move v4, v10

    .line 301
    :goto_8
    move-wide v9, v6

    .line 302
    goto :goto_a

    .line 303
    :cond_11
    shl-int/lit8 v0, v5, 0x8

    .line 304
    .line 305
    or-int/2addr v3, v0

    .line 306
    :goto_9
    move v11, v3

    .line 307
    goto :goto_6

    .line 308
    :cond_12
    shl-int/lit8 v0, v5, 0x8

    .line 309
    .line 310
    or-int/lit8 v3, v0, 0x5

    .line 311
    .line 312
    goto :goto_9

    .line 313
    :cond_13
    move-object v0, v8

    .line 314
    move v3, v9

    .line 315
    move v11, v3

    .line 316
    goto :goto_7

    .line 317
    :cond_14
    move-object v0, v8

    .line 318
    move v3, v9

    .line 319
    move v4, v10

    .line 320
    move v11, v4

    .line 321
    goto :goto_8

    .line 322
    :cond_15
    move-object v0, v8

    .line 323
    move v3, v9

    .line 324
    move v4, v10

    .line 325
    const/4 v11, 0x0

    .line 326
    goto :goto_8

    .line 327
    :goto_a
    iget-wide v7, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 328
    .line 329
    const/16 v21, 0x1002

    .line 330
    .line 331
    const/16 v22, 0x0

    .line 332
    .line 333
    const/4 v15, 0x0

    .line 334
    const/16 v16, 0x0

    .line 335
    .line 336
    const/high16 v17, 0x3f800000    # 1.0f

    .line 337
    .line 338
    const/high16 v18, 0x3f800000    # 1.0f

    .line 339
    .line 340
    const/16 v19, 0x0

    .line 341
    .line 342
    const/16 v20, 0x0

    .line 343
    .line 344
    invoke-static/range {v7 .. v22}, Landroid/view/MotionEvent;->obtain(JJII[Landroid/view/MotionEvent$PointerProperties;[Landroid/view/MotionEvent$PointerCoords;IIFFIIII)Landroid/view/MotionEvent;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    :try_start_0
    invoke-virtual {v0, v5}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 349
    .line 350
    .line 351
    invoke-virtual {v5}, Landroid/view/MotionEvent;->recycle()V

    .line 352
    .line 353
    .line 354
    if-eq v2, v4, :cond_16

    .line 355
    .line 356
    if-eq v2, v3, :cond_16

    .line 357
    .line 358
    goto :goto_c

    .line 359
    :cond_16
    move-wide/from16 v6, v23

    .line 360
    .line 361
    iput-wide v6, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 362
    .line 363
    return-void

    .line 364
    :catchall_0
    move-exception v0

    .line 365
    move-wide/from16 v6, v23

    .line 366
    .line 367
    invoke-virtual {v5}, Landroid/view/MotionEvent;->recycle()V

    .line 368
    .line 369
    .line 370
    if-eq v2, v4, :cond_17

    .line 371
    .line 372
    if-eq v2, v3, :cond_17

    .line 373
    .line 374
    goto :goto_b

    .line 375
    :cond_17
    iput-wide v6, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 376
    .line 377
    :goto_b
    throw v0

    .line 378
    :cond_18
    :goto_c
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, LW2/d;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/16 v0, 0x80

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const v0, 0x106000d

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 21
    .line 22
    .line 23
    const p1, 0x1020002

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroid/view/ViewGroup;

    .line 31
    .line 32
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 33
    .line 34
    const/4 v1, -0x1

    .line 35
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 36
    .line 37
    .line 38
    new-instance v1, LL2/d0;

    .line 39
    .line 40
    invoke-direct {v1, p0}, LL2/d0;-><init>(Lcom/mindcloudgo/go/MainActivity;)V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 44
    .line 45
    sput-object v1, Lcom/mindcloudgo/go/McgNative;->o:LL2/d0;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-virtual {p1, v1, v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 52
    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    invoke-virtual {v1, v2}, LL2/d0;->setHoleVisible(Z)V

    .line 56
    .line 57
    .line 58
    :cond_0
    new-instance v1, LL2/e0;

    .line 59
    .line 60
    invoke-direct {v1, p0}, LL2/e0;-><init>(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    iput-object v1, p0, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 64
    .line 65
    const/4 v2, 0x1

    .line 66
    invoke-virtual {p1, v1, v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 70
    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    const/16 v0, 0x8

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 76
    .line 77
    .line 78
    :cond_1
    invoke-static {p0}, Lcom/example/mindcloudgo/UsbBridge;->onActivityCreated(Landroid/app/Activity;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final onDestroy()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-boolean v2, v0, LL2/d0;->n:Z

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v2, 0x1

    .line 12
    iput-boolean v2, v0, LL2/d0;->n:Z

    .line 13
    .line 14
    new-instance v3, Ljava/util/concurrent/CountDownLatch;

    .line 15
    .line 16
    invoke-direct {v3, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 17
    .line 18
    .line 19
    new-instance v2, LL2/b0;

    .line 20
    .line 21
    invoke-direct {v2, v1, v3}, LL2/b0;-><init>(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v2}, Landroid/opengl/GLSurfaceView;->queueEvent(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->requestRender()V

    .line 28
    .line 29
    .line 30
    const-wide/16 v4, 0x1f4

    .line 31
    .line 32
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 33
    .line 34
    invoke-virtual {v3, v4, v5, v2}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->onPause()V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    iget-object v2, p0, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-virtual {v2}, Landroid/opengl/GLSurfaceView;->onPause()V

    .line 45
    .line 46
    .line 47
    :cond_2
    iput-boolean v1, p0, Lcom/mindcloudgo/go/MainActivity;->p:Z

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->a:LL2/v;

    .line 51
    .line 52
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->b:LL2/w;

    .line 53
    .line 54
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->c:LL2/v;

    .line 55
    .line 56
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->d:LL2/x;

    .line 57
    .line 58
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->e:LL2/y;

    .line 59
    .line 60
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->f:LL2/v;

    .line 61
    .line 62
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->g:LL2/x;

    .line 63
    .line 64
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->h:LL2/w;

    .line 65
    .line 66
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->i:LL2/x;

    .line 67
    .line 68
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->j:LL2/y;

    .line 69
    .line 70
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->k:LL2/x;

    .line 71
    .line 72
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->l:LL2/x;

    .line 73
    .line 74
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->m:LL2/x;

    .line 75
    .line 76
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->n:LL2/v;

    .line 77
    .line 78
    iget-object v3, p0, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 79
    .line 80
    if-eqz v3, :cond_4

    .line 81
    .line 82
    iget-object v4, v3, Lk/W0;->m:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v4, Ljava/util/concurrent/ConcurrentHashMap;

    .line 85
    .line 86
    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_3

    .line 99
    .line 100
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    const-string v6, "next(...)"

    .line 105
    .line 106
    invoke-static {v5, v6}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    check-cast v5, Ljava/lang/Number;

    .line 110
    .line 111
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    invoke-virtual {v3, v5}, Lk/W0;->d(I)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_3
    invoke-virtual {v3}, Lk/W0;->l()V

    .line 120
    .line 121
    .line 122
    iput-object v2, v3, Lk/W0;->q:Ljava/lang/Object;

    .line 123
    .line 124
    :cond_4
    iput-object v2, p0, Lcom/mindcloudgo/go/MainActivity;->M:Lk/W0;

    .line 125
    .line 126
    iget-object v3, p0, Lcom/mindcloudgo/go/MainActivity;->N:LL2/Z;

    .line 127
    .line 128
    if-eqz v3, :cond_5

    .line 129
    .line 130
    const-class v4, Landroid/net/ConnectivityManager;

    .line 131
    .line 132
    invoke-virtual {p0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    check-cast v4, Landroid/net/ConnectivityManager;

    .line 137
    .line 138
    :try_start_0
    invoke-virtual {v4, v3}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :catchall_0
    move-exception v3

    .line 143
    invoke-static {v3}, Lw1/g;->e(Ljava/lang/Throwable;)Lw3/d;

    .line 144
    .line 145
    .line 146
    :cond_5
    :goto_2
    iput-object v2, p0, Lcom/mindcloudgo/go/MainActivity;->N:LL2/Z;

    .line 147
    .line 148
    iput-object v2, p0, Lcom/mindcloudgo/go/MainActivity;->O:Landroid/net/Network;

    .line 149
    .line 150
    monitor-enter p0

    .line 151
    :try_start_1
    const-class v3, Landroid/net/ConnectivityManager;

    .line 152
    .line 153
    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    check-cast v3, Landroid/net/ConnectivityManager;

    .line 158
    .line 159
    invoke-virtual {v3, v2}, Landroid/net/ConnectivityManager;->bindProcessToNetwork(Landroid/net/Network;)Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-eqz v3, :cond_6

    .line 164
    .line 165
    iput-object v2, p0, Lcom/mindcloudgo/go/MainActivity;->R:LL2/X;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :catchall_1
    move-exception v0

    .line 169
    goto :goto_4

    .line 170
    :cond_6
    :goto_3
    monitor-exit p0

    .line 171
    invoke-static {p0}, Lcom/example/mindcloudgo/UsbBridge;->onActivityDestroyed(Landroid/app/Activity;)V

    .line 172
    .line 173
    .line 174
    sget-object v3, LL2/i0;->a:LL2/i0;

    .line 175
    .line 176
    sget-object v3, LL2/i0;->C:Lcom/mindcloudgo/go/MainActivity;

    .line 177
    .line 178
    if-ne v3, p0, :cond_7

    .line 179
    .line 180
    sput-object v2, LL2/i0;->C:Lcom/mindcloudgo/go/MainActivity;

    .line 181
    .line 182
    :cond_7
    invoke-static {}, LL2/i0;->c()Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-nez v3, :cond_8

    .line 187
    .line 188
    new-instance v3, Landroid/content/Intent;

    .line 189
    .line 190
    const-class v4, Lcom/mindcloudgo/go/DeviceConnectionService;

    .line 191
    .line 192
    invoke-direct {v3, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v3}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z

    .line 196
    .line 197
    .line 198
    sget-object v3, Lcom/example/mindcloudgo/UsbBridge;->INSTANCE:Lcom/example/mindcloudgo/UsbBridge;

    .line 199
    .line 200
    invoke-virtual {v3}, Lcom/example/mindcloudgo/UsbBridge;->release()V

    .line 201
    .line 202
    .line 203
    new-instance v3, Ljava/lang/Thread;

    .line 204
    .line 205
    new-instance v4, LL2/D;

    .line 206
    .line 207
    invoke-direct {v4, v1}, LL2/D;-><init>(I)V

    .line 208
    .line 209
    .line 210
    invoke-direct {v3, v4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    .line 214
    .line 215
    .line 216
    :cond_8
    const v1, 0x1020002

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    check-cast v3, Landroid/view/ViewGroup;

    .line 224
    .line 225
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 226
    .line 227
    .line 228
    iget-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 229
    .line 230
    if-eqz v0, :cond_9

    .line 231
    .line 232
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    check-cast v1, Landroid/view/ViewGroup;

    .line 237
    .line 238
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 239
    .line 240
    .line 241
    :cond_9
    sput-object v2, Lcom/mindcloudgo/go/McgNative;->o:LL2/d0;

    .line 242
    .line 243
    iput-object v2, p0, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 244
    .line 245
    iput-object v2, p0, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 246
    .line 247
    invoke-super {p0}, LW2/d;->onDestroy()V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :goto_4
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 252
    throw v0
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 1

    .line 1
    const-string v0, "intent"

    .line 2
    .line 3
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LW2/d;->onNewIntent(Landroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/example/mindcloudgo/UsbBridge;->onNewIntent(Landroid/app/Activity;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, v0, LL2/d0;->n:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, LL2/d0;->n:Z

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->onPause()V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->onPause()V

    .line 21
    .line 22
    .line 23
    :cond_2
    invoke-super {p0}, LW2/d;->onPause()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, LW2/d;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-boolean v1, v0, LL2/d0;->n:Z

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    iput-boolean v1, v0, LL2/d0;->n:Z

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->onResume()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->requestRender()V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/opengl/GLSurfaceView;->onResume()V

    .line 27
    .line 28
    .line 29
    :cond_2
    invoke-static {p0}, Lcom/example/mindcloudgo/UsbBridge;->onResume(Landroid/app/Activity;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final p(Lh3/m;)Z
    .locals 4

    .line 1
    const-string v0, "ownerId"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Number;

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iget-wide v2, p0, Lcom/mindcloudgo/go/MainActivity;->k0:J

    .line 16
    .line 17
    cmp-long p1, v0, v2

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-boolean v0, p1, LL2/d0;->m:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-boolean v0, p1, LL2/d0;->o:Z

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget v0, p1, LL2/d0;->k:I

    .line 35
    .line 36
    if-lez v0, :cond_1

    .line 37
    .line 38
    iget p1, p1, LL2/d0;->l:I

    .line 39
    .line 40
    if-lez p1, :cond_1

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 45
    return p1
.end method

.method public final q(Lh3/m;)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "ownerId"

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    if-eqz v2, :cond_e

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    const-string v4, "revision"

    .line 20
    .line 21
    invoke-virtual {v0, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Ljava/lang/Number;

    .line 26
    .line 27
    if-eqz v4, :cond_e

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    iget-wide v6, v1, Lcom/mindcloudgo/go/MainActivity;->l0:J

    .line 34
    .line 35
    cmp-long v6, v4, v6

    .line 36
    .line 37
    if-gez v6, :cond_0

    .line 38
    .line 39
    goto/16 :goto_7

    .line 40
    .line 41
    :cond_0
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    iget v6, v6, Landroid/util/DisplayMetrics;->density:F

    .line 50
    .line 51
    const-string v7, "x"

    .line 52
    .line 53
    invoke-virtual {v0, v7}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    check-cast v7, Ljava/lang/Double;

    .line 58
    .line 59
    const-wide/16 v8, 0x0

    .line 60
    .line 61
    if-eqz v7, :cond_1

    .line 62
    .line 63
    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    .line 64
    .line 65
    .line 66
    move-result-wide v10

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    move-wide v10, v8

    .line 69
    :goto_0
    float-to-double v6, v6

    .line 70
    mul-double/2addr v10, v6

    .line 71
    invoke-static {v10, v11}, Lk2/a;->F(D)I

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    const-string v11, "y"

    .line 76
    .line 77
    invoke-virtual {v0, v11}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v11

    .line 81
    check-cast v11, Ljava/lang/Double;

    .line 82
    .line 83
    if-eqz v11, :cond_2

    .line 84
    .line 85
    invoke-virtual {v11}, Ljava/lang/Double;->doubleValue()D

    .line 86
    .line 87
    .line 88
    move-result-wide v11

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    move-wide v11, v8

    .line 91
    :goto_1
    mul-double/2addr v11, v6

    .line 92
    invoke-static {v11, v12}, Lk2/a;->F(D)I

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    const-string v12, "width"

    .line 97
    .line 98
    invoke-virtual {v0, v12}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v12

    .line 102
    check-cast v12, Ljava/lang/Double;

    .line 103
    .line 104
    if-eqz v12, :cond_3

    .line 105
    .line 106
    invoke-virtual {v12}, Ljava/lang/Double;->doubleValue()D

    .line 107
    .line 108
    .line 109
    move-result-wide v12

    .line 110
    goto :goto_2

    .line 111
    :cond_3
    move-wide v12, v8

    .line 112
    :goto_2
    mul-double/2addr v12, v6

    .line 113
    invoke-static {v12, v13}, Lk2/a;->F(D)I

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    const-string v13, "height"

    .line 118
    .line 119
    invoke-virtual {v0, v13}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Ljava/lang/Double;

    .line 124
    .line 125
    if-eqz v0, :cond_4

    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 128
    .line 129
    .line 130
    move-result-wide v8

    .line 131
    :cond_4
    mul-double/2addr v8, v6

    .line 132
    invoke-static {v8, v9}, Lk2/a;->F(D)I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-lez v12, :cond_e

    .line 137
    .line 138
    if-gtz v0, :cond_5

    .line 139
    .line 140
    goto/16 :goto_7

    .line 141
    .line 142
    :cond_5
    iget-wide v6, v1, Lcom/mindcloudgo/go/MainActivity;->k0:J

    .line 143
    .line 144
    cmp-long v6, v2, v6

    .line 145
    .line 146
    if-eqz v6, :cond_9

    .line 147
    .line 148
    iget-wide v6, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 149
    .line 150
    const-wide/16 v8, 0x0

    .line 151
    .line 152
    cmp-long v6, v6, v8

    .line 153
    .line 154
    if-nez v6, :cond_6

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_6
    iget-object v6, v1, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 158
    .line 159
    if-eqz v6, :cond_7

    .line 160
    .line 161
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 162
    .line 163
    .line 164
    move-result v6

    .line 165
    if-nez v6, :cond_7

    .line 166
    .line 167
    iget-object v6, v1, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_7
    iget-object v6, v1, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 171
    .line 172
    :goto_3
    if-nez v6, :cond_8

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_8
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 176
    .line 177
    .line 178
    move-result-wide v15

    .line 179
    iget-wide v13, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 180
    .line 181
    const/16 v19, 0x0

    .line 182
    .line 183
    const/16 v20, 0x0

    .line 184
    .line 185
    const/16 v17, 0x3

    .line 186
    .line 187
    const/16 v18, 0x0

    .line 188
    .line 189
    invoke-static/range {v13 .. v20}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    :try_start_0
    invoke-virtual {v6, v7}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 194
    .line 195
    .line 196
    invoke-virtual {v7}, Landroid/view/MotionEvent;->recycle()V

    .line 197
    .line 198
    .line 199
    iput-wide v8, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 200
    .line 201
    :goto_4
    iget-object v6, v1, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 202
    .line 203
    if-eqz v6, :cond_9

    .line 204
    .line 205
    const/4 v7, 0x0

    .line 206
    invoke-virtual {v6, v7}, LL2/d0;->setHoleVisible(Z)V

    .line 207
    .line 208
    .line 209
    goto :goto_5

    .line 210
    :catchall_0
    move-exception v0

    .line 211
    invoke-virtual {v7}, Landroid/view/MotionEvent;->recycle()V

    .line 212
    .line 213
    .line 214
    iput-wide v8, v1, Lcom/mindcloudgo/go/MainActivity;->m0:J

    .line 215
    .line 216
    throw v0

    .line 217
    :cond_9
    :goto_5
    iput-wide v2, v1, Lcom/mindcloudgo/go/MainActivity;->k0:J

    .line 218
    .line 219
    iput-wide v4, v1, Lcom/mindcloudgo/go/MainActivity;->l0:J

    .line 220
    .line 221
    iget-object v2, v1, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 222
    .line 223
    if-eqz v2, :cond_c

    .line 224
    .line 225
    if-lez v12, :cond_c

    .line 226
    .line 227
    if-gtz v0, :cond_a

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_a
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    instance-of v4, v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 235
    .line 236
    if-eqz v4, :cond_c

    .line 237
    .line 238
    move-object v4, v3

    .line 239
    check-cast v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 240
    .line 241
    iget v5, v4, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 242
    .line 243
    if-ne v5, v10, :cond_b

    .line 244
    .line 245
    iget v5, v4, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 246
    .line 247
    if-ne v5, v11, :cond_b

    .line 248
    .line 249
    iget v5, v4, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 250
    .line 251
    if-ne v5, v12, :cond_b

    .line 252
    .line 253
    iget v5, v4, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 254
    .line 255
    if-ne v5, v0, :cond_b

    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_b
    iput v10, v4, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 259
    .line 260
    iput v11, v4, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 261
    .line 262
    iput v12, v4, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 263
    .line 264
    iput v0, v4, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 265
    .line 266
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v2}, Landroid/view/View;->requestLayout()V

    .line 270
    .line 271
    .line 272
    :cond_c
    :goto_6
    iget-object v2, v1, Lcom/mindcloudgo/go/MainActivity;->j0:LL2/e0;

    .line 273
    .line 274
    if-eqz v2, :cond_e

    .line 275
    .line 276
    if-lez v12, :cond_e

    .line 277
    .line 278
    if-gtz v0, :cond_d

    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_d
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    instance-of v4, v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 286
    .line 287
    if-eqz v4, :cond_e

    .line 288
    .line 289
    move-object v4, v3

    .line 290
    check-cast v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 291
    .line 292
    iput v10, v4, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 293
    .line 294
    iput v11, v4, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 295
    .line 296
    iput v12, v4, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 297
    .line 298
    iput v0, v4, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 299
    .line 300
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v2}, Landroid/view/View;->requestLayout()V

    .line 304
    .line 305
    .line 306
    :cond_e
    :goto_7
    return-void
.end method

.method public final r(Lh3/m;)V
    .locals 6

    .line 1
    const-string v0, "ownerId"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const-string v2, "revision"

    .line 16
    .line 17
    invoke-virtual {p1, v2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/lang/Number;

    .line 22
    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    const-string v4, "visible"

    .line 30
    .line 31
    invoke-virtual {p1, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/lang/Boolean;

    .line 36
    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 p1, 0x1

    .line 45
    :goto_0
    iget-wide v4, p0, Lcom/mindcloudgo/go/MainActivity;->k0:J

    .line 46
    .line 47
    cmp-long v0, v0, v4

    .line 48
    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    iget-wide v0, p0, Lcom/mindcloudgo/go/MainActivity;->l0:J

    .line 52
    .line 53
    cmp-long v0, v2, v0

    .line 54
    .line 55
    if-gez v0, :cond_1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    iput-wide v2, p0, Lcom/mindcloudgo/go/MainActivity;->l0:J

    .line 59
    .line 60
    iget-object v0, p0, Lcom/mindcloudgo/go/MainActivity;->i0:LL2/d0;

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0, p1}, LL2/d0;->setHoleVisible(Z)V

    .line 65
    .line 66
    .line 67
    :cond_2
    :goto_1
    return-void
.end method
