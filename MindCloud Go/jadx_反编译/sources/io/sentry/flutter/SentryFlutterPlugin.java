package io.sentry.flutter;

import K3.f;
import K3.i;
import L2.j0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import h3.n;
import h3.o;
import h3.p;
import io.sentry.DateUtils;
import io.sentry.Integration;
import io.sentry.ScopesAdapter;
import io.sentry.SentryDate;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.core.InternalSentrySdk;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.performance.ActivityLifecycleTimeSpan;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.android.replay.Recorder;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.FeatureFlag;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.transport.CurrentDateProvider;
import io.sentry.transport.ICurrentDateProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p018d3.b;
import p042k.W0;
import p097w3.c;
import p100x3.g;
import p100x3.m;
import p100x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class SentryFlutterPlugin implements b, n, p022e3.a {
    public static final Companion Companion = new Companion(null);
    private static final long NATIVE_CRASH_WAIT_TIME = 500;

    @SuppressLint({"StaticFieldLeak"})
    private static WeakReference<Activity> activity;

    @SuppressLint({"StaticFieldLeak"})
    private static Context applicationContext;
    private static Long pluginRegistrationTime;

    @SuppressLint({"StaticFieldLeak"})
    private static ReplayIntegration replay;
    private p channel;
    private Context context;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final void addTimeSpanToMap(TimeSpan timeSpan, Map<String, Object> map) {
            String description;
            if (timeSpan.getStartTimestamp() == null || (description = timeSpan.getDescription()) == null) {
                return;
            }
            map.put(description, r.q(new c("startTimestampMsSinceEpoch", Long.valueOf(timeSpan.getStartTimestampMs())), new c("stopTimestampMsSinceEpoch", Long.valueOf(timeSpan.getProjectedStopTimestampMs()))));
        }

        private final double adjustReplaySizeToBlockSize(double d) {
            double d5 = 16;
            double d6 = d % d5;
            return d6 <= 8.0d ? d - d6 : (d5 - d6) + d;
        }

        private final Map<String, Object> serialize(DebugImage debugImage) {
            return r.q(new c("image_addr", debugImage.getImageAddr()), new c(DebugImage.JsonKeys.IMAGE_SIZE, debugImage.getImageSize()), new c(DebugImage.JsonKeys.CODE_FILE, debugImage.getCodeFile()), new c("type", debugImage.getType()), new c(DebugImage.JsonKeys.DEBUG_ID, debugImage.getDebugId()), new c(DebugImage.JsonKeys.CODE_ID, debugImage.getCodeId()), new c(DebugImage.JsonKeys.DEBUG_FILE, debugImage.getDebugFile()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setupReplay$lambda$0(Integration integration) {
            return integration instanceof ReplayIntegration;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Recorder setupReplay$lambda$1(SafeReplayRecorderCallbacks safeReplayRecorderCallbacks) {
            ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
            i.b(replayIntegration);
            return new SentryFlutterReplayRecorder(safeReplayRecorderCallbacks, replayIntegration);
        }

        public final void crash() throws InterruptedException {
            RuntimeException runtimeException = new RuntimeException("FlutterSentry Native Integration: Sample RuntimeException");
            Thread thread = Looper.getMainLooper().getThread();
            i.d(thread, "getThread(...)");
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = thread.getUncaughtExceptionHandler();
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, runtimeException);
            }
            thread.join(SentryFlutterPlugin.NATIVE_CRASH_WAIT_TIME);
        }

        public final byte[] fetchNativeAppStartAsBytes() {
            AppStartMetrics appStartMetrics = AppStartMetrics.getInstance();
            i.d(appStartMetrics, "getInstance(...)");
            if (!appStartMetrics.isAppLaunchedInForeground() || appStartMetrics.getAppStartTimeSpan().getDurationMs() > 60000) {
                Log.w("Sentry", "Invalid app start data: app not launched in foreground or app start took too long (>60s)");
                return null;
            }
            TimeSpan appStartTimeSpan = appStartMetrics.getAppStartTimeSpan();
            i.d(appStartTimeSpan, "getAppStartTimeSpan(...)");
            SentryDate startTimestamp = appStartTimeSpan.getStartTimestamp();
            boolean z4 = appStartMetrics.getAppStartType() == AppStartMetrics.AppStartType.COLD;
            if (startTimestamp == null) {
                Log.w("Sentry", "App start won't be sent due to missing appStartTime");
                return null;
            }
            c[] cVarArr = {new c("pluginRegistrationTime", SentryFlutterPlugin.pluginRegistrationTime), new c("appStartTime", Double.valueOf(DateUtils.nanosToMillis(startTimestamp.nanoTimestamp()))), new c("isColdStart", Boolean.valueOf(z4))};
            LinkedHashMap linkedHashMap = new LinkedHashMap(r.o(3));
            r.r(linkedHashMap, cVarArr);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            TimeSpan timeSpan = new TimeSpan();
            timeSpan.setDescription("Process Initialization");
            timeSpan.setStartUnixTimeMs(appStartTimeSpan.getStartTimestampMs());
            timeSpan.setStartedAt(appStartTimeSpan.getStartUptimeMs());
            timeSpan.setStoppedAt(appStartMetrics.getClassLoadedUptimeMs());
            addTimeSpanToMap(timeSpan, linkedHashMap2);
            TimeSpan applicationOnCreateTimeSpan = appStartMetrics.getApplicationOnCreateTimeSpan();
            i.d(applicationOnCreateTimeSpan, "getApplicationOnCreateTimeSpan(...)");
            addTimeSpanToMap(applicationOnCreateTimeSpan, linkedHashMap2);
            List<TimeSpan> contentProviderOnCreateTimeSpans = appStartMetrics.getContentProviderOnCreateTimeSpans();
            i.d(contentProviderOnCreateTimeSpans, "getContentProviderOnCreateTimeSpans(...)");
            for (TimeSpan timeSpan2 : contentProviderOnCreateTimeSpans) {
                Companion companion = SentryFlutterPlugin.Companion;
                i.b(timeSpan2);
                companion.addTimeSpanToMap(timeSpan2, linkedHashMap2);
            }
            List<ActivityLifecycleTimeSpan> activityLifecycleTimeSpans = appStartMetrics.getActivityLifecycleTimeSpans();
            i.d(activityLifecycleTimeSpans, "getActivityLifecycleTimeSpans(...)");
            for (ActivityLifecycleTimeSpan activityLifecycleTimeSpan : activityLifecycleTimeSpans) {
                Companion companion2 = SentryFlutterPlugin.Companion;
                TimeSpan onCreate = activityLifecycleTimeSpan.getOnCreate();
                i.d(onCreate, "getOnCreate(...)");
                companion2.addTimeSpanToMap(onCreate, linkedHashMap2);
                TimeSpan onStart = activityLifecycleTimeSpan.getOnStart();
                i.d(onStart, "getOnStart(...)");
                companion2.addTimeSpanToMap(onStart, linkedHashMap2);
            }
            linkedHashMap.put("nativeSpanTimes", linkedHashMap2);
            String string = new JSONObject(linkedHashMap).toString();
            i.d(string, "toString(...)");
            byte[] bytes = string.getBytes(T3.a.f2007a);
            i.d(bytes, "getBytes(...)");
            return bytes;
        }

        public final Context getApplicationContext() {
            return SentryFlutterPlugin.applicationContext;
        }

        public final Integer getDisplayRefreshRate() {
            Activity activity;
            Window window;
            WindowManager windowManager;
            Activity activity2;
            if (Build.VERSION.SDK_INT >= 30) {
                WeakReference weakReference = SentryFlutterPlugin.activity;
                Display display = (weakReference == null || (activity2 = (Activity) weakReference.get()) == null) ? null : activity2.getDisplay();
                if (display != null) {
                    return Integer.valueOf((int) display.getRefreshRate());
                }
            } else {
                WeakReference weakReference2 = SentryFlutterPlugin.activity;
                Display defaultDisplay = (weakReference2 == null || (activity = (Activity) weakReference2.get()) == null || (window = activity.getWindow()) == null || (windowManager = window.getWindowManager()) == null) ? null : windowManager.getDefaultDisplay();
                if (defaultDisplay != null) {
                    return Integer.valueOf((int) defaultDisplay.getRefreshRate());
                }
            }
            return null;
        }

        public final byte[] loadContextsAsBytes() {
            SentryOptions options = ScopesAdapter.getInstance().getOptions();
            i.d(options, "getOptions(...)");
            Context applicationContext = getApplicationContext();
            if ((options instanceof SentryAndroidOptions) && applicationContext != null) {
                Map<String, Object> mapSerializeScope = InternalSentrySdk.serializeScope(applicationContext, (SentryAndroidOptions) options, InternalSentrySdk.getCurrentScope());
                i.d(mapSerializeScope, "serializeScope(...)");
                try {
                    String string = new JSONObject(mapSerializeScope).toString();
                    i.d(string, "toString(...)");
                    byte[] bytes = string.getBytes(T3.a.f2007a);
                    i.d(bytes, "getBytes(...)");
                    return bytes;
                } catch (Exception e5) {
                    Log.e("Sentry", "Failed to serialize scope", e5);
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004f  */
        public final byte[] loadDebugImagesAsBytes(Set<String> set) {
            List<DebugImage> listB;
            List<Map<String, Object>> listSerialize;
            i.e(set, "addresses");
            SentryOptions options = ScopesAdapter.getInstance().getOptions();
            i.c(options, "null cannot be cast to non-null type io.sentry.android.core.SentryAndroidOptions");
            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) options;
            if (set.isEmpty()) {
                List<DebugImage> listLoadDebugImages = sentryAndroidOptions.getDebugImagesLoader().loadDebugImages();
                listSerialize = serialize(listLoadDebugImages != null ? g.B(listLoadDebugImages) : null);
            } else {
                Collection collectionLoadDebugImagesForAddresses = sentryAndroidOptions.getDebugImagesLoader().loadDebugImagesForAddresses(set);
                if (collectionLoadDebugImagesForAddresses == null) {
                    listB = null;
                } else {
                    if (collectionLoadDebugImagesForAddresses.isEmpty()) {
                        collectionLoadDebugImagesForAddresses = sentryAndroidOptions.getDebugImagesLoader().loadDebugImages();
                    }
                    if (collectionLoadDebugImagesForAddresses != null) {
                        listB = g.B(collectionLoadDebugImagesForAddresses);
                    } else {
                        listB = null;
                    }
                }
                listSerialize = serialize(listB);
            }
            try {
                String string = new JSONArray((Collection) listSerialize).toString();
                i.d(string, "toString(...)");
                byte[] bytes = string.getBytes(T3.a.f2007a);
                i.d(bytes, "getBytes(...)");
                return bytes;
            } catch (Exception e5) {
                Log.e("Sentry", "Failed to serialize debug images", e5);
                return null;
            }
        }

        public final ReplayIntegration privateSentryGetReplayIntegration() {
            return SentryFlutterPlugin.replay;
        }

        public final void setupReplay(SentryAndroidOptions sentryAndroidOptions, ReplayRecorderCallbacks replayRecorderCallbacks) {
            i.e(sentryAndroidOptions, RRWebOptionsEvent.EVENT_TAG);
            tearDownReplayIntegration();
            List<Integration> integrations = sentryAndroidOptions.getIntegrations();
            i.d(integrations, "getIntegrations(...)");
            m.q(integrations, new j0(3));
            SentryReplayOptions sessionReplay = sentryAndroidOptions.getSessionReplay();
            i.d(sessionReplay, "getSessionReplay(...)");
            if ((!sessionReplay.isSessionReplayEnabled() && !sessionReplay.isSessionReplayForErrorsEnabled()) || replayRecorderCallbacks == null) {
                sentryAndroidOptions.setReplayController(null);
                return;
            }
            Context context = SentryFlutterPlugin.applicationContext;
            if (context == null) {
                Log.w("Sentry", "setupReplay called before applicationContext initialized");
                return;
            }
            SafeReplayRecorderCallbacks safeReplayRecorderCallbacks = new SafeReplayRecorderCallbacks(replayRecorderCallbacks);
            Context applicationContext = context.getApplicationContext();
            i.d(applicationContext, "getApplicationContext(...)");
            ICurrentDateProvider currentDateProvider = CurrentDateProvider.getInstance();
            i.d(currentDateProvider, "getInstance(...)");
            SentryFlutterPlugin.replay = new ReplayIntegration(applicationContext, currentDateProvider, new J2.a(5, safeReplayRecorderCallbacks), null);
            ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
            i.b(replayIntegration);
            replayIntegration.setBreadcrumbConverter(new SentryFlutterReplayBreadcrumbConverter());
            ReplayIntegration replayIntegration2 = SentryFlutterPlugin.replay;
            i.b(replayIntegration2);
            sentryAndroidOptions.addIntegration(replayIntegration2);
            sentryAndroidOptions.setReplayController(SentryFlutterPlugin.replay);
        }

        public final void tearDownReplayIntegration() {
            SafeReplayRecorderCallbacks.Companion.bumpGeneration();
            try {
                ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
                if (replayIntegration != null) {
                    replayIntegration.close();
                }
            } catch (Exception e5) {
                Log.w("Sentry", "Failed to close existing ReplayIntegration", e5);
            } finally {
                SentryFlutterPlugin.replay = null;
            }
        }

        private Companion() {
        }

        private final List<Map<String, Object>> serialize(List<DebugImage> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(p100x3.i.p(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SentryFlutterPlugin.Companion.serialize((DebugImage) it.next()));
            }
            return arrayList;
        }
    }

    private final void closeNativeSdk(o oVar) {
        ScopesAdapter.getInstance().close();
        oVar.c("");
    }

    public static final void crash() throws InterruptedException {
        Companion.crash();
    }

    public static final byte[] fetchNativeAppStartAsBytes() {
        return Companion.fetchNativeAppStartAsBytes();
    }

    public static final Context getApplicationContext() {
        return Companion.getApplicationContext();
    }

    public static final Integer getDisplayRefreshRate() {
        return Companion.getDisplayRefreshRate();
    }

    public static final byte[] loadContextsAsBytes() {
        return Companion.loadContextsAsBytes();
    }

    public static final byte[] loadDebugImagesAsBytes(Set<String> set) {
        return Companion.loadDebugImagesAsBytes(set);
    }

    public static final ReplayIntegration privateSentryGetReplayIntegration() {
        return Companion.privateSentryGetReplayIntegration();
    }

    public static final void setupReplay(SentryAndroidOptions sentryAndroidOptions, ReplayRecorderCallbacks replayRecorderCallbacks) {
        Companion.setupReplay(sentryAndroidOptions, replayRecorderCallbacks);
    }

    @Override // p022e3.a
    public void onAttachedToActivity(p022e3.b bVar) {
        i.e(bVar, "binding");
        activity = new WeakReference<>((Activity) ((W0) bVar).f7003k);
    }

    @Override // p018d3.b
    public void onAttachedToEngine(p018d3.a aVar) {
        i.e(aVar, "flutterPluginBinding");
        pluginRegistrationTime = Long.valueOf(System.currentTimeMillis());
        Context context = aVar.f5010a;
        i.d(context, "getApplicationContext(...)");
        this.context = context;
        applicationContext = context;
        p pVar = new p(aVar.f5011b, "sentry_flutter");
        this.channel = pVar;
        pVar.b(this);
    }

    @Override // p022e3.a
    public void onDetachedFromActivity() {
        activity = null;
    }

    @Override // p022e3.a
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // p018d3.b
    public void onDetachedFromEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        if (this.channel == null) {
            return;
        }
        Companion.tearDownReplayIntegration();
        p pVar = this.channel;
        if (pVar == null) {
            i.g("channel");
            throw null;
        }
        pVar.b(null);
        applicationContext = null;
    }

    @Override // h3.n
    public void onMethodCall(h3.m mVar, o oVar) {
        i.e(mVar, "call");
        i.e(oVar, FeatureFlag.JsonKeys.RESULT);
        if (i.a(mVar.f5976a, "closeNativeSdk")) {
            closeNativeSdk(oVar);
        } else {
            oVar.a();
        }
    }

    @Override // p022e3.a
    public void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        i.e(bVar, "binding");
    }
}
