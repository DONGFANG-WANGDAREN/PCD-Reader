package io.sentry.android.core;

import android.app.Activity;
import io.sentry.Hint;
import io.sentry.Sentry;
import io.sentry.SentryEvent;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.util.SampleRateUtils;

/* JADX INFO: loaded from: classes.dex */
public final class SentryAndroidOptions extends SentryOptions {
    private Double anrProfilingSampleRate;
    private boolean attachScreenshot;
    private boolean attachViewHierarchy;
    private BeforeCaptureCallback beforeScreenshotCaptureCallback;
    private BeforeCaptureCallback beforeViewHierarchyCaptureCallback;
    private SentryFrameMetricsCollector frameMetricsCollector;
    private boolean anrEnabled = true;
    private long anrTimeoutIntervalMillis = 5000;
    private boolean anrReportInDebug = false;
    private boolean enableActivityLifecycleBreadcrumbs = true;
    private boolean enableAppLifecycleBreadcrumbs = true;
    private boolean enableSystemEventBreadcrumbs = true;
    private boolean enableAppComponentBreadcrumbs = true;
    private boolean enableNetworkEventBreadcrumbs = true;
    private boolean enableAutoActivityLifecycleTracing = true;
    private boolean enableActivityLifecycleTracingAutoFinish = true;
    private IDebugImagesLoader debugImagesLoader = NoOpDebugImagesLoader.getInstance();
    private boolean collectAdditionalContext = true;
    private boolean collectExternalStorageContext = false;
    private long startupCrashFlushTimeoutMillis = 5000;
    private final long startupCrashDurationThresholdMillis = 2000;
    private boolean enableFramesTracking = true;
    private String nativeSdkName = null;
    private boolean enableRootCheck = true;
    private boolean enableNdk = true;
    private NdkHandlerStrategy ndkHandlerStrategy = NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_DEFAULT;
    private boolean enableScopeSync = true;
    private boolean enableAutoTraceIdGeneration = true;
    private boolean enableSystemEventBreadcrumbsExtras = false;
    private boolean reportHistoricalAnrs = false;
    private boolean reportHistoricalTombstones = false;
    private boolean attachAnrThreadDump = false;
    private boolean enablePerformanceV2 = true;
    private boolean enableTombstone = false;
    private final SentryScreenshotOptions screenshot = new SentryScreenshotOptions();
    private boolean enableAnrFingerprinting = true;

    public static class AndroidUserFeedbackIDialogHandler implements SentryFeedbackOptions.IDialogHandler {
        @Override // io.sentry.SentryFeedbackOptions.IDialogHandler
        public void showDialog(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
            Activity activity = CurrentActivityHolder.getInstance().getActivity();
            if (activity == null) {
                Sentry.getCurrentScopes().getOptions().getLogger().log(SentryLevel.ERROR, "Cannot show user feedback dialog, no activity is available. Make sure to call SentryAndroid.init() in your Application.onCreate() method.", new Object[0]);
            } else {
                new SentryUserFeedbackDialog.Builder(activity).associatedEventId(sentryId).configurator(optionsConfigurator).create().show();
            }
        }
    }

    public interface BeforeCaptureCallback {
        boolean execute(SentryEvent sentryEvent, Hint hint, boolean z4);
    }

    public SentryAndroidOptions() {
        setSentryClientName("sentry.java.android/8.39.1");
        setSdkVersion(createSdkVersion());
        setAttachServerName(false);
    }

    private SdkVersion createSdkVersion() {
        SdkVersion sdkVersionUpdateSdkVersion = SdkVersion.updateSdkVersion(getSdkVersion(), BuildConfig.SENTRY_ANDROID_SDK_NAME, "8.39.1");
        sdkVersionUpdateSdkVersion.addPackage("maven:io.sentry:sentry-android-core", "8.39.1");
        return sdkVersionUpdateSdkVersion;
    }

    public void enableAllAutoBreadcrumbs(boolean z4) {
        this.enableActivityLifecycleBreadcrumbs = z4;
        this.enableAppComponentBreadcrumbs = z4;
        this.enableSystemEventBreadcrumbs = z4;
        this.enableAppLifecycleBreadcrumbs = z4;
        this.enableNetworkEventBreadcrumbs = z4;
        setEnableUserInteractionBreadcrumbs(z4);
    }

