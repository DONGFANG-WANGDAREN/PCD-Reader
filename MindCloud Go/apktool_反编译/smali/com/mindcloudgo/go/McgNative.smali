.class public abstract Lcom/mindcloudgo/go/McgNative;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:LL2/v;

.field public static b:LL2/w;

.field public static c:LL2/v;

.field public static d:LL2/x;

.field public static e:LL2/y;

.field public static f:LL2/v;

.field public static g:LL2/x;

.field public static h:LL2/w;

.field public static i:LL2/x;

.field public static j:LL2/y;

.field public static k:LL2/x;

.field public static l:LL2/x;

.field public static m:LL2/x;

.field public static n:LL2/v;

.field public static o:LL2/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "mcg_engine"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final native nativeAddControlPoint()I
.end method

.method public static final native nativeAddForestMark(DDDLjava/lang/String;I)I
.end method

.method public static final native nativeAddPanoMark(I)I
.end method

.method public static final native nativeAddPanoSubMark(IDDDLjava/lang/String;FF)I
.end method

.method public static final native nativeAddVideoMeasurePoint(Ljava/lang/String;DDDDDDDDLjava/lang/String;)I
.end method

.method public static final native nativeClearAllControlPoints()I
.end method

.method public static final native nativeClearAllForestMarks()I
.end method

.method public static final native nativeClearAllPanoMarks()I
.end method

.method public static final native nativeClearCropPoints()I
.end method

.method public static final native nativeClearMaxDisplayHeight()I
.end method

.method public static final native nativeClearMeasure()I
.end method

.method public static final native nativeClearPanoPickPoint()I
.end method

.method public static final native nativeClearPreviewCloud()I
.end method

.method public static final native nativeClearRendererScene()I
.end method

.method public static final native nativeCloseCutaway()V
.end method

.method public static final native nativeCloseProject()I
.end method

.method public static final native nativeComputeCutaway()I
.end method

.method public static final native nativeConnectDeviceTyped(Ljava/lang/String;Ljava/lang/String;IIII)I
.end method

.method public static final native nativeConnectOdin()I
.end method

.method public static final native nativeCreate()V
.end method

.method public static final native nativeCreateProject(Ljava/lang/String;Ljava/lang/String;)I
.end method

.method public static final native nativeCropPointCloud(ILjava/lang/String;)I
.end method

.method public static final native nativeDebugDumpTree(Ljava/lang/String;)I
.end method

.method public static final native nativeDebugLoadTree(Ljava/lang/String;)I
.end method

.method public static final native nativeDeleteProject(Ljava/lang/String;)I
.end method

.method public static final native nativeDeleteVideoMeasureFrame(Ljava/lang/String;)I
.end method

.method public static final native nativeDestroy()V
.end method

.method public static final native nativeDisableClipBox()I
.end method

.method public static final native nativeDisableDyDOMOverlay()V
.end method

.method public static final native nativeDisableMeasure()I
.end method

.method public static final native nativeDisableVideoMode()I
.end method

.method public static final native nativeDisconnectDevice()V
.end method

.method public static final native nativeDumpDebugData(Ljava/lang/String;)V
.end method

.method public static final native nativeEnableClipBox()I
.end method

.method public static final native nativeEnableDyDOMOverlay(II)I
.end method

.method public static final native nativeEnableMeasure(I)I
.end method

.method public static final native nativeEnableVideoMode(Ljava/lang/String;II)I
.end method

.method public static final native nativeEnterCadMode()I
.end method

.method public static final native nativeEnterCropMode()I
.end method

.method public static final native nativeEnterForestAnnotation()I
.end method

.method public static final native nativeEnterVideoMeasureMode()I
.end method

.method public static final native nativeExitCadMode()I
.end method

.method public static final native nativeExitCropMode()I
.end method

.method public static final native nativeExitForestAnnotation()I
.end method

.method public static final native nativeExitVideoMeasureMode()I
.end method

.method public static final native nativeExportProjectCloud(Ljava/lang/String;Ljava/lang/String;IFI)I
.end method

