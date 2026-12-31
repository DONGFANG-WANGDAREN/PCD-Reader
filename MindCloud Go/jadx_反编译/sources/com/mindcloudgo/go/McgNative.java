package com.mindcloudgo.go;

import L2.C0070v;
import L2.C0071w;
import L2.C0072x;
import L2.C0073y;
import L2.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class McgNative {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C0070v f4670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0071w f4671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0070v f4672c;
    public static C0072x d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0073y f4673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0070v f4674f;
    public static C0072x g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0071w f4675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static C0072x f4676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static C0073y f4677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static C0072x f4678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static C0072x f4679l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static C0072x f4680m;
    public static C0070v n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static d0 f4681o;

    static {
        System.loadLibrary("mcg_engine");
    }

    public static final native int nativeAddControlPoint();

    public static final native int nativeAddForestMark(double d5, double d6, double d7, String str, int i4);

    public static final native int nativeAddPanoMark(int i4);

    public static final native int nativeAddPanoSubMark(int i4, double d5, double d6, double d7, String str, float f3, float f5);

    public static final native int nativeAddVideoMeasurePoint(String str, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, String str2);

    public static final native int nativeClearAllControlPoints();

    public static final native int nativeClearAllForestMarks();

    public static final native int nativeClearAllPanoMarks();

    public static final native int nativeClearCropPoints();

    public static final native int nativeClearMaxDisplayHeight();

    public static final native int nativeClearMeasure();

    public static final native int nativeClearPanoPickPoint();

    public static final native int nativeClearPreviewCloud();

    public static final native int nativeClearRendererScene();

    public static final native void nativeCloseCutaway();

    public static final native int nativeCloseProject();

    public static final native int nativeComputeCutaway();

    public static final native int nativeConnectDeviceTyped(String str, String str2, int i4, int i5, int i6, int i7);

    public static final native int nativeConnectOdin();

    public static final native void nativeCreate();

    public static final native int nativeCreateProject(String str, String str2);

    public static final native int nativeCropPointCloud(int i4, String str);

    public static final native int nativeDebugDumpTree(String str);

    public static final native int nativeDebugLoadTree(String str);

    public static final native int nativeDeleteProject(String str);

    public static final native int nativeDeleteVideoMeasureFrame(String str);

    public static final native void nativeDestroy();

    public static final native int nativeDisableClipBox();

    public static final native void nativeDisableDyDOMOverlay();

    public static final native int nativeDisableMeasure();

    public static final native int nativeDisableVideoMode();

    public static final native void nativeDisconnectDevice();

    public static final native void nativeDumpDebugData(String str);

    public static final native int nativeEnableClipBox();

    public static final native int nativeEnableDyDOMOverlay(int i4, int i5);

    public static final native int nativeEnableMeasure(int i4);

    public static final native int nativeEnableVideoMode(String str, int i4, int i5);

    public static final native int nativeEnterCadMode();

    public static final native int nativeEnterCropMode();

    public static final native int nativeEnterForestAnnotation();

    public static final native int nativeEnterVideoMeasureMode();

    public static final native int nativeExitCadMode();

    public static final native int nativeExitCropMode();

    public static final native int nativeExitForestAnnotation();

    public static final native int nativeExitVideoMeasureMode();

    public static final native int nativeExportProjectCloud(String str, String str2, int i4, float f3, int i5);

    public static final native String nativeExportSurveyCrs(String str, double[] dArr);

    public static final native float nativeGetAlpha();

    public static final native int nativeGetBackgroundColor(float[] fArr);

    public static final native double nativeGetBuildTakeRatio();

    public static final native long nativeGetBuildThreshold();

    public static final native String nativeGetCalibFilePath();

    public static final native int nativeGetClipBoxEditMode();

    public static final native float[] nativeGetCloudZRange();

    public static final native double[] nativeGetControlPoint(int i4);

    public static final native String nativeGetControlPointList();

    public static final native int nativeGetCropState();

    public static final native float nativeGetDownsampleResolution();

    public static final native long nativeGetDyDOMOverlayGeneratedCount();

    public static final native float nativeGetDyDOMOverlayOpacity();

    public static final native float nativeGetEdlRadius();

    public static final native float nativeGetEdlStrength();

    public static final native String nativeGetEngineVersion();

    public static final native float[] nativeGetForestCloudZRange();

    public static final native String nativeGetForestMarkList();

    public static final native float[] nativeGetForestRingRadii();

    public static final native float nativeGetForestSliceHeight();

    public static final native int nativeGetForestSliceHeightMode();

    public static final native float nativeGetForestSliceThickness();

    public static final native float nativeGetForestViewRotation();

    public static final native float nativeGetFov();

    public static final native float nativeGetFpvBackOffset();

    public static final native float nativeGetFpvPitchAngle();

    public static final native float nativeGetMaxDisplayHeight();

    public static final native long nativeGetMaxPointBudget();

    public static final native long nativeGetMaxPreviewBuffer();

    public static final native String nativeGetOdinDeviceInfo();

    public static final native String nativeGetOdinRecordingStatus();

    public static final native double[] nativeGetOdometryData();

    public static final native String nativeGetPanoMarkList();

    public static final native double nativeGetPanoMarkSize();

    public static final native double nativeGetPlaybackDuration();

    public static final native int nativeGetPlaybackPoseCount();

    public static final native float nativeGetPlaybackProgress();

    public static final native int nativeGetPlaybackSmoothWindow();

    public static final native float nativeGetPlaybackSpeed();

    public static final native int nativeGetPlaybackState();

    public static final native long[] nativeGetPointCloudCounts();

    public static final native float nativeGetPointSize();

    public static final native String nativeGetProjectPath();

    public static final native int nativeGetRamOctreeMaxCount();

    public static final native int nativeGetRamOctreeMergeCount();

    public static final native int nativeGetRenderMode();

    public static final native double[] nativeGetRtkInfo();

    public static final native double nativeGetSseThreshold();

    public static final native String nativeGetStatus();

    public static final native String nativeGetVideoDecoderInfo();

    public static final native int[] nativeGetVideoMeasureFrameImageSize(String str);

    public static final native String nativeGetVideoMeasureFrameList();

    public static final native byte[] nativeGetVideoMeasureFrameThumbnail(String str);

    public static final native String nativeGetVideoMeasurePickMarkList();

    public static final native String nativeGetVideoMeasurePointList();

    public static final native byte[] nativeGetVideoMeasureProjection(int i4);

    public static final native float nativeGetVideoMeshOverlayRange();

    public static final native int nativeGetViewMode();

    public static final native float nativeGetVoxelSize();

    public static final native float[] nativeGetXRayParams();

    public static final native int nativeInitRenderer(int i4, int i5);

    public static final native int nativeInitVideoViewer(int i4, int i5);

    public static final native void nativeInstallCrashHandler(String str, int i4);

    public static final native int nativeIsCadModeActive();

    public static final native int nativeIsClipBoxEditing();

    public static final native int nativeIsClipBoxEnabled();

    public static final native int nativeIsControlPointVisible();

    public static final native int nativeIsDeviceConnected();

    public static final native int nativeIsDeviceConnecting();

    public static final native int nativeIsDyDOMOverlayEnabled();

    public static final native int nativeIsEdlEnabled();

    public static final native int nativeIsFollowEnabled();

    public static final native int nativeIsForestAnnotationActive();

    public static final native int nativeIsForestGridVisible();

    public static final native int nativeIsForestMarkMode();

    public static final native int nativeIsForestMarkVisible();

    public static final native int nativeIsForestRingsVisible();

    public static final native int nativeIsForestRulerVisible();

    public static final native int nativeIsLasSimulationRunning();

    public static final native int nativeIsMaxDisplayHeightEnabled();

    public static final native int nativeIsPanoMarkAlwaysOnTop();

    public static final native int nativeIsPanoMarkVisible();

    public static final native int nativeIsSearchPaused();

    public static final native int nativeIsTrajectoryVisible();

    public static final native int nativeIsVideoMeshOverlayEnabled();

    public static final native int nativeIsVideoModeEnabled();

    public static final native int nativeIsXRayEnabled();

    public static final native int nativeLoadCalibrationFile(String str);

    public static final native int nativeLoadLAS(String str, String str2);

    public static final native int nativeLoadOctree(String str);

    public static final native int nativeLoadTestConfig(String str);

    public static final native int nativeLoadVideoMeasureFrame(String str);

    public static final native int nativeLocateControlPoint(int i4);

    public static final native int nativeLocateForestMark(int i4);

    public static final native int nativeLocatePanoMark(int i4);

    public static final native int nativeOpenProject(String str);

    public static final native int nativePanoBegin(int i4);

    public static final native int nativePanoEnd();

    public static final native int nativePanoLookAt(float f3, float f5);

    public static final native int nativePanoPick(float f3, float f5);

    public static final native int nativePausePlayback();

    public static final native double[] nativeProjectSurveyEnu(String str, double[] dArr);

    public static final native String nativeReadRtkMark(int i4);

    public static final native void nativeRegisterPanoMarkCallbacks();

    public static final native void nativeRegisterProjectExportCallback();

    public static final native int nativeRemoveControlPoint(int i4);

    public static final native int nativeRemoveForestMark(int i4);

    public static final native int nativeRemovePanoMark(int i4);

    public static final native int nativeRemovePanoSubMark(int i4, int i5);

    public static final native int nativeRemoveRtkMark(int i4);

    public static final native int nativeRemoveVideoMeasurePoint(int i4);

    public static final native int nativeRenameForestMark(int i4, String str);

    public static final native int nativeRenameVideoMeasurePoint(int i4, String str);

    public static final native int nativeRenderFrame();

    public static final native int nativeRenderVideoFrame();

    public static final native int nativeResetClipBox();

    public static final native void nativeResetOdometry();

    public static final native void nativeResetView();

    public static final native void nativeResize(int i4, int i5);

    public static final native int nativeResizeVideoViewer(int i4, int i5);

    public static final native int nativeResumePlayback();

    public static final native int nativeSaveCroppedProject(String str);

    public static final native int nativeSaveVideoMeasureFrame();

    public static final native int nativeSeekPlayback(float f3);

    public static final native int nativeSetAlpha(float f3);

    public static final native int nativeSetBackgroundColor(float f3, float f5, float f6, float f7);

    public static final native void nativeSetBuildTakeRatio(double d5);

    public static final native void nativeSetBuildThreshold(long j4);

    public static final native int nativeSetCadSlicePosition(float f3);

    public static final native int nativeSetCadSliceThickness(float f3);

    public static final native int nativeSetClipBoxEditMode(int i4);

    public static final native void nativeSetControlPointVisible(int i4);

    public static final native void nativeSetDownsampleResolution(float f3);

    public static final native void nativeSetDyDOMOverlayOpacity(float f3);

    public static final native int nativeSetEdlEnabled(int i4);

    public static final native int nativeSetEdlRadius(float f3);

    public static final native int nativeSetEdlStrength(float f3);

    public static final native int nativeSetElevationRange(float f3, float f5);

    public static final native int nativeSetFollowEnabled(int i4);

    public static final native void nativeSetForestGridVisible(int i4);

    public static final native void nativeSetForestMarkMode(int i4);

    public static final native void nativeSetForestMarkVisible(int i4);

    public static final native void nativeSetForestRingRadii(float f3, float f5, float f6);

    public static final native void nativeSetForestRingsVisible(int i4);

    public static final native void nativeSetForestRulerAndGridColor(float f3, float f5, float f6, float f7);

    public static final native void nativeSetForestRulerVisible(int i4);

    public static final native void nativeSetForestSliceHeight(float f3);

    public static final native void nativeSetForestSliceHeightMode(int i4);

    public static final native void nativeSetForestSliceThickness(float f3);

    public static final native void nativeSetForestViewRotation(float f3);

    public static final native void nativeSetForestZoomVelocity(float f3);

    public static final native int nativeSetFov(float f3);

    public static final native int nativeSetFpvBackOffset(float f3);

    public static final native void nativeSetFpvPitchAngle(float f3);

    public static final native void nativeSetLogDir(String str, int i4);

    public static final native void nativeSetMagnifierMode(boolean z4);

    public static final native int nativeSetMaxDisplayHeight(float f3);

    public static final native void nativeSetMaxPointBudget(long j4);

    public static final native void nativeSetMaxPreviewBuffer(long j4);

    public static final native void nativeSetMeasureFontPath(String str);

    public static final native void nativeSetMeasureFontSize(double d5);

    public static final native int nativeSetMeasureUnit(int i4);

    public static final native void nativeSetPanoDeviceType(int i4);

    public static final native void nativeSetPanoMarkAlwaysOnTop(int i4);

    public static final native void nativeSetPanoMarkSize(double d5);

    public static final native void nativeSetPanoMarkVisible(int i4);

    public static final native int nativeSetPlaybackSmoothWindow(int i4);

    public static final native int nativeSetPlaybackSpeed(float f3);

    public static final native int nativeSetPointSize(float f3);

    public static final native void nativeSetRamOctreeMaxCount(int i4);

    public static final native void nativeSetRamOctreeMergeCount(int i4);

    public static final native int nativeSetRenderMode(int i4, float f3, float f5, float f6);

    public static final native void nativeSetRtkInfo(double d5, double d6, double d7);

    public static final native void nativeSetSearchPaused(int i4);

    public static final native void nativeSetSseThreshold(double d5);

    public static final native void nativeSetTrajectoryColor(float f3, float f5, float f6, float f7);

    public static final native void nativeSetTrajectoryVisible(int i4);

    public static final native void nativeSetVideoMeshOverlay(int i4);

    public static final native void nativeSetVideoMeshOverlayColor(float f3, float f5, float f6, float f7);

    public static final native void nativeSetVideoMeshOverlayDimAlpha(float f3);

    public static final native void nativeSetVideoMeshOverlayFillAlpha(float f3);

    public static final native void nativeSetVideoMeshOverlayHalfFov(float f3);

    public static final native void nativeSetVideoMeshOverlayLineWidth(float f3);

    public static final native void nativeSetVideoMeshOverlayRange(float f3);

    public static final native void nativeSetVideoMeshOverlayWireframe(int i4);

    public static final native int nativeSetViewMode(int i4);

    public static final native void nativeSetVoxelSize(float f3);

    public static final native int nativeSetXRayEnabled(int i4);

    public static final native int nativeSetXRayParams(float f3, float f5, float f6, float f7);

    public static final native int nativeStartCadConversion();

    public static final native int nativeStartClipBoxEdit();

    public static final native int nativeStartLasSimulation(String str);

    public static final native int nativeStartPlayback();

    public static final native int nativeStopClipBoxEdit();

    public static final native void nativeStopLasSimulation();

    public static final native int nativeStopPlayback();

    public static final native void nativeTouchEvent(int i4, int i5, int[] iArr, float[] fArr, float[] fArr2, int i6);

    public static final native int nativeUndoCropPoint();

    public static final native int nativeUndoLastPanoMark();

    public static final native int nativeUndoMeasurePoint();

    public static final native double[] nativeVideoMeasurePick(double d5, double d6, int i4);

    public static final native int nativeWriteRtkMark(int i4, String str, double d5, double d6, double d7, String str2);
}