    public Double getAnrProfilingSampleRate() {
        return this.anrProfilingSampleRate;
    }

    public long getAnrTimeoutIntervalMillis() {
        return this.anrTimeoutIntervalMillis;
    }

    public BeforeCaptureCallback getBeforeScreenshotCaptureCallback() {
        return this.beforeScreenshotCaptureCallback;
    }

    public BeforeCaptureCallback getBeforeViewHierarchyCaptureCallback() {
        return this.beforeViewHierarchyCaptureCallback;
    }

    public IDebugImagesLoader getDebugImagesLoader() {
        return this.debugImagesLoader;
    }

    public SentryFrameMetricsCollector getFrameMetricsCollector() {
        return this.frameMetricsCollector;
    }

    public String getNativeSdkName() {
        return this.nativeSdkName;
    }

    public int getNdkHandlerStrategy() {
        return this.ndkHandlerStrategy.getValue();
    }

    public SentryScreenshotOptions getScreenshot() {
        return this.screenshot;
    }

    public long getStartupCrashDurationThresholdMillis() {
        return 2000L;
    }

    public long getStartupCrashFlushTimeoutMillis() {
        return this.startupCrashFlushTimeoutMillis;
    }

    public boolean isAnrEnabled() {
        return this.anrEnabled;
    }

    public boolean isAnrProfilingEnabled() {
        Double d = this.anrProfilingSampleRate;
        return d != null && d.doubleValue() > 0.0d;
    }

    public boolean isAnrReportInDebug() {
        return this.anrReportInDebug;
    }

    public boolean isAttachAnrThreadDump() {
        return this.attachAnrThreadDump;
    }

    public boolean isAttachScreenshot() {
        return this.attachScreenshot;
    }

    public boolean isAttachViewHierarchy() {
        return this.attachViewHierarchy;
    }

    public boolean isCollectAdditionalContext() {
        return this.collectAdditionalContext;
    }

    public boolean isCollectExternalStorageContext() {
        return this.collectExternalStorageContext;
    }

    public boolean isEnableActivityLifecycleBreadcrumbs() {
        return this.enableActivityLifecycleBreadcrumbs;
    }

    public boolean isEnableActivityLifecycleTracingAutoFinish() {
        return this.enableActivityLifecycleTracingAutoFinish;
    }

    public boolean isEnableAnrFingerprinting() {
        return this.enableAnrFingerprinting;
    }

    public boolean isEnableAppComponentBreadcrumbs() {
        return this.enableAppComponentBreadcrumbs;
    }

    public boolean isEnableAppLifecycleBreadcrumbs() {
        return this.enableAppLifecycleBreadcrumbs;
    }

    public boolean isEnableAutoActivityLifecycleTracing() {
        return this.enableAutoActivityLifecycleTracing;
    }

    public boolean isEnableAutoTraceIdGeneration() {
        return this.enableAutoTraceIdGeneration;
    }

    public boolean isEnableFramesTracking() {
        return this.enableFramesTracking;
    }

    public boolean isEnableNdk() {
        return this.enableNdk;
    }

    public boolean isEnableNetworkEventBreadcrumbs() {
        return this.enableNetworkEventBreadcrumbs;
    }

    public boolean isEnablePerformanceV2() {
        return this.enablePerformanceV2;
    }

    public boolean isEnableRootCheck() {
        return this.enableRootCheck;
    }

    public boolean isEnableScopeSync() {
        return this.enableScopeSync;
    }

    public boolean isEnableSystemEventBreadcrumbs() {
        return this.enableSystemEventBreadcrumbs;
    }

    public boolean isEnableSystemEventBreadcrumbsExtras() {
        return this.enableSystemEventBreadcrumbsExtras;
    }

    public boolean isReportHistoricalAnrs() {
        return this.reportHistoricalAnrs;
    }

    public boolean isReportHistoricalTombstones() {
        return this.reportHistoricalTombstones;
    }

    public boolean isTombstoneEnabled() {
        return this.enableTombstone;
    }

    public void setAnrEnabled(boolean z4) {
        this.anrEnabled = z4;
    }