.method public static final native nativeExportSurveyCrs(Ljava/lang/String;[D)Ljava/lang/String;
.end method

.method public static final native nativeGetAlpha()F
.end method

.method public static final native nativeGetBackgroundColor([F)I
.end method

.method public static final native nativeGetBuildTakeRatio()D
.end method

.method public static final native nativeGetBuildThreshold()J
.end method

.method public static final native nativeGetCalibFilePath()Ljava/lang/String;
.end method

.method public static final native nativeGetClipBoxEditMode()I
.end method

.method public static final native nativeGetCloudZRange()[F
.end method

.method public static final native nativeGetControlPoint(I)[D
.end method

.method public static final native nativeGetControlPointList()Ljava/lang/String;
.end method

.method public static final native nativeGetCropState()I
.end method

.method public static final native nativeGetDownsampleResolution()F
.end method

.method public static final native nativeGetDyDOMOverlayGeneratedCount()J
.end method

.method public static final native nativeGetDyDOMOverlayOpacity()F
.end method

.method public static final native nativeGetEdlRadius()F
.end method

.method public static final native nativeGetEdlStrength()F
.end method

.method public static final native nativeGetEngineVersion()Ljava/lang/String;
.end method

.method public static final native nativeGetForestCloudZRange()[F
.end method

.method public static final native nativeGetForestMarkList()Ljava/lang/String;
.end method

.method public static final native nativeGetForestRingRadii()[F
.end method

.method public static final native nativeGetForestSliceHeight()F
.end method

.method public static final native nativeGetForestSliceHeightMode()I
.end method

.method public static final native nativeGetForestSliceThickness()F
.end method

.method public static final native nativeGetForestViewRotation()F
.end method

.method public static final native nativeGetFov()F
.end method

.method public static final native nativeGetFpvBackOffset()F
.end method

.method public static final native nativeGetFpvPitchAngle()F
.end method

.method public static final native nativeGetMaxDisplayHeight()F
.end method

.method public static final native nativeGetMaxPointBudget()J
.end method

.method public static final native nativeGetMaxPreviewBuffer()J
.end method

.method public static final native nativeGetOdinDeviceInfo()Ljava/lang/String;
.end method

.method public static final native nativeGetOdinRecordingStatus()Ljava/lang/String;
.end method

.method public static final native nativeGetOdometryData()[D
.end method

.method public static final native nativeGetPanoMarkList()Ljava/lang/String;
.end method

.method public static final native nativeGetPanoMarkSize()D
.end method

.method public static final native nativeGetPlaybackDuration()D
.end method

.method public static final native nativeGetPlaybackPoseCount()I
.end method

.method public static final native nativeGetPlaybackProgress()F
.end method

.method public static final native nativeGetPlaybackSmoothWindow()I
.end method

.method public static final native nativeGetPlaybackSpeed()F
.end method

.method public static final native nativeGetPlaybackState()I
.end method

.method public static final native nativeGetPointCloudCounts()[J
.end method

.method public static final native nativeGetPointSize()F
.end method

.method public static final native nativeGetProjectPath()Ljava/lang/String;
.end method

.method public static final native nativeGetRamOctreeMaxCount()I
.end method

.method public static final native nativeGetRamOctreeMergeCount()I
.end method

.method public static final native nativeGetRenderMode()I
.end method

.method public static final native nativeGetRtkInfo()[D
.end method

.method public static final native nativeGetSseThreshold()D
.end method

.method public static final native nativeGetStatus()Ljava/lang/String;
.end method

.method public static final native nativeGetVideoDecoderInfo()Ljava/lang/String;
.end method

.method public static final native nativeGetVideoMeasureFrameImageSize(Ljava/lang/String;)[I
.end method

.method public static final native nativeGetVideoMeasureFrameList()Ljava/lang/String;
.end method

.method public static final native nativeGetVideoMeasureFrameThumbnail(Ljava/lang/String;)[B
.end method

.method public static final native nativeGetVideoMeasurePickMarkList()Ljava/lang/String;
.end method

.method public static final native nativeGetVideoMeasurePointList()Ljava/lang/String;
.end method

.method public static final native nativeGetVideoMeasureProjection(I)[B
.end method

.method public static final native nativeGetVideoMeshOverlayRange()F
.end method

.method public static final native nativeGetViewMode()I
.end method

.method public static final native nativeGetVoxelSize()F
.end method

.method public static final native nativeGetXRayParams()[F
.end method

.method public static final native nativeInitRenderer(II)I
.end method

.method public static final native nativeInitVideoViewer(II)I
.end method

.method public static final native nativeInstallCrashHandler(Ljava/lang/String;I)V
.end method

.method public static final native nativeIsCadModeActive()I
.end method

.method public static final native nativeIsClipBoxEditing()I
.end method

.method public static final native nativeIsClipBoxEnabled()I
.end method

.method public static final native nativeIsControlPointVisible()I
.end method

.method public static final native nativeIsDeviceConnected()I
.end method

.method public static final native nativeIsDeviceConnecting()I
.end method

.method public static final native nativeIsDyDOMOverlayEnabled()I
.end method

.method public static final native nativeIsEdlEnabled()I
.end method

.method public static final native nativeIsFollowEnabled()I
.end method

.method public static final native nativeIsForestAnnotationActive()I
.end method

.method public static final native nativeIsForestGridVisible()I
.end method

.method public static final native nativeIsForestMarkMode()I
.end method

.method public static final native nativeIsForestMarkVisible()I
.end method

.method public static final native nativeIsForestRingsVisible()I
.end method

.method public static final native nativeIsForestRulerVisible()I
.end method

.method public static final native nativeIsLasSimulationRunning()I
.end method

.method public static final native nativeIsMaxDisplayHeightEnabled()I
.end method

.method public static final native nativeIsPanoMarkAlwaysOnTop()I
.end method

.method public static final native nativeIsPanoMarkVisible()I
.end method

.method public static final native nativeIsSearchPaused()I
.end method

.method public static final native nativeIsTrajectoryVisible()I
.end method

.method public static final native nativeIsVideoMeshOverlayEnabled()I
.end method

.method public static final native nativeIsVideoModeEnabled()I
.end method

.method public static final native nativeIsXRayEnabled()I
.end method

.method public static final native nativeLoadCalibrationFile(Ljava/lang/String;)I
.end method

.method public static final native nativeLoadLAS(Ljava/lang/String;Ljava/lang/String;)I
.end method

.method public static final native nativeLoadOctree(Ljava/lang/String;)I
.end method

.method public static final native nativeLoadTestConfig(Ljava/lang/String;)I
.end method

.method public static final native nativeLoadVideoMeasureFrame(Ljava/lang/String;)I
.end method

.method public static final native nativeLocateControlPoint(I)I
.end method

.method public static final native nativeLocateForestMark(I)I
.end method

.method public static final native nativeLocatePanoMark(I)I
.end method

.method public static final native nativeOpenProject(Ljava/lang/String;)I
.end method

.method public static final native nativePanoBegin(I)I
.end method

.method public static final native nativePanoEnd()I
.end method

.method public static final native nativePanoLookAt(FF)I
.end method

.method public static final native nativePanoPick(FF)I
.end method

.method public static final native nativePausePlayback()I
.end method

.method public static final native nativeProjectSurveyEnu(Ljava/lang/String;[D)[D
.end method

.method public static final native nativeReadRtkMark(I)Ljava/lang/String;
.end method

.method public static final native nativeRegisterPanoMarkCallbacks()V
.end method

.method public static final native nativeRegisterProjectExportCallback()V
.end method

.method public static final native nativeRemoveControlPoint(I)I
.end method

.method public static final native nativeRemoveForestMark(I)I
.end method

.method public static final native nativeRemovePanoMark(I)I
.end method

.method public static final native nativeRemovePanoSubMark(II)I
.end method

.method public static final native nativeRemoveRtkMark(I)I
.end method

.method public static final native nativeRemoveVideoMeasurePoint(I)I
.end method

.method public static final native nativeRenameForestMark(ILjava/lang/String;)I
.end method

.method public static final native nativeRenameVideoMeasurePoint(ILjava/lang/String;)I
.end method

.method public static final native nativeRenderFrame()I
.end method

.method public static final native nativeRenderVideoFrame()I
.end method

.method public static final native nativeResetClipBox()I
.end method

.method public static final native nativeResetOdometry()V
.end method

.method public static final native nativeResetView()V
.end method

.method public static final native nativeResize(II)V
.end method

.method public static final native nativeResizeVideoViewer(II)I
.end method

.method public static final native nativeResumePlayback()I
.end method

.method public static final native nativeSaveCroppedProject(Ljava/lang/String;)I
.end method

.method public static final native nativeSaveVideoMeasureFrame()I
.end method

.method public static final native nativeSeekPlayback(F)I
.end method

.method public static final native nativeSetAlpha(F)I
.end method

.method public static final native nativeSetBackgroundColor(FFFF)I
.end method

.method public static final native nativeSetBuildTakeRatio(D)V
.end method

.method public static final native nativeSetBuildThreshold(J)V
.end method

.method public static final native nativeSetCadSlicePosition(F)I
.end method

.method public static final native nativeSetCadSliceThickness(F)I
.end method

.method public static final native nativeSetClipBoxEditMode(I)I
.end method

.method public static final native nativeSetControlPointVisible(I)V
.end method

.method public static final native nativeSetDownsampleResolution(F)V
.end method

.method public static final native nativeSetDyDOMOverlayOpacity(F)V
.end method

.method public static final native nativeSetEdlEnabled(I)I
.end method

.method public static final native nativeSetEdlRadius(F)I
.end method

.method public static final native nativeSetEdlStrength(F)I
.end method

.method public static final native nativeSetElevationRange(FF)I
.end method

.method public static final native nativeSetFollowEnabled(I)I
.end method

.method public static final native nativeSetForestGridVisible(I)V
.end method

.method public static final native nativeSetForestMarkMode(I)V
.end method

.method public static final native nativeSetForestMarkVisible(I)V
.end method

.method public static final native nativeSetForestRingRadii(FFF)V
.end method

.method public static final native nativeSetForestRingsVisible(I)V
.end method

.method public static final native nativeSetForestRulerAndGridColor(FFFF)V
.end method

.method public static final native nativeSetForestRulerVisible(I)V
.end method

.method public static final native nativeSetForestSliceHeight(F)V
.end method

.method public static final native nativeSetForestSliceHeightMode(I)V
.end method

.method public static final native nativeSetForestSliceThickness(F)V
.end method

.method public static final native nativeSetForestViewRotation(F)V
.end method

.method public static final native nativeSetForestZoomVelocity(F)V
.end method

.method public static final native nativeSetFov(F)I
.end method

.method public static final native nativeSetFpvBackOffset(F)I
.end method

.method public static final native nativeSetFpvPitchAngle(F)V
.end method

.method public static final native nativeSetLogDir(Ljava/lang/String;I)V
.end method

.method public static final native nativeSetMagnifierMode(Z)V
.end method

.method public static final native nativeSetMaxDisplayHeight(F)I
.end method

.method public static final native nativeSetMaxPointBudget(J)V
.end method

.method public static final native nativeSetMaxPreviewBuffer(J)V
.end method

.method public static final native nativeSetMeasureFontPath(Ljava/lang/String;)V
.end method

.method public static final native nativeSetMeasureFontSize(D)V
.end method

.method public static final native nativeSetMeasureUnit(I)I
.end method

.method public static final native nativeSetPanoDeviceType(I)V
.end method

.method public static final native nativeSetPanoMarkAlwaysOnTop(I)V
.end method

.method public static final native nativeSetPanoMarkSize(D)V
.end method

.method public static final native nativeSetPanoMarkVisible(I)V
.end method

.method public static final native nativeSetPlaybackSmoothWindow(I)I
.end method

.method public static final native nativeSetPlaybackSpeed(F)I
.end method

.method public static final native nativeSetPointSize(F)I
.end method

.method public static final native nativeSetRamOctreeMaxCount(I)V
.end method

.method public static final native nativeSetRamOctreeMergeCount(I)V
.end method

.method public static final native nativeSetRenderMode(IFFF)I
.end method

.method public static final native nativeSetRtkInfo(DDD)V
.end method

.method public static final native nativeSetSearchPaused(I)V
.end method

.method public static final native nativeSetSseThreshold(D)V
.end method

.method public static final native nativeSetTrajectoryColor(FFFF)V
.end method

.method public static final native nativeSetTrajectoryVisible(I)V
.end method

.method public static final native nativeSetVideoMeshOverlay(I)V
.end method

.method public static final native nativeSetVideoMeshOverlayColor(FFFF)V
.end method

.method public static final native nativeSetVideoMeshOverlayDimAlpha(F)V
.end method

.method public static final native nativeSetVideoMeshOverlayFillAlpha(F)V
.end method

.method public static final native nativeSetVideoMeshOverlayHalfFov(F)V
.end method

.method public static final native nativeSetVideoMeshOverlayLineWidth(F)V
.end method

.method public static final native nativeSetVideoMeshOverlayRange(F)V
.end method

.method public static final native nativeSetVideoMeshOverlayWireframe(I)V
.end method

.method public static final native nativeSetViewMode(I)I
.end method

.method public static final native nativeSetVoxelSize(F)V
.end method

.method public static final native nativeSetXRayEnabled(I)I
.end method

.method public static final native nativeSetXRayParams(FFFF)I
.end method

.method public static final native nativeStartCadConversion()I
.end method

.method public static final native nativeStartClipBoxEdit()I
.end method

.method public static final native nativeStartLasSimulation(Ljava/lang/String;)I
.end method

.method public static final native nativeStartPlayback()I
.end method

.method public static final native nativeStopClipBoxEdit()I
.end method

.method public static final native nativeStopLasSimulation()V
.end method

.method public static final native nativeStopPlayback()I
.end method

.method public static final native nativeTouchEvent(II[I[F[FI)V
.end method

.method public static final native nativeUndoCropPoint()I
.end method

.method public static final native nativeUndoLastPanoMark()I
.end method

.method public static final native nativeUndoMeasurePoint()I
.end method

.method public static final native nativeVideoMeasurePick(DDI)[D
.end method

.method public static final native nativeWriteRtkMark(ILjava/lang/String;DDDLjava/lang/String;)I
.end method