    public void setAnrProfilingSampleRate(Double d) {
        if (SampleRateUtils.isValidSampleRate(d)) {
            this.anrProfilingSampleRate = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setAnrReportInDebug(boolean z4) {
        this.anrReportInDebug = z4;
    }

    public void setAnrTimeoutIntervalMillis(long j4) {
        this.anrTimeoutIntervalMillis = j4;
    }

    public void setAttachAnrThreadDump(boolean z4) {
        this.attachAnrThreadDump = z4;
    }

    public void setAttachScreenshot(boolean z4) {
        this.attachScreenshot = z4;
    }

    public void setAttachViewHierarchy(boolean z4) {
        this.attachViewHierarchy = z4;
    }

    public void setBeforeScreenshotCaptureCallback(BeforeCaptureCallback beforeCaptureCallback) {
        this.beforeScreenshotCaptureCallback = beforeCaptureCallback;
    }

    public void setBeforeViewHierarchyCaptureCallback(BeforeCaptureCallback beforeCaptureCallback) {
        this.beforeViewHierarchyCaptureCallback = beforeCaptureCallback;
    }

    public void setCollectAdditionalContext(boolean z4) {
        this.collectAdditionalContext = z4;
    }

    public void setCollectExternalStorageContext(boolean z4) {
        this.collectExternalStorageContext = z4;
    }

    public void setDebugImagesLoader(IDebugImagesLoader iDebugImagesLoader) {
        if (iDebugImagesLoader == null) {
            iDebugImagesLoader = NoOpDebugImagesLoader.getInstance();
        }
        this.debugImagesLoader = iDebugImagesLoader;
    }

    public void setEnableActivityLifecycleBreadcrumbs(boolean z4) {
        this.enableActivityLifecycleBreadcrumbs = z4;
    }

    public void setEnableActivityLifecycleTracingAutoFinish(boolean z4) {
        this.enableActivityLifecycleTracingAutoFinish = z4;
    }

    public void setEnableAnrFingerprinting(boolean z4) {
        this.enableAnrFingerprinting = z4;
    }

    public void setEnableAppComponentBreadcrumbs(boolean z4) {
        this.enableAppComponentBreadcrumbs = z4;
    }

    public void setEnableAppLifecycleBreadcrumbs(boolean z4) {
        this.enableAppLifecycleBreadcrumbs = z4;
    }

    public void setEnableAutoActivityLifecycleTracing(boolean z4) {
        this.enableAutoActivityLifecycleTracing = z4;
    }

    public void setEnableAutoTraceIdGeneration(boolean z4) {
        this.enableAutoTraceIdGeneration = z4;
    }

    public void setEnableFramesTracking(boolean z4) {
        this.enableFramesTracking = z4;
    }

    public void setEnableNdk(boolean z4) {
        this.enableNdk = z4;
    }

    public void setEnableNetworkEventBreadcrumbs(boolean z4) {
        this.enableNetworkEventBreadcrumbs = z4;
    }

    public void setEnablePerformanceV2(boolean z4) {
        this.enablePerformanceV2 = z4;
    }

    public void setEnableRootCheck(boolean z4) {
        this.enableRootCheck = z4;
    }

    public void setEnableScopeSync(boolean z4) {
        this.enableScopeSync = z4;
    }

    public void setEnableSystemEventBreadcrumbs(boolean z4) {
        this.enableSystemEventBreadcrumbs = z4;
    }

    public void setEnableSystemEventBreadcrumbsExtras(boolean z4) {
        this.enableSystemEventBreadcrumbsExtras = z4;
    }

    public void setFrameMetricsCollector(SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this.frameMetricsCollector = sentryFrameMetricsCollector;
    }

    public void setNativeHandlerStrategy(NdkHandlerStrategy ndkHandlerStrategy) {
        this.ndkHandlerStrategy = ndkHandlerStrategy;
    }

    public void setNativeSdkName(String str) {
        this.nativeSdkName = str;
    }

    public void setReportHistoricalAnrs(boolean z4) {
        this.reportHistoricalAnrs = z4;
    }

    public void setReportHistoricalTombstones(boolean z4) {
        this.reportHistoricalTombstones = z4;
    }

    public void setStartupCrashFlushTimeoutMillis(long j4) {
        this.startupCrashFlushTimeoutMillis = j4;
    }

    public void setTombstoneEnabled(boolean z4) {
        this.enableTombstone = z4;
    }
}
