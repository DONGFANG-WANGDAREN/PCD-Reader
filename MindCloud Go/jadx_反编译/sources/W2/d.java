package W2;

import L2.C0057h;
import L2.C0070v;
import L2.C0071w;
import L2.C0072x;
import L2.C0073y;
import L2.Y;
import L2.f0;
import L2.i0;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSpecifier;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.textservice.TextServicesManager;
import android.window.OnBackInvokedCallback;
import com.example.mindcloudgo.UsbBridge;
import com.mindcloudgo.go.DeviceConnectionService;
import com.mindcloudgo.go.MainActivity;
import com.mindcloudgo.go.McgNative;
import com.mindcloudgo.go.OdinCaptureService;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.D;
import io.sentry.HttpStatusCodeRange;
import io.sentry.ProfilingTraceData;
import io.sentry.SentryLogEvent;
import io.sentry.metrics.MetricsBatchProcessor;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends Activity implements f, androidx.lifecycle.q {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f2605o = View.generateViewId();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2606k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f2607l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.s f2608m;
    public final OnBackInvokedCallback n;

    public d() {
        int i4 = Build.VERSION.SDK_INT;
        this.n = i4 < 33 ? null : i4 >= 34 ? new c(this) : new b(0, this);
        this.f2608m = new androidx.lifecycle.s(this);
    }

    @Override // androidx.lifecycle.q
    public final androidx.lifecycle.s b() {
        return this.f2608m;
    }

    public final String c() {
        String dataString;
        if ((getApplicationInfo().flags & 2) == 0 || !"android.intent.action.RUN".equals(getIntent().getAction()) || (dataString = getIntent().getDataString()) == null) {
            return null;
        }
        return dataString;
    }

    public final String d() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    public final String e() {
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundleG = g();
            String string = bundleG != null ? bundleG.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : SentryThread.JsonKeys.MAIN;
        } catch (PackageManager.NameNotFoundException unused) {
            return SentryThread.JsonKeys.MAIN;
        }
    }

    public final String f() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle bundleG = g();
            if (bundleG != null) {
                return bundleG.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle g() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    public final void h(boolean z4) {
        if (z4 && !this.f2606k) {
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.n);
                this.f2606k = true;
                return;
            }
            return;
        }
        if (z4 || !this.f2606k || Build.VERSION.SDK_INT < 33) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n);
        this.f2606k = false;
    }

    public final boolean i() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        return (d() != null || this.f2607l.f2615f) ? booleanExtra : getIntent().getBooleanExtra("destroy_engine_with_activity", true);
    }

    public final boolean j() {
        if (getIntent().hasExtra("enable_state_restoration")) {
            return getIntent().getBooleanExtra("enable_state_restoration", false);
        }
        return d() == null;
    }

    public final boolean k(String str) {
        g gVar = this.f2607l;
        if (gVar == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        }
        if (gVar.f2616h) {
            return true;
        }
        Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
        return false;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i4, int i5, Intent intent) {
        if (!k("onActivityResult")) {
            return;
        }
        g gVar = this.f2607l;
        gVar.c();
        if (gVar.f2612b == null) {
            Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        Objects.toString(intent);
        X2.d dVar = gVar.f2612b.d;
        if (!dVar.f()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
            return;
        }
        p092v3.a.b("FlutterEngineConnectionRegistry#onActivityResult");
        try {
            W0 w4 = (W0) dVar.f2934h;
            w4.getClass();
            Iterator it = new HashSet((HashSet) w4.n).iterator();
            while (true) {
                boolean z4 = false;
                while (true) {
                    if (!it.hasNext()) {
                        Trace.endSection();
                        return;
                    } else if (((h3.r) it.next()).a(i4, i5, intent) || z4) {
                        z4 = true;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (k("onBackPressed")) {
            g gVar = this.f2607l;
            gVar.c();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                cVar.f2916i.f5658a.a("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:229:0x0795  */
    /* JADX WARN: Code duplicated, block: B:236:0x0842  */
    /* JADX WARN: Code duplicated, block: B:239:0x0848  */
    /* JADX WARN: Code duplicated, block: B:241:0x084d  */
    /* JADX WARN: Code duplicated, block: B:245:0x08a7 A[LOOP:1: B:243:0x08a1->B:245:0x08a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:249:0x08bc A[LOOP:2: B:247:0x08b6->B:249:0x08bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x08d1 A[LOOP:3: B:251:0x08cb->B:253:0x08d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:257:0x08ec A[LOOP:4: B:255:0x08e6->B:257:0x08ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:260:0x0900 A[LOOP:5: B:258:0x08fa->B:260:0x0900, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x0918  */
    /* JADX WARN: Code duplicated, block: B:265:0x091c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0947  */
    /* JADX WARN: Type inference failed for: r8v49, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String strC;
        byte[] byteArray;
        io.flutter.embedding.engine.renderer.j jVar;
        boolean zIsEnabled;
        io.flutter.plugin.platform.s sVar;
        SparseArray sparseArray;
        SparseArray sparseArray2;
        SparseArray sparseArray3;
        int i4;
        int i5;
        int i6;
        io.flutter.plugin.platform.r rVar;
        SparseArray sparseArray4;
        SparseArray sparseArray5;
        int i7;
        Iterator it;
        boolean z4;
        int i8;
        try {
            Bundle bundleG = g();
            if (bundleG != null && (i8 = bundleG.getInt("io.flutter.embedding.android.NormalTheme", -1)) != -1) {
                setTheme(i8);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.");
        }
        super.onCreate(bundle);
        if (bundle != null) {
            h(bundle.getBoolean("enableOnBackInvokedCallbackState"));
        }
        g gVar = new g(this);
        this.f2607l = gVar;
        gVar.c();
        final int i9 = 1;
        final int i10 = 0;
        if (gVar.f2612b == null) {
            String strD = gVar.f2611a.d();
            if (strD != null) {
                if (X2.j.f2958c == null) {
                    X2.j.f2958c = new X2.j(1);
                }
                X2.c cVar = (X2.c) X2.j.f2958c.f2959a.get(strD);
                gVar.f2612b = cVar;
                gVar.f2615f = true;
                if (cVar == null) {
                    throw new IllegalStateException(p066q.a.d("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '", strD, "'"));
                }
            } else {
                gVar.f2611a.getClass();
                gVar.f2612b = null;
                String stringExtra = gVar.f2611a.getIntent().getStringExtra("cached_engine_group_id");
                if (stringExtra != null) {
                    if (X2.j.f2957b == null) {
                        synchronized (X2.j.class) {
                            try {
                                if (X2.j.f2957b == null) {
                                    X2.j.f2957b = new X2.j(0);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    X2.i iVar = (X2.i) X2.j.f2957b.f2959a.get(stringExtra);
                    if (iVar == null) {
                        throw new IllegalStateException(p066q.a.d("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: '", stringExtra, "'"));
                    }
                    d dVar = gVar.f2611a;
                    dVar.getClass();
                    X2.h hVar = new X2.h(dVar);
                    gVar.a(hVar);
                    gVar.f2612b = iVar.a(hVar);
                    gVar.f2615f = false;
                } else {
                    d dVar2 = gVar.f2611a;
                    dVar2.getClass();
                    Intent intent = dVar2.getIntent();
                    if (intent.getExtras() != null) {
                        for (String str : intent.getExtras().keySet()) {
                            X2.e eVarA = X2.f.a(str);
                            if (eVarA == null) {
                                eVarA = X2.f.a("--".concat(str));
                            }
                            if (eVarA == null) {
                                eVarA = X2.f.a("--" + str + "=");
                            }
                            if (eVarA != null) {
                                break;
                            }
                        }
                    }
                    d dVar3 = gVar.f2611a;
                    dVar3.getClass();
                    Intent intent2 = gVar.f2611a.getIntent();
                    ArrayList arrayList = new ArrayList();
                    if (intent2.getBooleanExtra("trace-startup", false)) {
                        arrayList.add("--trace-startup");
                    }
                    if (intent2.getBooleanExtra("start-paused", false)) {
                        arrayList.add("--start-paused");
                    }
                    int intExtra = intent2.getIntExtra("vm-service-port", 0);
                    if (intExtra > 0) {
                        arrayList.add("--vm-service-port=" + intExtra);
                    }
                    if (intent2.getBooleanExtra("disable-service-auth-codes", false)) {
                        arrayList.add("--disable-service-auth-codes");
                    }
                    if (intent2.getBooleanExtra("endless-trace-buffer", false)) {
                        arrayList.add("--endless-trace-buffer");
                    }
                    if (intent2.getBooleanExtra("use-test-fonts", false)) {
                        arrayList.add("--use-test-fonts");
                    }
                    if (intent2.getBooleanExtra("enable-dart-profiling", false)) {
                        arrayList.add("--enable-dart-profiling");
                    }
                    if (intent2.getBooleanExtra("profile-startup", false)) {
                        arrayList.add("--profile-startup");
                    }
                    if (intent2.getBooleanExtra("enable-software-rendering", false)) {
                        arrayList.add("--enable-software-rendering");
                    }
                    if (intent2.getBooleanExtra("skia-deterministic-rendering", false)) {
                        arrayList.add("--skia-deterministic-rendering");
                    }
                    if (intent2.getBooleanExtra("trace-skia", false)) {
                        arrayList.add("--trace-skia");
                    }
                    String stringExtra2 = intent2.getStringExtra("trace-skia-allowlist");
                    if (stringExtra2 != null) {
                        arrayList.add("--trace-skia-allowlist=".concat(stringExtra2));
                    }
                    if (intent2.getBooleanExtra("trace-systrace", false)) {
                        arrayList.add("--trace-systrace");
                    }
                    if (intent2.hasExtra("trace-to-file")) {
                        arrayList.add("--trace-to-file=" + intent2.getStringExtra("trace-to-file"));
                    }
                    if (intent2.hasExtra("profile-microtasks")) {
                        arrayList.add("--profile-microtasks");
                    }
                    if (intent2.hasExtra("enable-impeller")) {
                        if (intent2.getBooleanExtra("enable-impeller", false)) {
                            arrayList.add("--enable-impeller=true");
                        } else {
                            arrayList.add("--enable-impeller=false");
                        }
                    }
                    if (intent2.getBooleanExtra("enable-flutter-gpu", false)) {
                        arrayList.add("--enable-flutter-gpu");
                    }
                    if (intent2.getBooleanExtra("enable-vulkan-validation", false)) {
                        arrayList.add("--enable-vulkan-validation");
                    }
                    if (intent2.hasExtra("enable-hcpp-and-surface-control")) {
                        if (intent2.getBooleanExtra("enable-hcpp-and-surface-control", false)) {
                            arrayList.add("--enable-hcpp-and-surface-control=true");
                        } else {
                            arrayList.add("--enable-hcpp-and-surface-control=false");
                        }
                    }
                    if (intent2.getBooleanExtra("dump-skp-on-shader-compilation", false)) {
                        arrayList.add("--dump-skp-on-shader-compilation");
                    }
                    if (intent2.getBooleanExtra("cache-sksl", false)) {
                        arrayList.add("--cache-sksl");
                    }
                    if (intent2.getBooleanExtra("purge-persistent-cache", false)) {
                        arrayList.add("--purge-persistent-cache");
                    }
                    if (intent2.getBooleanExtra("verbose-logging", false)) {
                        arrayList.add("--verbose-logging");
                    }
                    if (intent2.getBooleanExtra("test-flag", false)) {
                        arrayList.add("--test-flag");
                    }
                    if (intent2.hasExtra("dart-flags")) {
                        arrayList.add("--dart-flags=" + intent2.getStringExtra("dart-flags"));
                    }
                    HashSet hashSet = new HashSet(arrayList);
                    X2.i iVar2 = new X2.i(dVar3, (String[]) hashSet.toArray(new String[hashSet.size()]));
                    d dVar4 = gVar.f2611a;
                    dVar4.getClass();
                    X2.h hVar2 = new X2.h(dVar4);
                    hVar2.f2951k = false;
                    hVar2.f2952l = gVar.f2611a.j();
                    gVar.a(hVar2);
                    gVar.f2612b = iVar2.a(hVar2);
                    gVar.f2615f = false;
                }
            }
        }
        gVar.f2611a.getClass();
        X2.d dVar5 = gVar.f2612b.d;
        androidx.lifecycle.s sVar2 = gVar.f2611a.f2608m;
        dVar5.getClass();
        p092v3.a.b("FlutterEngineConnectionRegistry#attachToActivity");
        try {
            g gVar2 = (g) dVar5.g;
            if (gVar2 != null) {
                gVar2.b();
            }
            dVar5.e();
            dVar5.g = gVar;
            d dVar6 = gVar.f2611a;
            dVar6.getClass();
            dVar5.b(dVar6, sVar2);
            Trace.endSection();
            d dVar7 = gVar.f2611a;
            dVar7.getClass();
            d dVar8 = gVar.f2611a;
            X2.c cVar2 = gVar.f2612b;
            dVar8.getClass();
            gVar.d = new io.flutter.plugin.platform.f(dVar8, cVar2.f2919l, dVar8);
            d dVar9 = gVar.f2611a;
            X2.c cVar3 = gVar.f2612b;
            dVar9.getClass();
            int i11 = f2605o;
            p004a3.b bVar = cVar3.n;
            p011c0.k kVar = new p011c0.k();
            kVar.f4442l = dVar7;
            kVar.f4441k = i11;
            kVar.f4443m = bVar;
            bVar.f3376l = kVar;
            gVar.f2614e = kVar;
            d dVar10 = gVar.f2611a;
            X2.c cVar4 = gVar.f2612b;
            final MainActivity mainActivity = (MainActivity) dVar10;
            mainActivity.getClass();
            K3.i.e(cVar4, "flutterEngine");
            if (!mainActivity.f2607l.f2615f) {
                V.i.A(cVar4);
            }
            i0 i0Var = i0.f1096a;
            Context applicationContext = mainActivity.getApplicationContext();
            K3.i.d(applicationContext, "getApplicationContext(...)");
            applicationContext.getApplicationContext();
            boolean z5 = i0.f1094C != null;
            i0.f1094C = mainActivity;
            if (!i0.g || (!z5 && !i0.c())) {
                ReentrantReadWriteLock reentrantReadWriteLock = i0.d;
                ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i12 = 0; i12 < readHoldCount; i12++) {
                    lock.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    if (i0.g && !z5) {
                        i0 i0Var2 = i0.f1096a;
                        if (!i0.c()) {
                            McgNative.nativeDestroy();
                            i0.g = false;
                        }
                    }
                    if (!i0.g) {
                        McgNative.nativeCreate();
                        i0.g = true;
                    }
                    for (int i13 = 0; i13 < readHoldCount; i13++) {
                        lock.lock();
                    }
                    writeLock.unlock();
                } catch (Throwable th2) {
                    while (i10 < readHoldCount) {
                        lock.lock();
                        i10++;
                    }
                    writeLock.unlock();
                    throw th2;
                }
            }
            mainActivity.f4662p = true;
            UsbBridge.init();
            new h3.p(cVar4.f2912c.f3136o, "com.mindcloudgo.go/odin").b(new h3.n() { // from class: L2.J
                /* JADX WARN: Code duplicated, block: B:475:0x0856  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                private final void a(h3.m mVar, h3.o oVar) {
                    Object objE;
                    Object objE2;
                    String str2;
                    Boolean bool;
                    Object objE3;
                    LinkedHashMap linkedHashMap;
                    Set<Map.Entry> setEntrySet;
                    String string;
                    String string2;
                    final X x;
                    final MainActivity mainActivity2 = mainActivity;
                    MainActivity.Companion companion = MainActivity.f4623n0;
                    K3.i.e(mVar, "call");
                    String str3 = mVar.f5976a;
                    if (str3 != null) {
                        boolean zBooleanValue = false;
                        switch (str3.hashCode()) {
                            case -2096263152:
                                if (str3.equals("stopForegroundService")) {
                                    mainActivity2.stopService(new Intent(mainActivity2, (Class<?>) DeviceConnectionService.class));
                                    ((M2.f) oVar).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case -1822313338:
                                if (str3.equals("restoreUploadNetworkBinding")) {
                                    ConnectivityManager connectivityManager = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    K3.i.b(connectivityManager);
                                    Integer num = (Integer) mVar.a("id");
                                    synchronized (mainActivity2) {
                                        X x4 = mainActivity2.f4640R;
                                        if (x4 == null) {
                                            str2 = "superseded";
                                        } else {
                                            int i14 = x4.f1028a;
                                            if (num != null && i14 == num.intValue()) {
                                                mainActivity2.f4640R = null;
                                                try {
                                                    objE = Boolean.valueOf(connectivityManager.bindProcessToNetwork(x4.f1029b));
                                                } catch (Throwable th3) {
                                                    objE = p095w1.g.e(th3);
                                                }
                                                Object obj = Boolean.FALSE;
                                                if (objE instanceof p097w3.d) {
                                                    objE = obj;
                                                }
                                                if (((Boolean) objE).booleanValue()) {
                                                    str2 = "restored";
                                                } else if (x4.f1029b != null) {
                                                    try {
                                                        objE2 = Boolean.valueOf(connectivityManager.bindProcessToNetwork(null));
                                                    } catch (Throwable th4) {
                                                        objE2 = p095w1.g.e(th4);
                                                    }
                                                    Object obj2 = Boolean.FALSE;
                                                    if (objE2 instanceof p097w3.d) {
                                                        objE2 = obj2;
                                                    }
                                                    if (((Boolean) objE2).booleanValue()) {
                                                        str2 = "default";
                                                    } else {
                                                        str2 = "failed";
                                                    }
                                                } else {
                                                    str2 = "failed";
                                                }
                                            } else {
                                                str2 = "superseded";
                                            }
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar).c(str2);
                                    return;
                                }
                                break;
                            case -1559734937:
                                if (str3.equals("isHuaweiDevice")) {
                                    String lowerCase = (Build.BRAND + " " + Build.MANUFACTURER).toLowerCase(Locale.ROOT);
                                    K3.i.d(lowerCase, "toLowerCase(...)");
                                    ((M2.f) oVar).c(Boolean.valueOf(T3.o.R(lowerCase, "huawei", false) || T3.o.R(lowerCase, "honor", false)));
                                    return;
                                }
                                break;
                            case -1555293673:
                                if (str3.equals("bindProcessToCellular")) {
                                    final M2.f fVar = (M2.f) oVar;
                                    p093w.k.k(null, new J3.a() { // from class: L2.r
                                        @Override // J3.a
                                        public final Object invoke() {
                                            boolean zC;
                                            MainActivity mainActivity3 = mainActivity2;
                                            M2.f fVar2 = fVar;
                                            W0 w4 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w4 == null) {
                                                w4 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w4;
                                            }
                                            if (w4.n(5000L)) {
                                                synchronized (mainActivity3) {
                                                    MainActivity.Companion companion2 = MainActivity.f4623n0;
                                                    zC = w4.c();
                                                    if (zC) {
                                                        mainActivity3.f4640R = null;
                                                    }
                                                }
                                                handler.post(new I(fVar2, zC, 3));
                                            } else {
                                                handler.post(new K(fVar2, 0));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case -1191468605:
                                if (str3.equals("getAvailableStorageGB")) {
                                    try {
                                        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                        ((M2.f) oVar).c(Double.valueOf((statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1.073741824E9d));
                                        return;
                                    } catch (Exception unused2) {
                                        ((M2.f) oVar).c(null);
                                        return;
                                    }
                                }
                                break;
                            case -1154065019:
                                if (str3.equals("hasCellularInternet")) {
                                    Object systemService = mainActivity2.getSystemService("connectivity");
                                    K3.i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                    ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService;
                                    Network[] allNetworks = connectivityManager2.getAllNetworks();
                                    K3.i.d(allNetworks, "getAllNetworks(...)");
                                    for (Network network : allNetworks) {
                                        NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(network);
                                        if (networkCapabilities != null && networkCapabilities.hasTransport(0) && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
                                            zBooleanValue = true;
                                            ((M2.f) oVar).c(Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                    }
                                    ((M2.f) oVar).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case -1131196862:
                                if (str3.equals("bindProcessToWifi")) {
                                    W0 w4 = mainActivity2.f4635M;
                                    if (w4 == null) {
                                        w4 = new W0(mainActivity2, 3);
                                        mainActivity2.f4635M = w4;
                                    }
                                    J2.a aVar = new J2.a(2, w4);
                                    synchronized (mainActivity2) {
                                        bool = (Boolean) aVar.invoke();
                                        if (bool.booleanValue()) {
                                            mainActivity2.f4640R = null;
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar).c(bool);
                                    return;
                                }
                                break;
                            case -1115092550:
                                if (str3.equals("connectToWifi")) {
                                    String str4 = (String) mVar.a("ssid");
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    String str5 = str4;
                                    String str6 = (String) mVar.a("password");
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    String str7 = str6;
                                    if (Build.VERSION.SDK_INT < 29 || str5.length() == 0) {
                                        ((M2.f) oVar).c(Boolean.FALSE);
                                        return;
                                    }
                                    final ConnectivityManager connectivityManager3 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    Network network2 = mainActivity2.f4637O;
                                    if (network2 != null && K3.i.a(mainActivity2.f4638P, str5)) {
                                        try {
                                            objE3 = connectivityManager3.getNetworkCapabilities(network2);
                                        } catch (Throwable th5) {
                                            objE3 = p095w1.g.e(th5);
                                        }
                                        if (objE3 instanceof p097w3.d) {
                                            objE3 = null;
                                        }
                                        NetworkCapabilities networkCapabilities2 = (NetworkCapabilities) objE3;
                                        if (networkCapabilities2 != null && networkCapabilities2.hasTransport(1)) {
                                            synchronized (mainActivity2) {
                                                if (connectivityManager3.bindProcessToNetwork(network2)) {
                                                    mainActivity2.f4640R = null;
                                                }
                                                break;
                                            }
                                            ((M2.f) oVar).c(Boolean.TRUE);
                                            return;
                                        }
                                    }
                                    Network network3 = mainActivity2.f4637O;
                                    if (network3 != null && K3.i.a(connectivityManager3.getBoundNetworkForProcess(), network3)) {
                                        synchronized (mainActivity2) {
                                            if (connectivityManager3.bindProcessToNetwork(null)) {
                                                mainActivity2.f4640R = null;
                                            }
                                        }
                                    }
                                    Z z6 = mainActivity2.f4636N;
                                    if (z6 != null) {
                                        try {
                                            connectivityManager3.unregisterNetworkCallback(z6);
                                        } catch (Throwable th6) {
                                            p095w1.g.e(th6);
                                        }
                                    }
                                    mainActivity2.f4636N = null;
                                    mainActivity2.f4637O = null;
                                    mainActivity2.f4638P = null;
                                    WifiNetworkSpecifier.Builder ssid = E.L.c().setSsid(str5);
                                    K3.i.d(ssid, "setSsid(...)");
                                    if (str7.length() > 0) {
                                        ssid.setWpa2Passphrase(str7);
                                    }
                                    final NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).removeCapability(12).setNetworkSpecifier(AbstractC0061l.n(ssid.build())).build();
                                    final K3.o oVar2 = new K3.o();
                                    final M2.f fVar2 = (M2.f) oVar;
                                    final Z z7 = new Z(network3, mainActivity2, str5, connectivityManager3, oVar2, fVar2);
                                    mainActivity2.f4636N = z7;
                                    Runnable runnable = new Runnable() { // from class: L2.Q
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ConnectivityManager connectivityManager4 = connectivityManager3;
                                            NetworkRequest networkRequest = networkRequestBuild;
                                            MainActivity mainActivity3 = mainActivity2;
                                            Z z8 = mainActivity3.f4636N;
                                            Z z9 = z7;
                                            if (z8 != z9) {
                                                return;
                                            }
                                            try {
                                                connectivityManager4.requestNetwork(networkRequest, z9);
                                            } catch (RuntimeException e5) {
                                                mainActivity3.f4636N = null;
                                                mainActivity3.f4637O = null;
                                                mainActivity3.f4638P = null;
                                                K3.o oVar3 = oVar2;
                                                if (oVar3.f897k) {
                                                    return;
                                                }
                                                oVar3.f897k = true;
                                                fVar2.b("WIFI_REQUEST_FAILED", e5.getMessage(), null);
                                            }
                                        }
                                    };
                                    if (network3 != null) {
                                        mainActivity2.f4639Q.postDelayed(runnable, 350L);
                                        return;
                                    } else {
                                        runnable.run();
                                        return;
                                    }
                                }
                                break;
                            case -968171806:
                                if (str3.equals("isWifiEnabled")) {
                                    Object systemService2 = mainActivity2.getApplicationContext().getSystemService("wifi");
                                    WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
                                    if (wifiManager != null && wifiManager.isWifiEnabled()) {
                                        zBooleanValue = true;
                                    }
                                    ((M2.f) oVar).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case -903509049:
                                if (str3.equals("openBluetoothSettings")) {
                                    mainActivity2.getClass();
                                    for (Intent intent3 : p100x3.f.q(new Intent[]{new Intent("android.settings.BLUETOOTH_SETTINGS"), new Intent("android.settings.WIRELESS_SETTINGS")})) {
                                        try {
                                            mainActivity2.startActivity(intent3);
                                            ((M2.f) oVar).c(Boolean.TRUE);
                                            return;
                                        } catch (Exception e5) {
                                            Log.w("MCG_MainActivity", "无法打开蓝牙设置页面: " + intent3, e5);
                                        }
                                    }
                                    ((M2.f) oVar).c(Boolean.FALSE);
                                    return;
                                }
                                break;
                            case -608175086:
                                if (str3.equals("cellularDownload")) {
                                    String str8 = (String) mVar.a("url");
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    final String str9 = str8;
                                    String str10 = (String) mVar.a("filePath");
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    final String str11 = str10;
                                    Map map = (Map) mVar.a("headers");
                                    if (map == null) {
                                        map = p100x3.p.f9258k;
                                    }
                                    final Map map2 = map;
                                    Integer num2 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue = num2 != null ? num2.intValue() : 600000;
                                    final M2.f fVar3 = (M2.f) oVar;
                                    p093w.k.k(null, new J3.a() { // from class: L2.p
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r10v0 */
                                        /* JADX WARN: Type inference failed for: r10v1 */
                                        /* JADX WARN: Type inference failed for: r10v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str12 = str11;
                                            Map map3 = map2;
                                            int i15 = iIntValue;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w5 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w5 == null) {
                                                w5 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w5;
                                            }
                                            boolean zN = w5.n(5000L);
                                            M2.f fVar4 = fVar3;
                                            if (zN) {
                                                Network network4 = (Network) w5.n;
                                                String str13 = str9;
                                                ?? r10 = 0;
                                                try {
                                                    if (network4 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法下载: ".concat(str13));
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network4.openConnection(new URL(str13));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("GET");
                                                                httpURLConnection.setConnectTimeout(i15);
                                                                httpURLConnection.setReadTimeout(i15);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry : map3.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                }
                                                                int responseCode = httpURLConnection.getResponseCode();
                                                                if (200 > responseCode || responseCode >= 300) {
                                                                    InputStream errorStream = httpURLConnection.getErrorStream();
                                                                    if (errorStream != null) {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, T3.a.f2007a), 8192);
                                                                        try {
                                                                            strW = p000a.a.W(bufferedReader);
                                                                            bufferedReader.close();
                                                                        } catch (Throwable th7) {
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th8) {
                                                                                k2.a.i(bufferedReader, th7);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strW = null;
                                                                    }
                                                                    Log.e("CellularSocketHelper", "蜂窝下载失败: " + str13 + ", code=" + responseCode);
                                                                    if (strW == null) {
                                                                        strW = "HTTP " + responseCode;
                                                                    }
                                                                    c0053d = new C0053d(responseCode, null, strW, false);
                                                                } else {
                                                                    File file = new File(str12);
                                                                    File parentFile = file.getParentFile();
                                                                    if (parentFile != null && !parentFile.exists()) {
                                                                        parentFile.mkdirs();
                                                                    }
                                                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                                    try {
                                                                        try {
                                                                            byte[] bArr = new byte[8192];
                                                                            while (true) {
                                                                                int i16 = bufferedInputStream.read(bArr);
                                                                                if (i16 == -1) {
                                                                                    break;
                                                                                }
                                                                                fileOutputStream.write(bArr, 0, i16);
                                                                                try {
                                                                                    throw th;
                                                                                } catch (Throwable th9) {
                                                                                    k2.a.i(fileOutputStream, th);
                                                                                    throw th9;
                                                                                }
                                                                            }
                                                                            fileOutputStream.flush();
                                                                            bufferedInputStream.close();
                                                                            fileOutputStream.close();
                                                                            Log.i("CellularSocketHelper", "蜂窝下载完成: " + str13 + " -> " + str12);
                                                                            c0053d = new C0053d(responseCode, null, null, true);
                                                                        } catch (Throwable th10) {
                                                                            try {
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                k2.a.i(bufferedInputStream, th10);
                                                                                throw th11;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th12) {
                                                                        throw th12;
                                                                    }
                                                                }
                                                                httpURLConnection.disconnect();
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                Log.e("CellularSocketHelper", "蜂窝下载异常: " + str13, e);
                                                                C0053d c0053d2 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d2;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (r10 != 0) {
                                                                r10.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar4, c0053d, 1));
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r10 = network4;
                                                }
                                            } else {
                                                handler.post(new K(fVar4, 3));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case -454474302:
                                if (str3.equals("openWifiSettings")) {
                                    mainActivity2.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                                    ((M2.f) oVar).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case -208530204:
                                if (str3.equals("cellularHttpGet")) {
                                    String str12 = (String) mVar.a("url");
                                    if (str12 == null) {
                                        str12 = "";
                                    }
                                    final String str13 = str12;
                                    Map map3 = (Map) mVar.a("headers");
                                    if (map3 == null) {
                                        map3 = p100x3.p.f9258k;
                                    }
                                    final Map map4 = map3;
                                    Integer num3 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue2 = num3 != null ? num3.intValue() : 30000;
                                    Boolean bool2 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
                                    final M2.f fVar4 = (M2.f) oVar;
                                    p093w.k.k(null, new J3.a() { // from class: L2.q
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r11v0 */
                                        /* JADX WARN: Type inference failed for: r11v1 */
                                        /* JADX WARN: Type inference failed for: r11v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str14 = str13;
                                            Map map5 = map4;
                                            int i15 = iIntValue2;
                                            boolean z8 = zBooleanValue2;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w5 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w5 == null) {
                                                w5 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w5;
                                            }
                                            boolean zN = w5.n(5000L);
                                            M2.f fVar5 = fVar4;
                                            if (zN) {
                                                Network network4 = (Network) w5.n;
                                                ?? r11 = 0;
                                                try {
                                                    if (network4 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法发送 HTTP 请求");
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network4.openConnection(new URL(str14));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("GET");
                                                                httpURLConnection.setInstanceFollowRedirects(z8);
                                                                httpURLConnection.setConnectTimeout(i15);
                                                                httpURLConnection.setReadTimeout(i15);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry : map5.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                }
                                                                int responseCode = httpURLConnection.getResponseCode();
                                                                if (200 > responseCode || responseCode >= 300) {
                                                                    InputStream errorStream = httpURLConnection.getErrorStream();
                                                                    if (errorStream != null) {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, T3.a.f2007a), 8192);
                                                                        try {
                                                                            String strW2 = p000a.a.W(bufferedReader);
                                                                            bufferedReader.close();
                                                                            strW = strW2;
                                                                        } catch (Throwable th7) {
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th8) {
                                                                                k2.a.i(bufferedReader, th7);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strW = null;
                                                                    }
                                                                } else {
                                                                    InputStream inputStream = httpURLConnection.getInputStream();
                                                                    K3.i.d(inputStream, "getInputStream(...)");
                                                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, T3.a.f2007a), 8192);
                                                                    try {
                                                                        strW = p000a.a.W(bufferedReader2);
                                                                        bufferedReader2.close();
                                                                    } catch (Throwable th9) {
                                                                        try {
                                                                            throw th9;
                                                                        } catch (Throwable th10) {
                                                                            k2.a.i(bufferedReader2, th9);
                                                                            throw th10;
                                                                        }
                                                                    }
                                                                }
                                                                Log.i("CellularSocketHelper", "蜂窝 HTTP GET 完成: " + str14 + ", code=" + responseCode);
                                                                C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                                                                httpURLConnection.disconnect();
                                                                c0053d = c0053d2;
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                Log.e("CellularSocketHelper", "蜂窝 HTTP GET 失败: " + str14, e);
                                                                C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d3;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            if (r11 != 0) {
                                                                r11.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar5, c0053d, 3));
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    r11 = network4;
                                                }
                                            } else {
                                                handler.post(new K(fVar5, 5));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 141465131:
                                if (str3.equals("unbindProcessFromNetwork")) {
                                    ConnectivityManager connectivityManager4 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    synchronized (mainActivity2) {
                                        if (connectivityManager4.bindProcessToNetwork(null)) {
                                            mainActivity2.f4640R = null;
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 192633603:
                                if (str3.equals("cellularMultipartUpload")) {
                                    String str14 = (String) mVar.a("url");
                                    if (str14 == null) {
                                        str14 = "";
                                    }
                                    final String str15 = str14;
                                    Map map5 = (Map) mVar.a("headers");
                                    if (map5 == null) {
                                        map5 = p100x3.p.f9258k;
                                    }
                                    Set<Map.Entry> setEntrySet2 = map5.entrySet();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Map.Entry entry : setEntrySet2) {
                                        Object key = entry.getKey();
                                        Object value = entry.getValue();
                                        String str16 = key instanceof String ? (String) key : null;
                                        p097w3.c cVar5 = (str16 == null || value == null || (string2 = value.toString()) == null) ? null : new p097w3.c(str16, string2);
                                        if (cVar5 != null) {
                                            arrayList2.add(cVar5);
                                        }
                                    }
                                    final Map mapS = p100x3.r.s(arrayList2);
                                    Map map6 = (Map) mVar.a("fields");
                                    if (map6 == null) {
                                        map6 = p100x3.p.f9258k;
                                    }
                                    Set<Map.Entry> setEntrySet3 = map6.entrySet();
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Map.Entry entry2 : setEntrySet3) {
                                        Object key2 = entry2.getKey();
                                        Object value2 = entry2.getValue();
                                        String str17 = key2 instanceof String ? (String) key2 : null;
                                        p097w3.c cVar6 = (str17 == null || value2 == null || (string = value2.toString()) == null) ? null : new p097w3.c(str17, string);
                                        if (cVar6 != null) {
                                            arrayList3.add(cVar6);
                                        }
                                    }
                                    final Map mapS2 = p100x3.r.s(arrayList3);
                                    Iterable iterable = (List) mVar.a("files");
                                    if (iterable == null) {
                                        iterable = p100x3.o.f9257k;
                                    }
                                    final ArrayList arrayList4 = new ArrayList();
                                    for (Object obj3 : iterable) {
                                        Map map7 = obj3 instanceof Map ? (Map) obj3 : null;
                                        if (map7 == null || (setEntrySet = map7.entrySet()) == null) {
                                            linkedHashMap = null;
                                        } else {
                                            int iO = p100x3.r.o(p100x3.i.p(setEntrySet));
                                            if (iO < 16) {
                                                iO = 16;
                                            }
                                            linkedHashMap = new LinkedHashMap(iO);
                                            for (Map.Entry entry3 : setEntrySet) {
                                                linkedHashMap.put(String.valueOf(entry3.getKey()), entry3.getValue());
                                            }
                                        }
                                        if (linkedHashMap != null) {
                                            arrayList4.add(linkedHashMap);
                                        }
                                    }
                                    String str18 = (String) mVar.a("fileField");
                                    if (str18 == null) {
                                        str18 = "files";
                                    }
                                    final String str19 = str18;
                                    Integer num4 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue3 = num4 != null ? num4.intValue() : 300000;
                                    Boolean bool3 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
                                    final M2.f fVar5 = (M2.f) oVar;
                                    p093w.k.k(null, new J3.a() { // from class: L2.o
                                        @Override // J3.a
                                        public final Object invoke() {
                                            MainActivity mainActivity3 = mainActivity2;
                                            String str20 = str15;
                                            ArrayList arrayList5 = arrayList4;
                                            Map map8 = mapS;
                                            Map map9 = mapS2;
                                            String str21 = str19;
                                            int i15 = iIntValue3;
                                            boolean z8 = zBooleanValue3;
                                            M2.f fVar6 = fVar5;
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            try {
                                                W0 w5 = mainActivity3.f4635M;
                                                Handler handler = mainActivity3.f4639Q;
                                                if (w5 == null) {
                                                    w5 = new W0(mainActivity3, 3);
                                                    mainActivity3.f4635M = w5;
                                                }
                                                W0 w6 = w5;
                                                if (w6.n(5000L)) {
                                                    handler.post(new M(fVar6, w6.g(str20, arrayList5, map8, map9, str21, i15, z8), 0));
                                                } else {
                                                    handler.post(new K(fVar6, 2));
                                                }
                                            } catch (Exception e6) {
                                                Log.e("MCG_MainActivity", "蜂窝 multipart 上传调度异常", e6);
                                                mainActivity3.f4639Q.post(new N(fVar6, e6, 0));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 744374049:
                                if (str3.equals("beginUploadNetworkBinding")) {
                                    ConnectivityManager connectivityManager5 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    K3.i.b(connectivityManager5);
                                    synchronized (mainActivity2) {
                                        if (mainActivity2.f4640R != null) {
                                            x = null;
                                        } else {
                                            int i15 = mainActivity2.f4641S + 1;
                                            mainActivity2.f4641S = i15;
                                            x = new X(i15, connectivityManager5.getBoundNetworkForProcess());
                                            mainActivity2.f4640R = x;
                                        }
                                    }
                                    if (x == null) {
                                        ((M2.f) oVar).c(null);
                                        return;
                                    }
                                    if (!K3.i.a(mVar.a("useCellular"), Boolean.TRUE)) {
                                        ((M2.f) oVar).c(mainActivity2.l(x, new J2.a(1, connectivityManager5)));
                                        return;
                                    }
                                    final W0 w5 = mainActivity2.f4635M;
                                    if (w5 == null) {
                                        w5 = new W0(mainActivity2, 3);
                                        mainActivity2.f4635M = w5;
                                    }
                                    final M2.f fVar6 = (M2.f) oVar;
                                    p093w.k.k(null, new J3.a() { // from class: L2.m
                                        @Override // J3.a
                                        public final Object invoke() {
                                            Object objE4;
                                            W0 w6 = w5;
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            try {
                                                objE4 = Boolean.valueOf(w6.n(5000L));
                                            } catch (Throwable th7) {
                                                objE4 = p095w1.g.e(th7);
                                            }
                                            Object obj4 = Boolean.FALSE;
                                            if (objE4 instanceof p097w3.d) {
                                                objE4 = obj4;
                                            }
                                            boolean zBooleanValue4 = ((Boolean) objE4).booleanValue();
                                            MainActivity mainActivity3 = mainActivity2;
                                            mainActivity3.f4639Q.post(new L(fVar6, mainActivity3, x, zBooleanValue4, w6));
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 895730992:
                                if (str3.equals("hasWifiInternet")) {
                                    Object systemService3 = mainActivity2.getSystemService("connectivity");
                                    K3.i.c(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                    ConnectivityManager connectivityManager6 = (ConnectivityManager) systemService3;
                                    Network[] allNetworks2 = connectivityManager6.getAllNetworks();
                                    K3.i.d(allNetworks2, "getAllNetworks(...)");
                                    for (Network network4 : allNetworks2) {
                                        NetworkCapabilities networkCapabilities3 = connectivityManager6.getNetworkCapabilities(network4);
                                        if (networkCapabilities3 != null && networkCapabilities3.hasTransport(1) && networkCapabilities3.hasCapability(12) && networkCapabilities3.hasCapability(16)) {
                                            zBooleanValue = true;
                                            ((M2.f) oVar).c(Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                    }
                                    ((M2.f) oVar).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case 1102541928:
                                if (str3.equals("openHotspotSettings")) {
                                    mainActivity2.getClass();
                                    for (String str20 : p100x3.f.q(new String[]{"android.settings.TETHER_SETTINGS", "android.settings.WIRELESS_SETTINGS"})) {
                                        try {
                                            mainActivity2.startActivity(new Intent(str20));
                                            ((M2.f) oVar).c(Boolean.TRUE);
                                            return;
                                        } catch (ActivityNotFoundException e6) {
                                            Log.w("MCG_MainActivity", "无法打开热点设置页面: action=" + str20, e6);
                                        }
                                    }
                                    ((M2.f) oVar).c(Boolean.FALSE);
                                    return;
                                }
                                break;
                            case 1206469164:
                                if (str3.equals("isNearbyWifiPermissionRequired")) {
                                    ((M2.f) oVar).c(Boolean.valueOf(Build.VERSION.SDK_INT >= 33));
                                    return;
                                }
                                break;
                            case 1207771056:
                                if (str3.equals("startForegroundService")) {
                                    Intent intent4 = new Intent(mainActivity2, (Class<?>) DeviceConnectionService.class);
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        mainActivity2.startForegroundService(intent4);
                                    } else {
                                        mainActivity2.startService(intent4);
                                    }
                                    ((M2.f) oVar).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 1209109262:
                                if (str3.equals("buildStoreZip")) {
                                    String str21 = (String) mVar.a("zipPath");
                                    if (str21 == null) {
                                        str21 = "";
                                    }
                                    List list = (List) mVar.a("entries");
                                    if (list == null) {
                                        list = p100x3.o.f9257k;
                                    }
                                    Boolean bool4 = (Boolean) mVar.a("strict");
                                    new Thread(new L(str21, list, bool4 != null ? bool4.booleanValue() : false, mainActivity2, (M2.f) oVar)).start();
                                    return;
                                }
                                break;
                            case 1215036613:
                                if (str3.equals("openWifiPanel")) {
                                    mainActivity2.startActivity((Build.VERSION.SDK_INT >= 29 ? new Intent("android.settings.panel.action.WIFI") : new Intent("android.settings.WIFI_SETTINGS")).addFlags(268435456));
                                    ((M2.f) oVar).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 1911461180:
                                if (str3.equals("isHotspotEnabled")) {
                                    Object systemService4 = mainActivity2.getApplicationContext().getSystemService("wifi");
                                    WifiManager wifiManager2 = systemService4 instanceof WifiManager ? (WifiManager) systemService4 : null;
                                    if (wifiManager2 != null) {
                                        try {
                                            Method declaredMethod = wifiManager2.getClass().getDeclaredMethod("isWifiApEnabled", null);
                                            declaredMethod.setAccessible(true);
                                            Object objInvoke = declaredMethod.invoke(wifiManager2, null);
                                            K3.i.c(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                        } catch (Exception e7) {
                                            Log.w("MCG_MainActivity", "读取个人热点状态失败", e7);
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case 2039817991:
                                if (str3.equals("elapsedRealtime")) {
                                    ((M2.f) oVar).c(Long.valueOf(SystemClock.elapsedRealtime()));
                                    return;
                                }
                                break;
                            case 2125776082:
                                if (str3.equals("cellularHttpPost")) {
                                    String str22 = (String) mVar.a("url");
                                    if (str22 == null) {
                                        str22 = "";
                                    }
                                    final String str23 = str22;
                                    String str24 = (String) mVar.a(SentryLogEvent.JsonKeys.BODY);
                                    if (str24 == null) {
                                        str24 = "";
                                    }
                                    final String str25 = str24;
                                    Map map8 = (Map) mVar.a("headers");
                                    if (map8 == null) {
                                        map8 = p100x3.p.f9258k;
                                    }
                                    final Map map9 = map8;
                                    Integer num5 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue4 = num5 != null ? num5.intValue() : 30000;
                                    Boolean bool5 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue4 = bool5 != null ? bool5.booleanValue() : true;
                                    final M2.f fVar7 = (M2.f) oVar;
                                    p093w.k.k(null, new J3.a() { // from class: L2.n
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r12v0 */
                                        /* JADX WARN: Type inference failed for: r12v1 */
                                        /* JADX WARN: Type inference failed for: r12v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str26 = str23;
                                            String str27 = str25;
                                            Map map10 = map9;
                                            int i16 = iIntValue4;
                                            boolean z8 = zBooleanValue4;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w6 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w6 == null) {
                                                w6 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w6;
                                            }
                                            boolean zN = w6.n(5000L);
                                            M2.f fVar8 = fVar7;
                                            if (zN) {
                                                Network network5 = (Network) w6.n;
                                                ?? r12 = 0;
                                                try {
                                                    if (network5 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法发送 HTTP 请求");
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network5.openConnection(new URL(str26));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("POST");
                                                                httpURLConnection.setInstanceFollowRedirects(z8);
                                                                httpURLConnection.setConnectTimeout(i16);
                                                                httpURLConnection.setReadTimeout(i16);
                                                                httpURLConnection.setDoOutput(true);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry4 : map10.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry4.getKey(), (String) entry4.getValue());
                                                                }
                                                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                                                try {
                                                                    Charset charset = T3.a.f2007a;
                                                                    byte[] bytes = str27.getBytes(charset);
                                                                    K3.i.d(bytes, "getBytes(...)");
                                                                    outputStream.write(bytes);
                                                                    outputStream.flush();
                                                                    outputStream.close();
                                                                    int responseCode = httpURLConnection.getResponseCode();
                                                                    if (200 > responseCode || responseCode >= 300) {
                                                                        InputStream errorStream = httpURLConnection.getErrorStream();
                                                                        if (errorStream != null) {
                                                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charset), 8192);
                                                                            try {
                                                                                strW = p000a.a.W(bufferedReader);
                                                                                bufferedReader.close();
                                                                            } catch (Throwable th7) {
                                                                                try {
                                                                                    throw th7;
                                                                                } catch (Throwable th8) {
                                                                                    k2.a.i(bufferedReader, th7);
                                                                                    throw th8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            strW = null;
                                                                        }
                                                                    } else {
                                                                        InputStream inputStream = httpURLConnection.getInputStream();
                                                                        K3.i.d(inputStream, "getInputStream(...)");
                                                                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                                                                        try {
                                                                            strW = p000a.a.W(bufferedReader2);
                                                                            bufferedReader2.close();
                                                                        } catch (Throwable th9) {
                                                                            try {
                                                                                throw th9;
                                                                            } catch (Throwable th10) {
                                                                                k2.a.i(bufferedReader2, th9);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    Log.i("CellularSocketHelper", "蜂窝 HTTP POST 完成: " + str26 + ", code=" + responseCode);
                                                                    C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                                                                    httpURLConnection.disconnect();
                                                                    c0053d = c0053d2;
                                                                } catch (Throwable th11) {
                                                                    try {
                                                                        throw th11;
                                                                    } catch (Throwable th12) {
                                                                        k2.a.i(outputStream, th11);
                                                                        throw th12;
                                                                    }
                                                                }
                                                            } catch (Exception e8) {
                                                                e = e8;
                                                                Log.e("CellularSocketHelper", "蜂窝 HTTP POST 失败: " + str26, e);
                                                                C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d3;
                                                            }
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (r12 != 0) {
                                                                r12.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar8, c0053d, 2));
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r12 = network5;
                                                }
                                            } else {
                                                handler.post(new K(fVar8, 4));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                        }
                    }
                    ((M2.f) oVar).a();
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Serializable] */
                @Override // h3.n
                public final void onMethodCall(h3.m mVar, h3.o oVar) {
                    final int iIntValue;
                    int i14 = i10;
                    MainActivity mainActivity2 = mainActivity;
                    switch (i14) {
                        case 0:
                            MainActivity.Companion companion = MainActivity.f4623n0;
                            K3.i.e(mVar, "call");
                            String str2 = mVar.f5976a;
                            if (str2 != null) {
                                try {
                                    switch (str2.hashCode()) {
                                        case -1884274053:
                                            if (str2.equals("storage")) {
                                                String absolutePath = (String) mVar.a("path");
                                                if (absolutePath == null) {
                                                    File externalFilesDir = mainActivity2.getExternalFilesDir(null);
                                                    if (externalFilesDir == null) {
                                                        externalFilesDir = mainActivity2.getFilesDir();
                                                    }
                                                    absolutePath = externalFilesDir.getAbsolutePath();
                                                }
                                                K3.i.b(absolutePath);
                                                StatFs statFs = new StatFs(absolutePath);
                                                ((M2.f) oVar).c(p100x3.r.q(new p097w3.c("availableBytes", Long.valueOf(statFs.getAvailableBytes())), new p097w3.c("totalBytes", Long.valueOf(statFs.getTotalBytes()))));
                                                return;
                                            }
                                            break;
                                            break;
                                        case -1124415582:
                                            if (str2.equals("configureNotifications")) {
                                                Object obj = mVar.f5977b;
                                                Map map = obj instanceof Map ? (Map) obj : null;
                                                if (map == null) {
                                                    map = p100x3.p.f9258k;
                                                }
                                                Set<Map.Entry> setEntrySet = map.entrySet();
                                                ArrayList arrayList2 = new ArrayList();
                                                for (Map.Entry entry : setEntrySet) {
                                                    Object key = entry.getKey();
                                                    Object value = entry.getValue();
                                                    p097w3.c cVar5 = ((key instanceof String) && (value instanceof String)) ? new p097w3.c(key, value) : null;
                                                    if (cVar5 != null) {
                                                        arrayList2.add(cVar5);
                                                    }
                                                }
                                                Map mapS = p100x3.r.s(arrayList2);
                                                Object obj2 = OdinCaptureService.f4682o;
                                                L1.g.e(mainActivity2, mapS);
                                                ((M2.f) oVar).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        case 3540994:
                                            if (str2.equals("stop")) {
                                                i0.f1096a.h("");
                                                ((M2.f) oVar).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        case 109757538:
                                            if (str2.equals("start")) {
                                                i0 i0Var3 = i0.f1096a;
                                                String str3 = (String) mVar.a("parent");
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                String str4 = (String) mVar.a("name");
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                String str5 = (String) mVar.a("key");
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                Map mapG = i0.g(str3, str4, str5);
                                                Intent intent3 = new Intent(mainActivity2, (Class<?>) OdinCaptureService.class);
                                                try {
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                        mainActivity2.startForegroundService(intent3);
                                                    } else {
                                                        mainActivity2.startService(intent3);
                                                    }
                                                    ((M2.f) oVar).c(mapG);
                                                    return;
                                                } catch (Exception e5) {
                                                    i0.f1096a.h("");
                                                    throw e5;
                                                }
                                            }
                                            break;
                                            break;
                                        case 284874180:
                                            if (str2.equals(SentryStackTrace.JsonKeys.SNAPSHOT)) {
                                                i0 i0Var4 = i0.f1096a;
                                                ((M2.f) oVar).c(i0.f());
                                                return;
                                            }
                                            break;
                                        case 483103770:
                                            if (str2.equals("getDeviceInfo")) {
                                                if (i0.f1099e.compareAndSet(false, true)) {
                                                    i0.f1098c.execute(new K((M2.f) oVar, 6));
                                                    return;
                                                } else {
                                                    ((M2.f) oVar).b("ODIN_QUERY_BUSY", "上一查询尚未完成", null);
                                                    return;
                                                }
                                            }
                                            break;
                                            break;
                                        case 1489015447:
                                            if (str2.equals("retryPermission")) {
                                                UsbBridge.requestPermissionFromNative();
                                                ((M2.f) oVar).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        default:
                                            break;
                                    }
                                } catch (Exception e6) {
                                    Log.e("OdinCapture", "Odin bridge failed: " + str2, e6);
                                    ((M2.f) oVar).b("ODIN_OPERATION_FAILED", e6.getMessage(), null);
                                    return;
                                }
                            }
                            ((M2.f) oVar).a();
                            return;
                        case 1:
                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                            K3.i.e(mVar, "call");
                            final MainActivity mainActivity3 = mainActivity;
                            final W0 w4 = mainActivity3.f4635M;
                            K3.i.b(w4);
                            String str6 = mVar.f5976a;
                            if (str6 != null) {
                                switch (str6.hashCode()) {
                                    case -1650803129:
                                        if (str6.equals("startContinuousRead")) {
                                            Integer num = (Integer) mVar.a("socketId");
                                            iIntValue = num != null ? num.intValue() : -1;
                                            final C0055f c0055f = (C0055f) ((ConcurrentHashMap) w4.f7005m).get(Integer.valueOf(iIntValue));
                                            if (c0055f != null) {
                                                c0055f.d = p093w.k.k(A2.j.i(iIntValue, "cellular-read-"), new J3.a() { // from class: L2.a
                                                    @Override // J3.a
                                                    public final Object invoke() {
                                                        Handler handler;
                                                        RunnableC0052c runnableC0052c;
                                                        int i15;
                                                        C0055f c0055f2 = c0055f;
                                                        Socket socket = c0055f2.f1078a;
                                                        W0 w5 = w4;
                                                        int i16 = iIntValue;
                                                        byte[] bArr = new byte[4096];
                                                        try {
                                                            try {
                                                                socket.setSoTimeout(0);
                                                                while (!Thread.currentThread().isInterrupted() && !socket.isClosed() && (i15 = c0055f2.f1079b.read(bArr)) != -1) {
                                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i15);
                                                                    K3.i.d(bArrCopyOf, "copyOf(...)");
                                                                    ((Handler) w5.f7007p).post(new RunnableC0051b(w5, i16, bArrCopyOf, 0));
                                                                }
                                                                handler = (Handler) w5.f7007p;
                                                                runnableC0052c = new RunnableC0052c(i16, 0, w5);
                                                            } catch (Exception e7) {
                                                                if (!socket.isClosed()) {
                                                                    Log.e("CellularSocketHelper", "持续读取异常: socketId=" + i16, e7);
                                                                    ((Handler) w5.f7007p).post(new RunnableC0051b(w5, i16, e7, 1));
                                                                }
                                                                handler = (Handler) w5.f7007p;
                                                                runnableC0052c = new RunnableC0052c(i16, 0, w5);
                                                            }
                                                            handler.post(runnableC0052c);
                                                            return p097w3.h.f9088a;
                                                        } catch (Throwable th3) {
                                                            ((Handler) w5.f7007p).post(new RunnableC0052c(i16, 0, w5));
                                                            throw th3;
                                                        }
                                                    }
                                                }, 21);
                                            }
                                            ((M2.f) oVar).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 95683:
                                        if (str6.equals("sendBytes")) {
                                            Integer num2 = (Integer) mVar.a("socketId");
                                            int iIntValue2 = num2 != null ? num2.intValue() : -1;
                                            byte[] bArr = (byte[]) mVar.a("data");
                                            if (bArr == null) {
                                                bArr = new byte[0];
                                            }
                                            new Thread(new B(w4, iIntValue2, bArr, mainActivity3, (M2.f) oVar, 1)).start();
                                            return;
                                        }
                                        break;
                                    case 94756344:
                                        if (str6.equals("close")) {
                                            Integer num3 = (Integer) mVar.a("socketId");
                                            w4.d(num3 != null ? num3.intValue() : -1);
                                            ((M2.f) oVar).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 484988345:
                                        if (str6.equals("sendString")) {
                                            Integer num4 = (Integer) mVar.a("socketId");
                                            int iIntValue3 = num4 != null ? num4.intValue() : -1;
                                            String str7 = (String) mVar.a("data");
                                            new Thread(new B(w4, iIntValue3, str7 == null ? "" : str7, mainActivity3, (M2.f) oVar, 0)).start();
                                            return;
                                        }
                                        break;
                                    case 951351530:
                                        if (str6.equals("connect")) {
                                            String str8 = (String) mVar.a("host");
                                            String str9 = str8 != null ? str8 : "";
                                            Integer num5 = (Integer) mVar.a("port");
                                            final int iIntValue4 = num5 != null ? num5.intValue() : 0;
                                            Integer num6 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            final M2.f fVar = (M2.f) oVar;
                                            final String str10 = str9;
                                            final int iIntValue5 = num6 != null ? num6.intValue() : MetricsBatchProcessor.MAX_QUEUE_SIZE;
                                            new Thread(new Runnable() { // from class: L2.A
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i15 = iIntValue5;
                                                    MainActivity.Companion companion3 = MainActivity.f4623n0;
                                                    W0 w5 = w4;
                                                    w5.getClass();
                                                    Network network = (Network) w5.n;
                                                    String str11 = str10;
                                                    int i16 = iIntValue4;
                                                    int i17 = -1;
                                                    if (network == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用, 无法连接 " + str11 + ":" + i16);
                                                    } else {
                                                        try {
                                                            InetAddress[] allByName = network.getAllByName(str11);
                                                            K3.i.b(allByName);
                                                            if (allByName.length == 0) {
                                                                Log.e("CellularSocketHelper", "DNS解析失败: ".concat(str11));
                                                            } else {
                                                                InetAddress inetAddress = allByName[0];
                                                                Log.i("CellularSocketHelper", "蜂窝DNS解析: " + str11 + " -> " + inetAddress.getHostAddress());
                                                                Socket socketCreateSocket = network.getSocketFactory().createSocket();
                                                                socketCreateSocket.connect(new InetSocketAddress(inetAddress, i16), i15);
                                                                int iIncrementAndGet = ((AtomicInteger) w5.f7004l).incrementAndGet();
                                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w5.f7005m;
                                                                Integer numValueOf = Integer.valueOf(iIncrementAndGet);
                                                                InputStream inputStream = socketCreateSocket.getInputStream();
                                                                K3.i.d(inputStream, "getInputStream(...)");
                                                                OutputStream outputStream = socketCreateSocket.getOutputStream();
                                                                K3.i.d(outputStream, "getOutputStream(...)");
                                                                concurrentHashMap.put(numValueOf, new C0055f(socketCreateSocket, inputStream, outputStream));
                                                                Log.i("CellularSocketHelper", "蜂窝Socket连接成功: id=" + iIncrementAndGet + ", " + str11 + ":" + i16 + " (" + inetAddress.getHostAddress() + ")");
                                                                i17 = iIncrementAndGet;
                                                            }
                                                        } catch (Exception e7) {
                                                            Log.e("CellularSocketHelper", "蜂窝Socket连接失败: " + str11 + ":" + i16, e7);
                                                        }
                                                    }
                                                    mainActivity3.runOnUiThread(new H(fVar, i17, 1));
                                                }
                                            }).start();
                                            return;
                                        }
                                        break;
                                    case 1014001297:
                                        if (str6.equals("releaseCellular")) {
                                            w4.l();
                                            ((M2.f) oVar).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 1080375339:
                                        if (str6.equals("readAll")) {
                                            Integer num7 = (Integer) mVar.a("socketId");
                                            iIntValue = num7 != null ? num7.intValue() : -1;
                                            Integer num8 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            final M2.f fVar2 = (M2.f) oVar;
                                            final int i15 = iIntValue;
                                            final int iIntValue6 = num8 != null ? num8.intValue() : 5000;
                                            new Thread(new Runnable() { // from class: L2.C
                                                /* JADX WARN: Code duplicated, block: B:17:0x006d A[PHI: r0
                                                  0x006d: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v5 java.lang.String) binds: [B:15:0x006a, B:19:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    String string;
                                                    int i16 = iIntValue6;
                                                    MainActivity.Companion companion3 = MainActivity.f4623n0;
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w4.f7005m;
                                                    int i17 = i15;
                                                    C0055f c0055f2 = (C0055f) concurrentHashMap.get(Integer.valueOf(i17));
                                                    String string2 = null;
                                                    if (c0055f2 != null) {
                                                        Socket socket = c0055f2.f1078a;
                                                        StringBuilder sb = new StringBuilder();
                                                        try {
                                                            socket.setSoTimeout(i16);
                                                            byte[] bArr2 = new byte[8192];
                                                            while (true) {
                                                                int i18 = c0055f2.f1079b.read(bArr2);
                                                                if (i18 == -1) {
                                                                    break;
                                                                }
                                                                sb.append(new String(bArr2, 0, i18, T3.a.f2007a));
                                                                socket.setSoTimeout(HttpStatusCodeRange.DEFAULT_MIN);
                                                            }
                                                            string2 = sb.toString();
                                                        } catch (SocketTimeoutException unused2) {
                                                            string = sb.toString();
                                                            K3.i.d(string, "toString(...)");
                                                            Log.d("CellularSocketHelper", "readAll 超时返回已读数据: " + string.length() + " 字节");
                                                            if (string.length() != 0) {
                                                                string2 = string;
                                                            }
                                                        } catch (Exception e7) {
                                                            Log.e("CellularSocketHelper", "读取数据失败: socketId=" + i17, e7);
                                                            string = sb.toString();
                                                            K3.i.d(string, "toString(...)");
                                                            if (string.length() != 0) {
                                                                string2 = string;
                                                            }
                                                        }
                                                    }
                                                    mainActivity3.runOnUiThread(new G2.b(6, fVar2, string2));
                                                }
                                            }).start();
                                            return;
                                        }
                                        break;
                                    case 1672425753:
                                        if (str6.equals("requestCellular")) {
                                            Integer num9 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            new Thread(new RunnableC0074z(w4, num9 != null ? num9.intValue() : 10000L, mainActivity3, (M2.f) oVar)).start();
                                            return;
                                        }
                                        break;
                                }
                            }
                            ((M2.f) oVar).a();
                            return;
                        case 2:
                            a(mVar, oVar);
                            return;
                        default:
                            MainActivity.m(mainActivity2, mVar, (M2.f) oVar);
                            return;
                    }
                }
            });
            File externalFilesDir = mainActivity.getExternalFilesDir(null);
            if (externalFilesDir == null || (strC = externalFilesDir.getAbsolutePath()) == null) {
                strC = p066q.a.c(mainActivity.getDataDir().getAbsolutePath(), "/app_flutter");
            }
            String strC2 = p066q.a.c(strC, "/logs");
            String strC3 = p066q.a.c(strC2, "/dumps");
            new File(strC2).mkdirs();
            new File(strC3).mkdirs();
            McgNative.nativeSetLogDir(strC2, 100);
            McgNative.nativeInstallCrashHandler(strC3, 100);
            cVar4.f2925s.f6376k.c("mcg-video-view", new f0(h3.u.f5981a));
            io.flutter.plugin.platform.o oVar = cVar4.f2925s.f6376k;
            C1.l lVar = cVar4.f2912c.f3136o;
            K3.i.d(lVar, "getBinaryMessenger(...)");
            oVar.c("front-usb-camera-preview", new C0057h(lVar));
            McgNative.f4670a = new C0070v(mainActivity, i10);
            McgNative.f4671b = new C0071w(mainActivity, i9);
            final int i14 = 2;
            McgNative.f4672c = new C0070v(mainActivity, i14);
            int i15 = 4;
            McgNative.d = new C0072x(mainActivity, i15);
            McgNative.f4673e = new C0073y(mainActivity, i9);
            final int i16 = 3;
            McgNative.f4674f = new C0070v(mainActivity, i16);
            int i17 = 5;
            McgNative.g = new C0072x(mainActivity, i17);
            McgNative.f4675h = new C0071w(mainActivity, i10);
            McgNative.f4676i = new C0072x(mainActivity, i10);
            McgNative.f4677j = new C0073y(mainActivity, i10);
            McgNative.f4678k = new C0072x(mainActivity, i9);
            McgNative.f4679l = new C0072x(mainActivity, i14);
            McgNative.f4680m = new C0072x(mainActivity, i16);
            McgNative.n = new C0070v(mainActivity, i9);
            mainActivity.f4635M = new W0(mainActivity, 3);
            new h3.p(cVar4.f2912c.f3136o, mainActivity.f4664r).b(new h3.n() { // from class: L2.J
                /* JADX WARN: Code duplicated, block: B:475:0x0856  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                private final void a(h3.m mVar, h3.o oVar2) {
                    Object objE;
                    Object objE2;
                    String str2;
                    Boolean bool;
                    Object objE3;
                    LinkedHashMap linkedHashMap;
                    Set<Map.Entry> setEntrySet;
                    String string;
                    String string2;
                    final X x;
                    final MainActivity mainActivity2 = mainActivity;
                    MainActivity.Companion companion = MainActivity.f4623n0;
                    K3.i.e(mVar, "call");
                    String str3 = mVar.f5976a;
                    if (str3 != null) {
                        boolean zBooleanValue = false;
                        switch (str3.hashCode()) {
                            case -2096263152:
                                if (str3.equals("stopForegroundService")) {
                                    mainActivity2.stopService(new Intent(mainActivity2, (Class<?>) DeviceConnectionService.class));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case -1822313338:
                                if (str3.equals("restoreUploadNetworkBinding")) {
                                    ConnectivityManager connectivityManager = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    K3.i.b(connectivityManager);
                                    Integer num = (Integer) mVar.a("id");
                                    synchronized (mainActivity2) {
                                        X x4 = mainActivity2.f4640R;
                                        if (x4 == null) {
                                            str2 = "superseded";
                                        } else {
                                            int i18 = x4.f1028a;
                                            if (num != null && i18 == num.intValue()) {
                                                mainActivity2.f4640R = null;
                                                try {
                                                    objE = Boolean.valueOf(connectivityManager.bindProcessToNetwork(x4.f1029b));
                                                } catch (Throwable th3) {
                                                    objE = p095w1.g.e(th3);
                                                }
                                                Object obj = Boolean.FALSE;
                                                if (objE instanceof p097w3.d) {
                                                    objE = obj;
                                                }
                                                if (((Boolean) objE).booleanValue()) {
                                                    str2 = "restored";
                                                } else if (x4.f1029b != null) {
                                                    try {
                                                        objE2 = Boolean.valueOf(connectivityManager.bindProcessToNetwork(null));
                                                    } catch (Throwable th4) {
                                                        objE2 = p095w1.g.e(th4);
                                                    }
                                                    Object obj2 = Boolean.FALSE;
                                                    if (objE2 instanceof p097w3.d) {
                                                        objE2 = obj2;
                                                    }
                                                    if (((Boolean) objE2).booleanValue()) {
                                                        str2 = "default";
                                                    } else {
                                                        str2 = "failed";
                                                    }
                                                } else {
                                                    str2 = "failed";
                                                }
                                            } else {
                                                str2 = "superseded";
                                            }
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(str2);
                                    return;
                                }
                                break;
                            case -1559734937:
                                if (str3.equals("isHuaweiDevice")) {
                                    String lowerCase = (Build.BRAND + " " + Build.MANUFACTURER).toLowerCase(Locale.ROOT);
                                    K3.i.d(lowerCase, "toLowerCase(...)");
                                    ((M2.f) oVar2).c(Boolean.valueOf(T3.o.R(lowerCase, "huawei", false) || T3.o.R(lowerCase, "honor", false)));
                                    return;
                                }
                                break;
                            case -1555293673:
                                if (str3.equals("bindProcessToCellular")) {
                                    final M2.f fVar = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.r
                                        @Override // J3.a
                                        public final Object invoke() {
                                            boolean zC;
                                            MainActivity mainActivity3 = mainActivity2;
                                            M2.f fVar2 = fVar;
                                            W0 w4 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w4 == null) {
                                                w4 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w4;
                                            }
                                            if (w4.n(5000L)) {
                                                synchronized (mainActivity3) {
                                                    MainActivity.Companion companion2 = MainActivity.f4623n0;
                                                    zC = w4.c();
                                                    if (zC) {
                                                        mainActivity3.f4640R = null;
                                                    }
                                                }
                                                handler.post(new I(fVar2, zC, 3));
                                            } else {
                                                handler.post(new K(fVar2, 0));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case -1191468605:
                                if (str3.equals("getAvailableStorageGB")) {
                                    try {
                                        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                        ((M2.f) oVar2).c(Double.valueOf((statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1.073741824E9d));
                                        return;
                                    } catch (Exception unused2) {
                                        ((M2.f) oVar2).c(null);
                                        return;
                                    }
                                }
                                break;
                            case -1154065019:
                                if (str3.equals("hasCellularInternet")) {
                                    Object systemService = mainActivity2.getSystemService("connectivity");
                                    K3.i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                    ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService;
                                    Network[] allNetworks = connectivityManager2.getAllNetworks();
                                    K3.i.d(allNetworks, "getAllNetworks(...)");
                                    for (Network network : allNetworks) {
                                        NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(network);
                                        if (networkCapabilities != null && networkCapabilities.hasTransport(0) && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
                                            zBooleanValue = true;
                                            ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case -1131196862:
                                if (str3.equals("bindProcessToWifi")) {
                                    W0 w4 = mainActivity2.f4635M;
                                    if (w4 == null) {
                                        w4 = new W0(mainActivity2, 3);
                                        mainActivity2.f4635M = w4;
                                    }
                                    J2.a aVar = new J2.a(2, w4);
                                    synchronized (mainActivity2) {
                                        bool = (Boolean) aVar.invoke();
                                        if (bool.booleanValue()) {
                                            mainActivity2.f4640R = null;
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(bool);
                                    return;
                                }
                                break;
                            case -1115092550:
                                if (str3.equals("connectToWifi")) {
                                    String str4 = (String) mVar.a("ssid");
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    String str5 = str4;
                                    String str6 = (String) mVar.a("password");
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    String str7 = str6;
                                    if (Build.VERSION.SDK_INT < 29 || str5.length() == 0) {
                                        ((M2.f) oVar2).c(Boolean.FALSE);
                                        return;
                                    }
                                    final ConnectivityManager connectivityManager3 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    Network network2 = mainActivity2.f4637O;
                                    if (network2 != null && K3.i.a(mainActivity2.f4638P, str5)) {
                                        try {
                                            objE3 = connectivityManager3.getNetworkCapabilities(network2);
                                        } catch (Throwable th5) {
                                            objE3 = p095w1.g.e(th5);
                                        }
                                        if (objE3 instanceof p097w3.d) {
                                            objE3 = null;
                                        }
                                        NetworkCapabilities networkCapabilities2 = (NetworkCapabilities) objE3;
                                        if (networkCapabilities2 != null && networkCapabilities2.hasTransport(1)) {
                                            synchronized (mainActivity2) {
                                                if (connectivityManager3.bindProcessToNetwork(network2)) {
                                                    mainActivity2.f4640R = null;
                                                }
                                                break;
                                            }
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                    }
                                    Network network3 = mainActivity2.f4637O;
                                    if (network3 != null && K3.i.a(connectivityManager3.getBoundNetworkForProcess(), network3)) {
                                        synchronized (mainActivity2) {
                                            if (connectivityManager3.bindProcessToNetwork(null)) {
                                                mainActivity2.f4640R = null;
                                            }
                                        }
                                    }
                                    Z z6 = mainActivity2.f4636N;
                                    if (z6 != null) {
                                        try {
                                            connectivityManager3.unregisterNetworkCallback(z6);
                                        } catch (Throwable th6) {
                                            p095w1.g.e(th6);
                                        }
                                    }
                                    mainActivity2.f4636N = null;
                                    mainActivity2.f4637O = null;
                                    mainActivity2.f4638P = null;
                                    WifiNetworkSpecifier.Builder ssid = E.L.c().setSsid(str5);
                                    K3.i.d(ssid, "setSsid(...)");
                                    if (str7.length() > 0) {
                                        ssid.setWpa2Passphrase(str7);
                                    }
                                    final NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).removeCapability(12).setNetworkSpecifier(AbstractC0061l.n(ssid.build())).build();
                                    final K3.o oVar3 = new K3.o();
                                    final M2.f fVar2 = (M2.f) oVar2;
                                    final Z z7 = new Z(network3, mainActivity2, str5, connectivityManager3, oVar3, fVar2);
                                    mainActivity2.f4636N = z7;
                                    Runnable runnable = new Runnable() { // from class: L2.Q
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ConnectivityManager connectivityManager4 = connectivityManager3;
                                            NetworkRequest networkRequest = networkRequestBuild;
                                            MainActivity mainActivity3 = mainActivity2;
                                            Z z8 = mainActivity3.f4636N;
                                            Z z9 = z7;
                                            if (z8 != z9) {
                                                return;
                                            }
                                            try {
                                                connectivityManager4.requestNetwork(networkRequest, z9);
                                            } catch (RuntimeException e5) {
                                                mainActivity3.f4636N = null;
                                                mainActivity3.f4637O = null;
                                                mainActivity3.f4638P = null;
                                                K3.o oVar4 = oVar3;
                                                if (oVar4.f897k) {
                                                    return;
                                                }
                                                oVar4.f897k = true;
                                                fVar2.b("WIFI_REQUEST_FAILED", e5.getMessage(), null);
                                            }
                                        }
                                    };
                                    if (network3 != null) {
                                        mainActivity2.f4639Q.postDelayed(runnable, 350L);
                                        return;
                                    } else {
                                        runnable.run();
                                        return;
                                    }
                                }
                                break;
                            case -968171806:
                                if (str3.equals("isWifiEnabled")) {
                                    Object systemService2 = mainActivity2.getApplicationContext().getSystemService("wifi");
                                    WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
                                    if (wifiManager != null && wifiManager.isWifiEnabled()) {
                                        zBooleanValue = true;
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case -903509049:
                                if (str3.equals("openBluetoothSettings")) {
                                    mainActivity2.getClass();
                                    for (Intent intent3 : p100x3.f.q(new Intent[]{new Intent("android.settings.BLUETOOTH_SETTINGS"), new Intent("android.settings.WIRELESS_SETTINGS")})) {
                                        try {
                                            mainActivity2.startActivity(intent3);
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        } catch (Exception e5) {
                                            Log.w("MCG_MainActivity", "无法打开蓝牙设置页面: " + intent3, e5);
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.FALSE);
                                    return;
                                }
                                break;
                            case -608175086:
                                if (str3.equals("cellularDownload")) {
                                    String str8 = (String) mVar.a("url");
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    final String str9 = str8;
                                    String str10 = (String) mVar.a("filePath");
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    final String str11 = str10;
                                    Map map = (Map) mVar.a("headers");
                                    if (map == null) {
                                        map = p100x3.p.f9258k;
                                    }
                                    final Map map2 = map;
                                    Integer num2 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue = num2 != null ? num2.intValue() : 600000;
                                    final M2.f fVar3 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.p
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r10v0 */
                                        /* JADX WARN: Type inference failed for: r10v1 */
                                        /* JADX WARN: Type inference failed for: r10v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str12 = str11;
                                            Map map3 = map2;
                                            int i19 = iIntValue;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w5 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w5 == null) {
                                                w5 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w5;
                                            }
                                            boolean zN = w5.n(5000L);
                                            M2.f fVar4 = fVar3;
                                            if (zN) {
                                                Network network4 = (Network) w5.n;
                                                String str13 = str9;
                                                ?? r10 = 0;
                                                try {
                                                    if (network4 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法下载: ".concat(str13));
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network4.openConnection(new URL(str13));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("GET");
                                                                httpURLConnection.setConnectTimeout(i19);
                                                                httpURLConnection.setReadTimeout(i19);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry : map3.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                }
                                                                int responseCode = httpURLConnection.getResponseCode();
                                                                if (200 > responseCode || responseCode >= 300) {
                                                                    InputStream errorStream = httpURLConnection.getErrorStream();
                                                                    if (errorStream != null) {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, T3.a.f2007a), 8192);
                                                                        try {
                                                                            strW = p000a.a.W(bufferedReader);
                                                                            bufferedReader.close();
                                                                        } catch (Throwable th7) {
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th8) {
                                                                                k2.a.i(bufferedReader, th7);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strW = null;
                                                                    }
                                                                    Log.e("CellularSocketHelper", "蜂窝下载失败: " + str13 + ", code=" + responseCode);
                                                                    if (strW == null) {
                                                                        strW = "HTTP " + responseCode;
                                                                    }
                                                                    c0053d = new C0053d(responseCode, null, strW, false);
                                                                } else {
                                                                    File file = new File(str12);
                                                                    File parentFile = file.getParentFile();
                                                                    if (parentFile != null && !parentFile.exists()) {
                                                                        parentFile.mkdirs();
                                                                    }
                                                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                                    try {
                                                                        try {
                                                                            byte[] bArr = new byte[8192];
                                                                            while (true) {
                                                                                int i110 = bufferedInputStream.read(bArr);
                                                                                if (i110 == -1) {
                                                                                    break;
                                                                                }
                                                                                fileOutputStream.write(bArr, 0, i110);
                                                                                try {
                                                                                    throw th12;
                                                                                } catch (Throwable th9) {
                                                                                    k2.a.i(fileOutputStream, th12);
                                                                                    throw th9;
                                                                                }
                                                                            }
                                                                            fileOutputStream.flush();
                                                                            bufferedInputStream.close();
                                                                            fileOutputStream.close();
                                                                            Log.i("CellularSocketHelper", "蜂窝下载完成: " + str13 + " -> " + str12);
                                                                            c0053d = new C0053d(responseCode, null, null, true);
                                                                        } catch (Throwable th10) {
                                                                            try {
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                k2.a.i(bufferedInputStream, th10);
                                                                                throw th11;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th12) {
                                                                        throw th12;
                                                                    }
                                                                }
                                                                httpURLConnection.disconnect();
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                Log.e("CellularSocketHelper", "蜂窝下载异常: " + str13, e);
                                                                C0053d c0053d2 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d2;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (r10 != 0) {
                                                                r10.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar4, c0053d, 1));
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r10 = network4;
                                                }
                                            } else {
                                                handler.post(new K(fVar4, 3));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case -454474302:
                                if (str3.equals("openWifiSettings")) {
                                    mainActivity2.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case -208530204:
                                if (str3.equals("cellularHttpGet")) {
                                    String str12 = (String) mVar.a("url");
                                    if (str12 == null) {
                                        str12 = "";
                                    }
                                    final String str13 = str12;
                                    Map map3 = (Map) mVar.a("headers");
                                    if (map3 == null) {
                                        map3 = p100x3.p.f9258k;
                                    }
                                    final Map map4 = map3;
                                    Integer num3 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue2 = num3 != null ? num3.intValue() : 30000;
                                    Boolean bool2 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
                                    final M2.f fVar4 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.q
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r11v0 */
                                        /* JADX WARN: Type inference failed for: r11v1 */
                                        /* JADX WARN: Type inference failed for: r11v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str14 = str13;
                                            Map map5 = map4;
                                            int i19 = iIntValue2;
                                            boolean z8 = zBooleanValue2;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w5 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w5 == null) {
                                                w5 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w5;
                                            }
                                            boolean zN = w5.n(5000L);
                                            M2.f fVar5 = fVar4;
                                            if (zN) {
                                                Network network4 = (Network) w5.n;
                                                ?? r11 = 0;
                                                try {
                                                    if (network4 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法发送 HTTP 请求");
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network4.openConnection(new URL(str14));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("GET");
                                                                httpURLConnection.setInstanceFollowRedirects(z8);
                                                                httpURLConnection.setConnectTimeout(i19);
                                                                httpURLConnection.setReadTimeout(i19);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry : map5.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                }
                                                                int responseCode = httpURLConnection.getResponseCode();
                                                                if (200 > responseCode || responseCode >= 300) {
                                                                    InputStream errorStream = httpURLConnection.getErrorStream();
                                                                    if (errorStream != null) {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, T3.a.f2007a), 8192);
                                                                        try {
                                                                            String strW2 = p000a.a.W(bufferedReader);
                                                                            bufferedReader.close();
                                                                            strW = strW2;
                                                                        } catch (Throwable th7) {
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th8) {
                                                                                k2.a.i(bufferedReader, th7);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strW = null;
                                                                    }
                                                                } else {
                                                                    InputStream inputStream = httpURLConnection.getInputStream();
                                                                    K3.i.d(inputStream, "getInputStream(...)");
                                                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, T3.a.f2007a), 8192);
                                                                    try {
                                                                        strW = p000a.a.W(bufferedReader2);
                                                                        bufferedReader2.close();
                                                                    } catch (Throwable th9) {
                                                                        try {
                                                                            throw th9;
                                                                        } catch (Throwable th10) {
                                                                            k2.a.i(bufferedReader2, th9);
                                                                            throw th10;
                                                                        }
                                                                    }
                                                                }
                                                                Log.i("CellularSocketHelper", "蜂窝 HTTP GET 完成: " + str14 + ", code=" + responseCode);
                                                                C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                                                                httpURLConnection.disconnect();
                                                                c0053d = c0053d2;
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                Log.e("CellularSocketHelper", "蜂窝 HTTP GET 失败: " + str14, e);
                                                                C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d3;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            if (r11 != 0) {
                                                                r11.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar5, c0053d, 3));
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    r11 = network4;
                                                }
                                            } else {
                                                handler.post(new K(fVar5, 5));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 141465131:
                                if (str3.equals("unbindProcessFromNetwork")) {
                                    ConnectivityManager connectivityManager4 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    synchronized (mainActivity2) {
                                        if (connectivityManager4.bindProcessToNetwork(null)) {
                                            mainActivity2.f4640R = null;
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 192633603:
                                if (str3.equals("cellularMultipartUpload")) {
                                    String str14 = (String) mVar.a("url");
                                    if (str14 == null) {
                                        str14 = "";
                                    }
                                    final String str15 = str14;
                                    Map map5 = (Map) mVar.a("headers");
                                    if (map5 == null) {
                                        map5 = p100x3.p.f9258k;
                                    }
                                    Set<Map.Entry> setEntrySet2 = map5.entrySet();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Map.Entry entry : setEntrySet2) {
                                        Object key = entry.getKey();
                                        Object value = entry.getValue();
                                        String str16 = key instanceof String ? (String) key : null;
                                        p097w3.c cVar5 = (str16 == null || value == null || (string2 = value.toString()) == null) ? null : new p097w3.c(str16, string2);
                                        if (cVar5 != null) {
                                            arrayList2.add(cVar5);
                                        }
                                    }
                                    final Map mapS = p100x3.r.s(arrayList2);
                                    Map map6 = (Map) mVar.a("fields");
                                    if (map6 == null) {
                                        map6 = p100x3.p.f9258k;
                                    }
                                    Set<Map.Entry> setEntrySet3 = map6.entrySet();
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Map.Entry entry2 : setEntrySet3) {
                                        Object key2 = entry2.getKey();
                                        Object value2 = entry2.getValue();
                                        String str17 = key2 instanceof String ? (String) key2 : null;
                                        p097w3.c cVar6 = (str17 == null || value2 == null || (string = value2.toString()) == null) ? null : new p097w3.c(str17, string);
                                        if (cVar6 != null) {
                                            arrayList3.add(cVar6);
                                        }
                                    }
                                    final Map mapS2 = p100x3.r.s(arrayList3);
                                    Iterable iterable = (List) mVar.a("files");
                                    if (iterable == null) {
                                        iterable = p100x3.o.f9257k;
                                    }
                                    final ArrayList arrayList4 = new ArrayList();
                                    for (Object obj3 : iterable) {
                                        Map map7 = obj3 instanceof Map ? (Map) obj3 : null;
                                        if (map7 == null || (setEntrySet = map7.entrySet()) == null) {
                                            linkedHashMap = null;
                                        } else {
                                            int iO = p100x3.r.o(p100x3.i.p(setEntrySet));
                                            if (iO < 16) {
                                                iO = 16;
                                            }
                                            linkedHashMap = new LinkedHashMap(iO);
                                            for (Map.Entry entry3 : setEntrySet) {
                                                linkedHashMap.put(String.valueOf(entry3.getKey()), entry3.getValue());
                                            }
                                        }
                                        if (linkedHashMap != null) {
                                            arrayList4.add(linkedHashMap);
                                        }
                                    }
                                    String str18 = (String) mVar.a("fileField");
                                    if (str18 == null) {
                                        str18 = "files";
                                    }
                                    final String str19 = str18;
                                    Integer num4 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue3 = num4 != null ? num4.intValue() : 300000;
                                    Boolean bool3 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
                                    final M2.f fVar5 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.o
                                        @Override // J3.a
                                        public final Object invoke() {
                                            MainActivity mainActivity3 = mainActivity2;
                                            String str20 = str15;
                                            ArrayList arrayList5 = arrayList4;
                                            Map map8 = mapS;
                                            Map map9 = mapS2;
                                            String str21 = str19;
                                            int i19 = iIntValue3;
                                            boolean z8 = zBooleanValue3;
                                            M2.f fVar6 = fVar5;
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            try {
                                                W0 w5 = mainActivity3.f4635M;
                                                Handler handler = mainActivity3.f4639Q;
                                                if (w5 == null) {
                                                    w5 = new W0(mainActivity3, 3);
                                                    mainActivity3.f4635M = w5;
                                                }
                                                W0 w6 = w5;
                                                if (w6.n(5000L)) {
                                                    handler.post(new M(fVar6, w6.g(str20, arrayList5, map8, map9, str21, i19, z8), 0));
                                                } else {
                                                    handler.post(new K(fVar6, 2));
                                                }
                                            } catch (Exception e6) {
                                                Log.e("MCG_MainActivity", "蜂窝 multipart 上传调度异常", e6);
                                                mainActivity3.f4639Q.post(new N(fVar6, e6, 0));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 744374049:
                                if (str3.equals("beginUploadNetworkBinding")) {
                                    ConnectivityManager connectivityManager5 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    K3.i.b(connectivityManager5);
                                    synchronized (mainActivity2) {
                                        if (mainActivity2.f4640R != null) {
                                            x = null;
                                        } else {
                                            int i19 = mainActivity2.f4641S + 1;
                                            mainActivity2.f4641S = i19;
                                            x = new X(i19, connectivityManager5.getBoundNetworkForProcess());
                                            mainActivity2.f4640R = x;
                                        }
                                    }
                                    if (x == null) {
                                        ((M2.f) oVar2).c(null);
                                        return;
                                    }
                                    if (!K3.i.a(mVar.a("useCellular"), Boolean.TRUE)) {
                                        ((M2.f) oVar2).c(mainActivity2.l(x, new J2.a(1, connectivityManager5)));
                                        return;
                                    }
                                    final W0 w5 = mainActivity2.f4635M;
                                    if (w5 == null) {
                                        w5 = new W0(mainActivity2, 3);
                                        mainActivity2.f4635M = w5;
                                    }
                                    final M2.f fVar6 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.m
                                        @Override // J3.a
                                        public final Object invoke() {
                                            Object objE4;
                                            W0 w6 = w5;
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            try {
                                                objE4 = Boolean.valueOf(w6.n(5000L));
                                            } catch (Throwable th7) {
                                                objE4 = p095w1.g.e(th7);
                                            }
                                            Object obj4 = Boolean.FALSE;
                                            if (objE4 instanceof p097w3.d) {
                                                objE4 = obj4;
                                            }
                                            boolean zBooleanValue4 = ((Boolean) objE4).booleanValue();
                                            MainActivity mainActivity3 = mainActivity2;
                                            mainActivity3.f4639Q.post(new L(fVar6, mainActivity3, x, zBooleanValue4, w6));
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 895730992:
                                if (str3.equals("hasWifiInternet")) {
                                    Object systemService3 = mainActivity2.getSystemService("connectivity");
                                    K3.i.c(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                    ConnectivityManager connectivityManager6 = (ConnectivityManager) systemService3;
                                    Network[] allNetworks2 = connectivityManager6.getAllNetworks();
                                    K3.i.d(allNetworks2, "getAllNetworks(...)");
                                    for (Network network4 : allNetworks2) {
                                        NetworkCapabilities networkCapabilities3 = connectivityManager6.getNetworkCapabilities(network4);
                                        if (networkCapabilities3 != null && networkCapabilities3.hasTransport(1) && networkCapabilities3.hasCapability(12) && networkCapabilities3.hasCapability(16)) {
                                            zBooleanValue = true;
                                            ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case 1102541928:
                                if (str3.equals("openHotspotSettings")) {
                                    mainActivity2.getClass();
                                    for (String str20 : p100x3.f.q(new String[]{"android.settings.TETHER_SETTINGS", "android.settings.WIRELESS_SETTINGS"})) {
                                        try {
                                            mainActivity2.startActivity(new Intent(str20));
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        } catch (ActivityNotFoundException e6) {
                                            Log.w("MCG_MainActivity", "无法打开热点设置页面: action=" + str20, e6);
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.FALSE);
                                    return;
                                }
                                break;
                            case 1206469164:
                                if (str3.equals("isNearbyWifiPermissionRequired")) {
                                    ((M2.f) oVar2).c(Boolean.valueOf(Build.VERSION.SDK_INT >= 33));
                                    return;
                                }
                                break;
                            case 1207771056:
                                if (str3.equals("startForegroundService")) {
                                    Intent intent4 = new Intent(mainActivity2, (Class<?>) DeviceConnectionService.class);
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        mainActivity2.startForegroundService(intent4);
                                    } else {
                                        mainActivity2.startService(intent4);
                                    }
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 1209109262:
                                if (str3.equals("buildStoreZip")) {
                                    String str21 = (String) mVar.a("zipPath");
                                    if (str21 == null) {
                                        str21 = "";
                                    }
                                    List list = (List) mVar.a("entries");
                                    if (list == null) {
                                        list = p100x3.o.f9257k;
                                    }
                                    Boolean bool4 = (Boolean) mVar.a("strict");
                                    new Thread(new L(str21, list, bool4 != null ? bool4.booleanValue() : false, mainActivity2, (M2.f) oVar2)).start();
                                    return;
                                }
                                break;
                            case 1215036613:
                                if (str3.equals("openWifiPanel")) {
                                    mainActivity2.startActivity((Build.VERSION.SDK_INT >= 29 ? new Intent("android.settings.panel.action.WIFI") : new Intent("android.settings.WIFI_SETTINGS")).addFlags(268435456));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 1911461180:
                                if (str3.equals("isHotspotEnabled")) {
                                    Object systemService4 = mainActivity2.getApplicationContext().getSystemService("wifi");
                                    WifiManager wifiManager2 = systemService4 instanceof WifiManager ? (WifiManager) systemService4 : null;
                                    if (wifiManager2 != null) {
                                        try {
                                            Method declaredMethod = wifiManager2.getClass().getDeclaredMethod("isWifiApEnabled", null);
                                            declaredMethod.setAccessible(true);
                                            Object objInvoke = declaredMethod.invoke(wifiManager2, null);
                                            K3.i.c(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                        } catch (Exception e7) {
                                            Log.w("MCG_MainActivity", "读取个人热点状态失败", e7);
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case 2039817991:
                                if (str3.equals("elapsedRealtime")) {
                                    ((M2.f) oVar2).c(Long.valueOf(SystemClock.elapsedRealtime()));
                                    return;
                                }
                                break;
                            case 2125776082:
                                if (str3.equals("cellularHttpPost")) {
                                    String str22 = (String) mVar.a("url");
                                    if (str22 == null) {
                                        str22 = "";
                                    }
                                    final String str23 = str22;
                                    String str24 = (String) mVar.a(SentryLogEvent.JsonKeys.BODY);
                                    if (str24 == null) {
                                        str24 = "";
                                    }
                                    final String str25 = str24;
                                    Map map8 = (Map) mVar.a("headers");
                                    if (map8 == null) {
                                        map8 = p100x3.p.f9258k;
                                    }
                                    final Map map9 = map8;
                                    Integer num5 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue4 = num5 != null ? num5.intValue() : 30000;
                                    Boolean bool5 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue4 = bool5 != null ? bool5.booleanValue() : true;
                                    final M2.f fVar7 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.n
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r12v0 */
                                        /* JADX WARN: Type inference failed for: r12v1 */
                                        /* JADX WARN: Type inference failed for: r12v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str26 = str23;
                                            String str27 = str25;
                                            Map map10 = map9;
                                            int i110 = iIntValue4;
                                            boolean z8 = zBooleanValue4;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w6 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w6 == null) {
                                                w6 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w6;
                                            }
                                            boolean zN = w6.n(5000L);
                                            M2.f fVar8 = fVar7;
                                            if (zN) {
                                                Network network5 = (Network) w6.n;
                                                ?? r12 = 0;
                                                try {
                                                    if (network5 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法发送 HTTP 请求");
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network5.openConnection(new URL(str26));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("POST");
                                                                httpURLConnection.setInstanceFollowRedirects(z8);
                                                                httpURLConnection.setConnectTimeout(i110);
                                                                httpURLConnection.setReadTimeout(i110);
                                                                httpURLConnection.setDoOutput(true);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry4 : map10.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry4.getKey(), (String) entry4.getValue());
                                                                }
                                                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                                                try {
                                                                    Charset charset = T3.a.f2007a;
                                                                    byte[] bytes = str27.getBytes(charset);
                                                                    K3.i.d(bytes, "getBytes(...)");
                                                                    outputStream.write(bytes);
                                                                    outputStream.flush();
                                                                    outputStream.close();
                                                                    int responseCode = httpURLConnection.getResponseCode();
                                                                    if (200 > responseCode || responseCode >= 300) {
                                                                        InputStream errorStream = httpURLConnection.getErrorStream();
                                                                        if (errorStream != null) {
                                                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charset), 8192);
                                                                            try {
                                                                                strW = p000a.a.W(bufferedReader);
                                                                                bufferedReader.close();
                                                                            } catch (Throwable th7) {
                                                                                try {
                                                                                    throw th7;
                                                                                } catch (Throwable th8) {
                                                                                    k2.a.i(bufferedReader, th7);
                                                                                    throw th8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            strW = null;
                                                                        }
                                                                    } else {
                                                                        InputStream inputStream = httpURLConnection.getInputStream();
                                                                        K3.i.d(inputStream, "getInputStream(...)");
                                                                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                                                                        try {
                                                                            strW = p000a.a.W(bufferedReader2);
                                                                            bufferedReader2.close();
                                                                        } catch (Throwable th9) {
                                                                            try {
                                                                                throw th9;
                                                                            } catch (Throwable th10) {
                                                                                k2.a.i(bufferedReader2, th9);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    Log.i("CellularSocketHelper", "蜂窝 HTTP POST 完成: " + str26 + ", code=" + responseCode);
                                                                    C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                                                                    httpURLConnection.disconnect();
                                                                    c0053d = c0053d2;
                                                                } catch (Throwable th11) {
                                                                    try {
                                                                        throw th11;
                                                                    } catch (Throwable th12) {
                                                                        k2.a.i(outputStream, th11);
                                                                        throw th12;
                                                                    }
                                                                }
                                                            } catch (Exception e8) {
                                                                e = e8;
                                                                Log.e("CellularSocketHelper", "蜂窝 HTTP POST 失败: " + str26, e);
                                                                C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d3;
                                                            }
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (r12 != 0) {
                                                                r12.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar8, c0053d, 2));
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r12 = network5;
                                                }
                                            } else {
                                                handler.post(new K(fVar8, 4));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                        }
                    }
                    ((M2.f) oVar2).a();
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Serializable] */
                @Override // h3.n
                public final void onMethodCall(h3.m mVar, h3.o oVar2) {
                    final int iIntValue;
                    int i18 = i9;
                    MainActivity mainActivity2 = mainActivity;
                    switch (i18) {
                        case 0:
                            MainActivity.Companion companion = MainActivity.f4623n0;
                            K3.i.e(mVar, "call");
                            String str2 = mVar.f5976a;
                            if (str2 != null) {
                                try {
                                    switch (str2.hashCode()) {
                                        case -1884274053:
                                            if (str2.equals("storage")) {
                                                String absolutePath = (String) mVar.a("path");
                                                if (absolutePath == null) {
                                                    File externalFilesDir2 = mainActivity2.getExternalFilesDir(null);
                                                    if (externalFilesDir2 == null) {
                                                        externalFilesDir2 = mainActivity2.getFilesDir();
                                                    }
                                                    absolutePath = externalFilesDir2.getAbsolutePath();
                                                }
                                                K3.i.b(absolutePath);
                                                StatFs statFs = new StatFs(absolutePath);
                                                ((M2.f) oVar2).c(p100x3.r.q(new p097w3.c("availableBytes", Long.valueOf(statFs.getAvailableBytes())), new p097w3.c("totalBytes", Long.valueOf(statFs.getTotalBytes()))));
                                                return;
                                            }
                                            break;
                                            break;
                                        case -1124415582:
                                            if (str2.equals("configureNotifications")) {
                                                Object obj = mVar.f5977b;
                                                Map map = obj instanceof Map ? (Map) obj : null;
                                                if (map == null) {
                                                    map = p100x3.p.f9258k;
                                                }
                                                Set<Map.Entry> setEntrySet = map.entrySet();
                                                ArrayList arrayList2 = new ArrayList();
                                                for (Map.Entry entry : setEntrySet) {
                                                    Object key = entry.getKey();
                                                    Object value = entry.getValue();
                                                    p097w3.c cVar5 = ((key instanceof String) && (value instanceof String)) ? new p097w3.c(key, value) : null;
                                                    if (cVar5 != null) {
                                                        arrayList2.add(cVar5);
                                                    }
                                                }
                                                Map mapS = p100x3.r.s(arrayList2);
                                                Object obj2 = OdinCaptureService.f4682o;
                                                L1.g.e(mainActivity2, mapS);
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        case 3540994:
                                            if (str2.equals("stop")) {
                                                i0.f1096a.h("");
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        case 109757538:
                                            if (str2.equals("start")) {
                                                i0 i0Var3 = i0.f1096a;
                                                String str3 = (String) mVar.a("parent");
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                String str4 = (String) mVar.a("name");
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                String str5 = (String) mVar.a("key");
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                Map mapG = i0.g(str3, str4, str5);
                                                Intent intent3 = new Intent(mainActivity2, (Class<?>) OdinCaptureService.class);
                                                try {
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                        mainActivity2.startForegroundService(intent3);
                                                    } else {
                                                        mainActivity2.startService(intent3);
                                                    }
                                                    ((M2.f) oVar2).c(mapG);
                                                    return;
                                                } catch (Exception e5) {
                                                    i0.f1096a.h("");
                                                    throw e5;
                                                }
                                            }
                                            break;
                                            break;
                                        case 284874180:
                                            if (str2.equals(SentryStackTrace.JsonKeys.SNAPSHOT)) {
                                                i0 i0Var4 = i0.f1096a;
                                                ((M2.f) oVar2).c(i0.f());
                                                return;
                                            }
                                            break;
                                        case 483103770:
                                            if (str2.equals("getDeviceInfo")) {
                                                if (i0.f1099e.compareAndSet(false, true)) {
                                                    i0.f1098c.execute(new K((M2.f) oVar2, 6));
                                                    return;
                                                } else {
                                                    ((M2.f) oVar2).b("ODIN_QUERY_BUSY", "上一查询尚未完成", null);
                                                    return;
                                                }
                                            }
                                            break;
                                            break;
                                        case 1489015447:
                                            if (str2.equals("retryPermission")) {
                                                UsbBridge.requestPermissionFromNative();
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        default:
                                            break;
                                    }
                                } catch (Exception e6) {
                                    Log.e("OdinCapture", "Odin bridge failed: " + str2, e6);
                                    ((M2.f) oVar2).b("ODIN_OPERATION_FAILED", e6.getMessage(), null);
                                    return;
                                }
                            }
                            ((M2.f) oVar2).a();
                            return;
                        case 1:
                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                            K3.i.e(mVar, "call");
                            final MainActivity mainActivity3 = mainActivity;
                            final W0 w4 = mainActivity3.f4635M;
                            K3.i.b(w4);
                            String str6 = mVar.f5976a;
                            if (str6 != null) {
                                switch (str6.hashCode()) {
                                    case -1650803129:
                                        if (str6.equals("startContinuousRead")) {
                                            Integer num = (Integer) mVar.a("socketId");
                                            iIntValue = num != null ? num.intValue() : -1;
                                            final C0055f c0055f = (C0055f) ((ConcurrentHashMap) w4.f7005m).get(Integer.valueOf(iIntValue));
                                            if (c0055f != null) {
                                                c0055f.d = p093w.k.k(A2.j.i(iIntValue, "cellular-read-"), new J3.a() { // from class: L2.a
                                                    @Override // J3.a
                                                    public final Object invoke() {
                                                        Handler handler;
                                                        RunnableC0052c runnableC0052c;
                                                        int i19;
                                                        C0055f c0055f2 = c0055f;
                                                        Socket socket = c0055f2.f1078a;
                                                        W0 w5 = w4;
                                                        int i110 = iIntValue;
                                                        byte[] bArr = new byte[4096];
                                                        try {
                                                            try {
                                                                socket.setSoTimeout(0);
                                                                while (!Thread.currentThread().isInterrupted() && !socket.isClosed() && (i19 = c0055f2.f1079b.read(bArr)) != -1) {
                                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i19);
                                                                    K3.i.d(bArrCopyOf, "copyOf(...)");
                                                                    ((Handler) w5.f7007p).post(new RunnableC0051b(w5, i110, bArrCopyOf, 0));
                                                                }
                                                                handler = (Handler) w5.f7007p;
                                                                runnableC0052c = new RunnableC0052c(i110, 0, w5);
                                                            } catch (Exception e7) {
                                                                if (!socket.isClosed()) {
                                                                    Log.e("CellularSocketHelper", "持续读取异常: socketId=" + i110, e7);
                                                                    ((Handler) w5.f7007p).post(new RunnableC0051b(w5, i110, e7, 1));
                                                                }
                                                                handler = (Handler) w5.f7007p;
                                                                runnableC0052c = new RunnableC0052c(i110, 0, w5);
                                                            }
                                                            handler.post(runnableC0052c);
                                                            return p097w3.h.f9088a;
                                                        } catch (Throwable th3) {
                                                            ((Handler) w5.f7007p).post(new RunnableC0052c(i110, 0, w5));
                                                            throw th3;
                                                        }
                                                    }
                                                }, 21);
                                            }
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 95683:
                                        if (str6.equals("sendBytes")) {
                                            Integer num2 = (Integer) mVar.a("socketId");
                                            int iIntValue2 = num2 != null ? num2.intValue() : -1;
                                            byte[] bArr = (byte[]) mVar.a("data");
                                            if (bArr == null) {
                                                bArr = new byte[0];
                                            }
                                            new Thread(new B(w4, iIntValue2, bArr, mainActivity3, (M2.f) oVar2, 1)).start();
                                            return;
                                        }
                                        break;
                                    case 94756344:
                                        if (str6.equals("close")) {
                                            Integer num3 = (Integer) mVar.a("socketId");
                                            w4.d(num3 != null ? num3.intValue() : -1);
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 484988345:
                                        if (str6.equals("sendString")) {
                                            Integer num4 = (Integer) mVar.a("socketId");
                                            int iIntValue3 = num4 != null ? num4.intValue() : -1;
                                            String str7 = (String) mVar.a("data");
                                            new Thread(new B(w4, iIntValue3, str7 == null ? "" : str7, mainActivity3, (M2.f) oVar2, 0)).start();
                                            return;
                                        }
                                        break;
                                    case 951351530:
                                        if (str6.equals("connect")) {
                                            String str8 = (String) mVar.a("host");
                                            String str9 = str8 != null ? str8 : "";
                                            Integer num5 = (Integer) mVar.a("port");
                                            final int iIntValue4 = num5 != null ? num5.intValue() : 0;
                                            Integer num6 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            final M2.f fVar = (M2.f) oVar2;
                                            final String str10 = str9;
                                            final int iIntValue5 = num6 != null ? num6.intValue() : MetricsBatchProcessor.MAX_QUEUE_SIZE;
                                            new Thread(new Runnable() { // from class: L2.A
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i19 = iIntValue5;
                                                    MainActivity.Companion companion3 = MainActivity.f4623n0;
                                                    W0 w5 = w4;
                                                    w5.getClass();
                                                    Network network = (Network) w5.n;
                                                    String str11 = str10;
                                                    int i110 = iIntValue4;
                                                    int i111 = -1;
                                                    if (network == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用, 无法连接 " + str11 + ":" + i110);
                                                    } else {
                                                        try {
                                                            InetAddress[] allByName = network.getAllByName(str11);
                                                            K3.i.b(allByName);
                                                            if (allByName.length == 0) {
                                                                Log.e("CellularSocketHelper", "DNS解析失败: ".concat(str11));
                                                            } else {
                                                                InetAddress inetAddress = allByName[0];
                                                                Log.i("CellularSocketHelper", "蜂窝DNS解析: " + str11 + " -> " + inetAddress.getHostAddress());
                                                                Socket socketCreateSocket = network.getSocketFactory().createSocket();
                                                                socketCreateSocket.connect(new InetSocketAddress(inetAddress, i110), i19);
                                                                int iIncrementAndGet = ((AtomicInteger) w5.f7004l).incrementAndGet();
                                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w5.f7005m;
                                                                Integer numValueOf = Integer.valueOf(iIncrementAndGet);
                                                                InputStream inputStream = socketCreateSocket.getInputStream();
                                                                K3.i.d(inputStream, "getInputStream(...)");
                                                                OutputStream outputStream = socketCreateSocket.getOutputStream();
                                                                K3.i.d(outputStream, "getOutputStream(...)");
                                                                concurrentHashMap.put(numValueOf, new C0055f(socketCreateSocket, inputStream, outputStream));
                                                                Log.i("CellularSocketHelper", "蜂窝Socket连接成功: id=" + iIncrementAndGet + ", " + str11 + ":" + i110 + " (" + inetAddress.getHostAddress() + ")");
                                                                i111 = iIncrementAndGet;
                                                            }
                                                        } catch (Exception e7) {
                                                            Log.e("CellularSocketHelper", "蜂窝Socket连接失败: " + str11 + ":" + i110, e7);
                                                        }
                                                    }
                                                    mainActivity3.runOnUiThread(new H(fVar, i111, 1));
                                                }
                                            }).start();
                                            return;
                                        }
                                        break;
                                    case 1014001297:
                                        if (str6.equals("releaseCellular")) {
                                            w4.l();
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 1080375339:
                                        if (str6.equals("readAll")) {
                                            Integer num7 = (Integer) mVar.a("socketId");
                                            iIntValue = num7 != null ? num7.intValue() : -1;
                                            Integer num8 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            final M2.f fVar2 = (M2.f) oVar2;
                                            final int i19 = iIntValue;
                                            final int iIntValue6 = num8 != null ? num8.intValue() : 5000;
                                            new Thread(new Runnable() { // from class: L2.C
                                                /* JADX WARN: Code duplicated, block: B:17:0x006d A[PHI: r0
                                                  0x006d: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v5 java.lang.String) binds: [B:15:0x006a, B:19:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    String string;
                                                    int i110 = iIntValue6;
                                                    MainActivity.Companion companion3 = MainActivity.f4623n0;
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w4.f7005m;
                                                    int i111 = i19;
                                                    C0055f c0055f2 = (C0055f) concurrentHashMap.get(Integer.valueOf(i111));
                                                    String string2 = null;
                                                    if (c0055f2 != null) {
                                                        Socket socket = c0055f2.f1078a;
                                                        StringBuilder sb = new StringBuilder();
                                                        try {
                                                            socket.setSoTimeout(i110);
                                                            byte[] bArr2 = new byte[8192];
                                                            while (true) {
                                                                int i112 = c0055f2.f1079b.read(bArr2);
                                                                if (i112 == -1) {
                                                                    break;
                                                                }
                                                                sb.append(new String(bArr2, 0, i112, T3.a.f2007a));
                                                                socket.setSoTimeout(HttpStatusCodeRange.DEFAULT_MIN);
                                                            }
                                                            string2 = sb.toString();
                                                        } catch (SocketTimeoutException unused2) {
                                                            string = sb.toString();
                                                            K3.i.d(string, "toString(...)");
                                                            Log.d("CellularSocketHelper", "readAll 超时返回已读数据: " + string.length() + " 字节");
                                                            if (string.length() != 0) {
                                                                string2 = string;
                                                            }
                                                        } catch (Exception e7) {
                                                            Log.e("CellularSocketHelper", "读取数据失败: socketId=" + i111, e7);
                                                            string = sb.toString();
                                                            K3.i.d(string, "toString(...)");
                                                            if (string.length() != 0) {
                                                                string2 = string;
                                                            }
                                                        }
                                                    }
                                                    mainActivity3.runOnUiThread(new G2.b(6, fVar2, string2));
                                                }
                                            }).start();
                                            return;
                                        }
                                        break;
                                    case 1672425753:
                                        if (str6.equals("requestCellular")) {
                                            Integer num9 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            new Thread(new RunnableC0074z(w4, num9 != null ? num9.intValue() : 10000L, mainActivity3, (M2.f) oVar2)).start();
                                            return;
                                        }
                                        break;
                                }
                            }
                            ((M2.f) oVar2).a();
                            return;
                        case 2:
                            a(mVar, oVar2);
                            return;
                        default:
                            MainActivity.m(mainActivity2, mVar, (M2.f) oVar2);
                            return;
                    }
                }
            });
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4665s).b0(new Y(mainActivity, 13));
            new h3.p(cVar4.f2912c.f3136o, mainActivity.f4666t).b(new h3.n() { // from class: L2.J
                /* JADX WARN: Code duplicated, block: B:475:0x0856  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                private final void a(h3.m mVar, h3.o oVar2) {
                    Object objE;
                    Object objE2;
                    String str2;
                    Boolean bool;
                    Object objE3;
                    LinkedHashMap linkedHashMap;
                    Set<Map.Entry> setEntrySet;
                    String string;
                    String string2;
                    final X x;
                    final MainActivity mainActivity2 = mainActivity;
                    MainActivity.Companion companion = MainActivity.f4623n0;
                    K3.i.e(mVar, "call");
                    String str3 = mVar.f5976a;
                    if (str3 != null) {
                        boolean zBooleanValue = false;
                        switch (str3.hashCode()) {
                            case -2096263152:
                                if (str3.equals("stopForegroundService")) {
                                    mainActivity2.stopService(new Intent(mainActivity2, (Class<?>) DeviceConnectionService.class));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case -1822313338:
                                if (str3.equals("restoreUploadNetworkBinding")) {
                                    ConnectivityManager connectivityManager = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    K3.i.b(connectivityManager);
                                    Integer num = (Integer) mVar.a("id");
                                    synchronized (mainActivity2) {
                                        X x4 = mainActivity2.f4640R;
                                        if (x4 == null) {
                                            str2 = "superseded";
                                        } else {
                                            int i18 = x4.f1028a;
                                            if (num != null && i18 == num.intValue()) {
                                                mainActivity2.f4640R = null;
                                                try {
                                                    objE = Boolean.valueOf(connectivityManager.bindProcessToNetwork(x4.f1029b));
                                                } catch (Throwable th3) {
                                                    objE = p095w1.g.e(th3);
                                                }
                                                Object obj = Boolean.FALSE;
                                                if (objE instanceof p097w3.d) {
                                                    objE = obj;
                                                }
                                                if (((Boolean) objE).booleanValue()) {
                                                    str2 = "restored";
                                                } else if (x4.f1029b != null) {
                                                    try {
                                                        objE2 = Boolean.valueOf(connectivityManager.bindProcessToNetwork(null));
                                                    } catch (Throwable th4) {
                                                        objE2 = p095w1.g.e(th4);
                                                    }
                                                    Object obj2 = Boolean.FALSE;
                                                    if (objE2 instanceof p097w3.d) {
                                                        objE2 = obj2;
                                                    }
                                                    if (((Boolean) objE2).booleanValue()) {
                                                        str2 = "default";
                                                    } else {
                                                        str2 = "failed";
                                                    }
                                                } else {
                                                    str2 = "failed";
                                                }
                                            } else {
                                                str2 = "superseded";
                                            }
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(str2);
                                    return;
                                }
                                break;
                            case -1559734937:
                                if (str3.equals("isHuaweiDevice")) {
                                    String lowerCase = (Build.BRAND + " " + Build.MANUFACTURER).toLowerCase(Locale.ROOT);
                                    K3.i.d(lowerCase, "toLowerCase(...)");
                                    ((M2.f) oVar2).c(Boolean.valueOf(T3.o.R(lowerCase, "huawei", false) || T3.o.R(lowerCase, "honor", false)));
                                    return;
                                }
                                break;
                            case -1555293673:
                                if (str3.equals("bindProcessToCellular")) {
                                    final M2.f fVar = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.r
                                        @Override // J3.a
                                        public final Object invoke() {
                                            boolean zC;
                                            MainActivity mainActivity3 = mainActivity2;
                                            M2.f fVar2 = fVar;
                                            W0 w4 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w4 == null) {
                                                w4 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w4;
                                            }
                                            if (w4.n(5000L)) {
                                                synchronized (mainActivity3) {
                                                    MainActivity.Companion companion2 = MainActivity.f4623n0;
                                                    zC = w4.c();
                                                    if (zC) {
                                                        mainActivity3.f4640R = null;
                                                    }
                                                }
                                                handler.post(new I(fVar2, zC, 3));
                                            } else {
                                                handler.post(new K(fVar2, 0));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case -1191468605:
                                if (str3.equals("getAvailableStorageGB")) {
                                    try {
                                        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                        ((M2.f) oVar2).c(Double.valueOf((statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1.073741824E9d));
                                        return;
                                    } catch (Exception unused2) {
                                        ((M2.f) oVar2).c(null);
                                        return;
                                    }
                                }
                                break;
                            case -1154065019:
                                if (str3.equals("hasCellularInternet")) {
                                    Object systemService = mainActivity2.getSystemService("connectivity");
                                    K3.i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                    ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService;
                                    Network[] allNetworks = connectivityManager2.getAllNetworks();
                                    K3.i.d(allNetworks, "getAllNetworks(...)");
                                    for (Network network : allNetworks) {
                                        NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(network);
                                        if (networkCapabilities != null && networkCapabilities.hasTransport(0) && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
                                            zBooleanValue = true;
                                            ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case -1131196862:
                                if (str3.equals("bindProcessToWifi")) {
                                    W0 w4 = mainActivity2.f4635M;
                                    if (w4 == null) {
                                        w4 = new W0(mainActivity2, 3);
                                        mainActivity2.f4635M = w4;
                                    }
                                    J2.a aVar = new J2.a(2, w4);
                                    synchronized (mainActivity2) {
                                        bool = (Boolean) aVar.invoke();
                                        if (bool.booleanValue()) {
                                            mainActivity2.f4640R = null;
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(bool);
                                    return;
                                }
                                break;
                            case -1115092550:
                                if (str3.equals("connectToWifi")) {
                                    String str4 = (String) mVar.a("ssid");
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    String str5 = str4;
                                    String str6 = (String) mVar.a("password");
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    String str7 = str6;
                                    if (Build.VERSION.SDK_INT < 29 || str5.length() == 0) {
                                        ((M2.f) oVar2).c(Boolean.FALSE);
                                        return;
                                    }
                                    final ConnectivityManager connectivityManager3 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    Network network2 = mainActivity2.f4637O;
                                    if (network2 != null && K3.i.a(mainActivity2.f4638P, str5)) {
                                        try {
                                            objE3 = connectivityManager3.getNetworkCapabilities(network2);
                                        } catch (Throwable th5) {
                                            objE3 = p095w1.g.e(th5);
                                        }
                                        if (objE3 instanceof p097w3.d) {
                                            objE3 = null;
                                        }
                                        NetworkCapabilities networkCapabilities2 = (NetworkCapabilities) objE3;
                                        if (networkCapabilities2 != null && networkCapabilities2.hasTransport(1)) {
                                            synchronized (mainActivity2) {
                                                if (connectivityManager3.bindProcessToNetwork(network2)) {
                                                    mainActivity2.f4640R = null;
                                                }
                                                break;
                                            }
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                    }
                                    Network network3 = mainActivity2.f4637O;
                                    if (network3 != null && K3.i.a(connectivityManager3.getBoundNetworkForProcess(), network3)) {
                                        synchronized (mainActivity2) {
                                            if (connectivityManager3.bindProcessToNetwork(null)) {
                                                mainActivity2.f4640R = null;
                                            }
                                        }
                                    }
                                    Z z6 = mainActivity2.f4636N;
                                    if (z6 != null) {
                                        try {
                                            connectivityManager3.unregisterNetworkCallback(z6);
                                        } catch (Throwable th6) {
                                            p095w1.g.e(th6);
                                        }
                                    }
                                    mainActivity2.f4636N = null;
                                    mainActivity2.f4637O = null;
                                    mainActivity2.f4638P = null;
                                    WifiNetworkSpecifier.Builder ssid = E.L.c().setSsid(str5);
                                    K3.i.d(ssid, "setSsid(...)");
                                    if (str7.length() > 0) {
                                        ssid.setWpa2Passphrase(str7);
                                    }
                                    final NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).removeCapability(12).setNetworkSpecifier(AbstractC0061l.n(ssid.build())).build();
                                    final K3.o oVar3 = new K3.o();
                                    final M2.f fVar2 = (M2.f) oVar2;
                                    final Z z7 = new Z(network3, mainActivity2, str5, connectivityManager3, oVar3, fVar2);
                                    mainActivity2.f4636N = z7;
                                    Runnable runnable = new Runnable() { // from class: L2.Q
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ConnectivityManager connectivityManager4 = connectivityManager3;
                                            NetworkRequest networkRequest = networkRequestBuild;
                                            MainActivity mainActivity3 = mainActivity2;
                                            Z z8 = mainActivity3.f4636N;
                                            Z z9 = z7;
                                            if (z8 != z9) {
                                                return;
                                            }
                                            try {
                                                connectivityManager4.requestNetwork(networkRequest, z9);
                                            } catch (RuntimeException e5) {
                                                mainActivity3.f4636N = null;
                                                mainActivity3.f4637O = null;
                                                mainActivity3.f4638P = null;
                                                K3.o oVar4 = oVar3;
                                                if (oVar4.f897k) {
                                                    return;
                                                }
                                                oVar4.f897k = true;
                                                fVar2.b("WIFI_REQUEST_FAILED", e5.getMessage(), null);
                                            }
                                        }
                                    };
                                    if (network3 != null) {
                                        mainActivity2.f4639Q.postDelayed(runnable, 350L);
                                        return;
                                    } else {
                                        runnable.run();
                                        return;
                                    }
                                }
                                break;
                            case -968171806:
                                if (str3.equals("isWifiEnabled")) {
                                    Object systemService2 = mainActivity2.getApplicationContext().getSystemService("wifi");
                                    WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
                                    if (wifiManager != null && wifiManager.isWifiEnabled()) {
                                        zBooleanValue = true;
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case -903509049:
                                if (str3.equals("openBluetoothSettings")) {
                                    mainActivity2.getClass();
                                    for (Intent intent3 : p100x3.f.q(new Intent[]{new Intent("android.settings.BLUETOOTH_SETTINGS"), new Intent("android.settings.WIRELESS_SETTINGS")})) {
                                        try {
                                            mainActivity2.startActivity(intent3);
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        } catch (Exception e5) {
                                            Log.w("MCG_MainActivity", "无法打开蓝牙设置页面: " + intent3, e5);
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.FALSE);
                                    return;
                                }
                                break;
                            case -608175086:
                                if (str3.equals("cellularDownload")) {
                                    String str8 = (String) mVar.a("url");
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    final String str9 = str8;
                                    String str10 = (String) mVar.a("filePath");
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    final String str11 = str10;
                                    Map map = (Map) mVar.a("headers");
                                    if (map == null) {
                                        map = p100x3.p.f9258k;
                                    }
                                    final Map map2 = map;
                                    Integer num2 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue = num2 != null ? num2.intValue() : 600000;
                                    final M2.f fVar3 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.p
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r10v0 */
                                        /* JADX WARN: Type inference failed for: r10v1 */
                                        /* JADX WARN: Type inference failed for: r10v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str12 = str11;
                                            Map map3 = map2;
                                            int i19 = iIntValue;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w5 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w5 == null) {
                                                w5 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w5;
                                            }
                                            boolean zN = w5.n(5000L);
                                            M2.f fVar4 = fVar3;
                                            if (zN) {
                                                Network network4 = (Network) w5.n;
                                                String str13 = str9;
                                                ?? r10 = 0;
                                                try {
                                                    if (network4 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法下载: ".concat(str13));
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network4.openConnection(new URL(str13));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("GET");
                                                                httpURLConnection.setConnectTimeout(i19);
                                                                httpURLConnection.setReadTimeout(i19);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry : map3.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                }
                                                                int responseCode = httpURLConnection.getResponseCode();
                                                                if (200 > responseCode || responseCode >= 300) {
                                                                    InputStream errorStream = httpURLConnection.getErrorStream();
                                                                    if (errorStream != null) {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, T3.a.f2007a), 8192);
                                                                        try {
                                                                            strW = p000a.a.W(bufferedReader);
                                                                            bufferedReader.close();
                                                                        } catch (Throwable th7) {
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th8) {
                                                                                k2.a.i(bufferedReader, th7);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strW = null;
                                                                    }
                                                                    Log.e("CellularSocketHelper", "蜂窝下载失败: " + str13 + ", code=" + responseCode);
                                                                    if (strW == null) {
                                                                        strW = "HTTP " + responseCode;
                                                                    }
                                                                    c0053d = new C0053d(responseCode, null, strW, false);
                                                                } else {
                                                                    File file = new File(str12);
                                                                    File parentFile = file.getParentFile();
                                                                    if (parentFile != null && !parentFile.exists()) {
                                                                        parentFile.mkdirs();
                                                                    }
                                                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                                    try {
                                                                        try {
                                                                            byte[] bArr = new byte[8192];
                                                                            while (true) {
                                                                                int i110 = bufferedInputStream.read(bArr);
                                                                                if (i110 == -1) {
                                                                                    break;
                                                                                }
                                                                                fileOutputStream.write(bArr, 0, i110);
                                                                                try {
                                                                                    throw th12;
                                                                                } catch (Throwable th9) {
                                                                                    k2.a.i(fileOutputStream, th12);
                                                                                    throw th9;
                                                                                }
                                                                            }
                                                                            fileOutputStream.flush();
                                                                            bufferedInputStream.close();
                                                                            fileOutputStream.close();
                                                                            Log.i("CellularSocketHelper", "蜂窝下载完成: " + str13 + " -> " + str12);
                                                                            c0053d = new C0053d(responseCode, null, null, true);
                                                                        } catch (Throwable th10) {
                                                                            try {
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                k2.a.i(bufferedInputStream, th10);
                                                                                throw th11;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th12) {
                                                                        throw th12;
                                                                    }
                                                                }
                                                                httpURLConnection.disconnect();
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                Log.e("CellularSocketHelper", "蜂窝下载异常: " + str13, e);
                                                                C0053d c0053d2 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d2;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (r10 != 0) {
                                                                r10.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar4, c0053d, 1));
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r10 = network4;
                                                }
                                            } else {
                                                handler.post(new K(fVar4, 3));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case -454474302:
                                if (str3.equals("openWifiSettings")) {
                                    mainActivity2.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case -208530204:
                                if (str3.equals("cellularHttpGet")) {
                                    String str12 = (String) mVar.a("url");
                                    if (str12 == null) {
                                        str12 = "";
                                    }
                                    final String str13 = str12;
                                    Map map3 = (Map) mVar.a("headers");
                                    if (map3 == null) {
                                        map3 = p100x3.p.f9258k;
                                    }
                                    final Map map4 = map3;
                                    Integer num3 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue2 = num3 != null ? num3.intValue() : 30000;
                                    Boolean bool2 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
                                    final M2.f fVar4 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.q
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r11v0 */
                                        /* JADX WARN: Type inference failed for: r11v1 */
                                        /* JADX WARN: Type inference failed for: r11v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str14 = str13;
                                            Map map5 = map4;
                                            int i19 = iIntValue2;
                                            boolean z8 = zBooleanValue2;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w5 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w5 == null) {
                                                w5 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w5;
                                            }
                                            boolean zN = w5.n(5000L);
                                            M2.f fVar5 = fVar4;
                                            if (zN) {
                                                Network network4 = (Network) w5.n;
                                                ?? r11 = 0;
                                                try {
                                                    if (network4 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法发送 HTTP 请求");
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network4.openConnection(new URL(str14));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("GET");
                                                                httpURLConnection.setInstanceFollowRedirects(z8);
                                                                httpURLConnection.setConnectTimeout(i19);
                                                                httpURLConnection.setReadTimeout(i19);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry : map5.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                }
                                                                int responseCode = httpURLConnection.getResponseCode();
                                                                if (200 > responseCode || responseCode >= 300) {
                                                                    InputStream errorStream = httpURLConnection.getErrorStream();
                                                                    if (errorStream != null) {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, T3.a.f2007a), 8192);
                                                                        try {
                                                                            String strW2 = p000a.a.W(bufferedReader);
                                                                            bufferedReader.close();
                                                                            strW = strW2;
                                                                        } catch (Throwable th7) {
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th8) {
                                                                                k2.a.i(bufferedReader, th7);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strW = null;
                                                                    }
                                                                } else {
                                                                    InputStream inputStream = httpURLConnection.getInputStream();
                                                                    K3.i.d(inputStream, "getInputStream(...)");
                                                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, T3.a.f2007a), 8192);
                                                                    try {
                                                                        strW = p000a.a.W(bufferedReader2);
                                                                        bufferedReader2.close();
                                                                    } catch (Throwable th9) {
                                                                        try {
                                                                            throw th9;
                                                                        } catch (Throwable th10) {
                                                                            k2.a.i(bufferedReader2, th9);
                                                                            throw th10;
                                                                        }
                                                                    }
                                                                }
                                                                Log.i("CellularSocketHelper", "蜂窝 HTTP GET 完成: " + str14 + ", code=" + responseCode);
                                                                C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                                                                httpURLConnection.disconnect();
                                                                c0053d = c0053d2;
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                Log.e("CellularSocketHelper", "蜂窝 HTTP GET 失败: " + str14, e);
                                                                C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d3;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            if (r11 != 0) {
                                                                r11.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar5, c0053d, 3));
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    r11 = network4;
                                                }
                                            } else {
                                                handler.post(new K(fVar5, 5));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 141465131:
                                if (str3.equals("unbindProcessFromNetwork")) {
                                    ConnectivityManager connectivityManager4 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    synchronized (mainActivity2) {
                                        if (connectivityManager4.bindProcessToNetwork(null)) {
                                            mainActivity2.f4640R = null;
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 192633603:
                                if (str3.equals("cellularMultipartUpload")) {
                                    String str14 = (String) mVar.a("url");
                                    if (str14 == null) {
                                        str14 = "";
                                    }
                                    final String str15 = str14;
                                    Map map5 = (Map) mVar.a("headers");
                                    if (map5 == null) {
                                        map5 = p100x3.p.f9258k;
                                    }
                                    Set<Map.Entry> setEntrySet2 = map5.entrySet();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Map.Entry entry : setEntrySet2) {
                                        Object key = entry.getKey();
                                        Object value = entry.getValue();
                                        String str16 = key instanceof String ? (String) key : null;
                                        p097w3.c cVar5 = (str16 == null || value == null || (string2 = value.toString()) == null) ? null : new p097w3.c(str16, string2);
                                        if (cVar5 != null) {
                                            arrayList2.add(cVar5);
                                        }
                                    }
                                    final Map mapS = p100x3.r.s(arrayList2);
                                    Map map6 = (Map) mVar.a("fields");
                                    if (map6 == null) {
                                        map6 = p100x3.p.f9258k;
                                    }
                                    Set<Map.Entry> setEntrySet3 = map6.entrySet();
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Map.Entry entry2 : setEntrySet3) {
                                        Object key2 = entry2.getKey();
                                        Object value2 = entry2.getValue();
                                        String str17 = key2 instanceof String ? (String) key2 : null;
                                        p097w3.c cVar6 = (str17 == null || value2 == null || (string = value2.toString()) == null) ? null : new p097w3.c(str17, string);
                                        if (cVar6 != null) {
                                            arrayList3.add(cVar6);
                                        }
                                    }
                                    final Map mapS2 = p100x3.r.s(arrayList3);
                                    Iterable iterable = (List) mVar.a("files");
                                    if (iterable == null) {
                                        iterable = p100x3.o.f9257k;
                                    }
                                    final ArrayList arrayList4 = new ArrayList();
                                    for (Object obj3 : iterable) {
                                        Map map7 = obj3 instanceof Map ? (Map) obj3 : null;
                                        if (map7 == null || (setEntrySet = map7.entrySet()) == null) {
                                            linkedHashMap = null;
                                        } else {
                                            int iO = p100x3.r.o(p100x3.i.p(setEntrySet));
                                            if (iO < 16) {
                                                iO = 16;
                                            }
                                            linkedHashMap = new LinkedHashMap(iO);
                                            for (Map.Entry entry3 : setEntrySet) {
                                                linkedHashMap.put(String.valueOf(entry3.getKey()), entry3.getValue());
                                            }
                                        }
                                        if (linkedHashMap != null) {
                                            arrayList4.add(linkedHashMap);
                                        }
                                    }
                                    String str18 = (String) mVar.a("fileField");
                                    if (str18 == null) {
                                        str18 = "files";
                                    }
                                    final String str19 = str18;
                                    Integer num4 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue3 = num4 != null ? num4.intValue() : 300000;
                                    Boolean bool3 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
                                    final M2.f fVar5 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.o
                                        @Override // J3.a
                                        public final Object invoke() {
                                            MainActivity mainActivity3 = mainActivity2;
                                            String str20 = str15;
                                            ArrayList arrayList5 = arrayList4;
                                            Map map8 = mapS;
                                            Map map9 = mapS2;
                                            String str21 = str19;
                                            int i19 = iIntValue3;
                                            boolean z8 = zBooleanValue3;
                                            M2.f fVar6 = fVar5;
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            try {
                                                W0 w5 = mainActivity3.f4635M;
                                                Handler handler = mainActivity3.f4639Q;
                                                if (w5 == null) {
                                                    w5 = new W0(mainActivity3, 3);
                                                    mainActivity3.f4635M = w5;
                                                }
                                                W0 w6 = w5;
                                                if (w6.n(5000L)) {
                                                    handler.post(new M(fVar6, w6.g(str20, arrayList5, map8, map9, str21, i19, z8), 0));
                                                } else {
                                                    handler.post(new K(fVar6, 2));
                                                }
                                            } catch (Exception e6) {
                                                Log.e("MCG_MainActivity", "蜂窝 multipart 上传调度异常", e6);
                                                mainActivity3.f4639Q.post(new N(fVar6, e6, 0));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 744374049:
                                if (str3.equals("beginUploadNetworkBinding")) {
                                    ConnectivityManager connectivityManager5 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    K3.i.b(connectivityManager5);
                                    synchronized (mainActivity2) {
                                        if (mainActivity2.f4640R != null) {
                                            x = null;
                                        } else {
                                            int i19 = mainActivity2.f4641S + 1;
                                            mainActivity2.f4641S = i19;
                                            x = new X(i19, connectivityManager5.getBoundNetworkForProcess());
                                            mainActivity2.f4640R = x;
                                        }
                                    }
                                    if (x == null) {
                                        ((M2.f) oVar2).c(null);
                                        return;
                                    }
                                    if (!K3.i.a(mVar.a("useCellular"), Boolean.TRUE)) {
                                        ((M2.f) oVar2).c(mainActivity2.l(x, new J2.a(1, connectivityManager5)));
                                        return;
                                    }
                                    final W0 w5 = mainActivity2.f4635M;
                                    if (w5 == null) {
                                        w5 = new W0(mainActivity2, 3);
                                        mainActivity2.f4635M = w5;
                                    }
                                    final M2.f fVar6 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.m
                                        @Override // J3.a
                                        public final Object invoke() {
                                            Object objE4;
                                            W0 w6 = w5;
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            try {
                                                objE4 = Boolean.valueOf(w6.n(5000L));
                                            } catch (Throwable th7) {
                                                objE4 = p095w1.g.e(th7);
                                            }
                                            Object obj4 = Boolean.FALSE;
                                            if (objE4 instanceof p097w3.d) {
                                                objE4 = obj4;
                                            }
                                            boolean zBooleanValue4 = ((Boolean) objE4).booleanValue();
                                            MainActivity mainActivity3 = mainActivity2;
                                            mainActivity3.f4639Q.post(new L(fVar6, mainActivity3, x, zBooleanValue4, w6));
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 895730992:
                                if (str3.equals("hasWifiInternet")) {
                                    Object systemService3 = mainActivity2.getSystemService("connectivity");
                                    K3.i.c(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                    ConnectivityManager connectivityManager6 = (ConnectivityManager) systemService3;
                                    Network[] allNetworks2 = connectivityManager6.getAllNetworks();
                                    K3.i.d(allNetworks2, "getAllNetworks(...)");
                                    for (Network network4 : allNetworks2) {
                                        NetworkCapabilities networkCapabilities3 = connectivityManager6.getNetworkCapabilities(network4);
                                        if (networkCapabilities3 != null && networkCapabilities3.hasTransport(1) && networkCapabilities3.hasCapability(12) && networkCapabilities3.hasCapability(16)) {
                                            zBooleanValue = true;
                                            ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case 1102541928:
                                if (str3.equals("openHotspotSettings")) {
                                    mainActivity2.getClass();
                                    for (String str20 : p100x3.f.q(new String[]{"android.settings.TETHER_SETTINGS", "android.settings.WIRELESS_SETTINGS"})) {
                                        try {
                                            mainActivity2.startActivity(new Intent(str20));
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        } catch (ActivityNotFoundException e6) {
                                            Log.w("MCG_MainActivity", "无法打开热点设置页面: action=" + str20, e6);
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.FALSE);
                                    return;
                                }
                                break;
                            case 1206469164:
                                if (str3.equals("isNearbyWifiPermissionRequired")) {
                                    ((M2.f) oVar2).c(Boolean.valueOf(Build.VERSION.SDK_INT >= 33));
                                    return;
                                }
                                break;
                            case 1207771056:
                                if (str3.equals("startForegroundService")) {
                                    Intent intent4 = new Intent(mainActivity2, (Class<?>) DeviceConnectionService.class);
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        mainActivity2.startForegroundService(intent4);
                                    } else {
                                        mainActivity2.startService(intent4);
                                    }
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 1209109262:
                                if (str3.equals("buildStoreZip")) {
                                    String str21 = (String) mVar.a("zipPath");
                                    if (str21 == null) {
                                        str21 = "";
                                    }
                                    List list = (List) mVar.a("entries");
                                    if (list == null) {
                                        list = p100x3.o.f9257k;
                                    }
                                    Boolean bool4 = (Boolean) mVar.a("strict");
                                    new Thread(new L(str21, list, bool4 != null ? bool4.booleanValue() : false, mainActivity2, (M2.f) oVar2)).start();
                                    return;
                                }
                                break;
                            case 1215036613:
                                if (str3.equals("openWifiPanel")) {
                                    mainActivity2.startActivity((Build.VERSION.SDK_INT >= 29 ? new Intent("android.settings.panel.action.WIFI") : new Intent("android.settings.WIFI_SETTINGS")).addFlags(268435456));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 1911461180:
                                if (str3.equals("isHotspotEnabled")) {
                                    Object systemService4 = mainActivity2.getApplicationContext().getSystemService("wifi");
                                    WifiManager wifiManager2 = systemService4 instanceof WifiManager ? (WifiManager) systemService4 : null;
                                    if (wifiManager2 != null) {
                                        try {
                                            Method declaredMethod = wifiManager2.getClass().getDeclaredMethod("isWifiApEnabled", null);
                                            declaredMethod.setAccessible(true);
                                            Object objInvoke = declaredMethod.invoke(wifiManager2, null);
                                            K3.i.c(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                        } catch (Exception e7) {
                                            Log.w("MCG_MainActivity", "读取个人热点状态失败", e7);
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case 2039817991:
                                if (str3.equals("elapsedRealtime")) {
                                    ((M2.f) oVar2).c(Long.valueOf(SystemClock.elapsedRealtime()));
                                    return;
                                }
                                break;
                            case 2125776082:
                                if (str3.equals("cellularHttpPost")) {
                                    String str22 = (String) mVar.a("url");
                                    if (str22 == null) {
                                        str22 = "";
                                    }
                                    final String str23 = str22;
                                    String str24 = (String) mVar.a(SentryLogEvent.JsonKeys.BODY);
                                    if (str24 == null) {
                                        str24 = "";
                                    }
                                    final String str25 = str24;
                                    Map map8 = (Map) mVar.a("headers");
                                    if (map8 == null) {
                                        map8 = p100x3.p.f9258k;
                                    }
                                    final Map map9 = map8;
                                    Integer num5 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue4 = num5 != null ? num5.intValue() : 30000;
                                    Boolean bool5 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue4 = bool5 != null ? bool5.booleanValue() : true;
                                    final M2.f fVar7 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.n
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r12v0 */
                                        /* JADX WARN: Type inference failed for: r12v1 */
                                        /* JADX WARN: Type inference failed for: r12v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str26 = str23;
                                            String str27 = str25;
                                            Map map10 = map9;
                                            int i110 = iIntValue4;
                                            boolean z8 = zBooleanValue4;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w6 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w6 == null) {
                                                w6 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w6;
                                            }
                                            boolean zN = w6.n(5000L);
                                            M2.f fVar8 = fVar7;
                                            if (zN) {
                                                Network network5 = (Network) w6.n;
                                                ?? r12 = 0;
                                                try {
                                                    if (network5 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法发送 HTTP 请求");
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network5.openConnection(new URL(str26));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("POST");
                                                                httpURLConnection.setInstanceFollowRedirects(z8);
                                                                httpURLConnection.setConnectTimeout(i110);
                                                                httpURLConnection.setReadTimeout(i110);
                                                                httpURLConnection.setDoOutput(true);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry4 : map10.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry4.getKey(), (String) entry4.getValue());
                                                                }
                                                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                                                try {
                                                                    Charset charset = T3.a.f2007a;
                                                                    byte[] bytes = str27.getBytes(charset);
                                                                    K3.i.d(bytes, "getBytes(...)");
                                                                    outputStream.write(bytes);
                                                                    outputStream.flush();
                                                                    outputStream.close();
                                                                    int responseCode = httpURLConnection.getResponseCode();
                                                                    if (200 > responseCode || responseCode >= 300) {
                                                                        InputStream errorStream = httpURLConnection.getErrorStream();
                                                                        if (errorStream != null) {
                                                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charset), 8192);
                                                                            try {
                                                                                strW = p000a.a.W(bufferedReader);
                                                                                bufferedReader.close();
                                                                            } catch (Throwable th7) {
                                                                                try {
                                                                                    throw th7;
                                                                                } catch (Throwable th8) {
                                                                                    k2.a.i(bufferedReader, th7);
                                                                                    throw th8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            strW = null;
                                                                        }
                                                                    } else {
                                                                        InputStream inputStream = httpURLConnection.getInputStream();
                                                                        K3.i.d(inputStream, "getInputStream(...)");
                                                                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                                                                        try {
                                                                            strW = p000a.a.W(bufferedReader2);
                                                                            bufferedReader2.close();
                                                                        } catch (Throwable th9) {
                                                                            try {
                                                                                throw th9;
                                                                            } catch (Throwable th10) {
                                                                                k2.a.i(bufferedReader2, th9);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    Log.i("CellularSocketHelper", "蜂窝 HTTP POST 完成: " + str26 + ", code=" + responseCode);
                                                                    C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                                                                    httpURLConnection.disconnect();
                                                                    c0053d = c0053d2;
                                                                } catch (Throwable th11) {
                                                                    try {
                                                                        throw th11;
                                                                    } catch (Throwable th12) {
                                                                        k2.a.i(outputStream, th11);
                                                                        throw th12;
                                                                    }
                                                                }
                                                            } catch (Exception e8) {
                                                                e = e8;
                                                                Log.e("CellularSocketHelper", "蜂窝 HTTP POST 失败: " + str26, e);
                                                                C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d3;
                                                            }
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (r12 != 0) {
                                                                r12.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar8, c0053d, 2));
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r12 = network5;
                                                }
                                            } else {
                                                handler.post(new K(fVar8, 4));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                        }
                    }
                    ((M2.f) oVar2).a();
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Serializable] */
                @Override // h3.n
                public final void onMethodCall(h3.m mVar, h3.o oVar2) {
                    final int iIntValue;
                    int i18 = i14;
                    MainActivity mainActivity2 = mainActivity;
                    switch (i18) {
                        case 0:
                            MainActivity.Companion companion = MainActivity.f4623n0;
                            K3.i.e(mVar, "call");
                            String str2 = mVar.f5976a;
                            if (str2 != null) {
                                try {
                                    switch (str2.hashCode()) {
                                        case -1884274053:
                                            if (str2.equals("storage")) {
                                                String absolutePath = (String) mVar.a("path");
                                                if (absolutePath == null) {
                                                    File externalFilesDir2 = mainActivity2.getExternalFilesDir(null);
                                                    if (externalFilesDir2 == null) {
                                                        externalFilesDir2 = mainActivity2.getFilesDir();
                                                    }
                                                    absolutePath = externalFilesDir2.getAbsolutePath();
                                                }
                                                K3.i.b(absolutePath);
                                                StatFs statFs = new StatFs(absolutePath);
                                                ((M2.f) oVar2).c(p100x3.r.q(new p097w3.c("availableBytes", Long.valueOf(statFs.getAvailableBytes())), new p097w3.c("totalBytes", Long.valueOf(statFs.getTotalBytes()))));
                                                return;
                                            }
                                            break;
                                            break;
                                        case -1124415582:
                                            if (str2.equals("configureNotifications")) {
                                                Object obj = mVar.f5977b;
                                                Map map = obj instanceof Map ? (Map) obj : null;
                                                if (map == null) {
                                                    map = p100x3.p.f9258k;
                                                }
                                                Set<Map.Entry> setEntrySet = map.entrySet();
                                                ArrayList arrayList2 = new ArrayList();
                                                for (Map.Entry entry : setEntrySet) {
                                                    Object key = entry.getKey();
                                                    Object value = entry.getValue();
                                                    p097w3.c cVar5 = ((key instanceof String) && (value instanceof String)) ? new p097w3.c(key, value) : null;
                                                    if (cVar5 != null) {
                                                        arrayList2.add(cVar5);
                                                    }
                                                }
                                                Map mapS = p100x3.r.s(arrayList2);
                                                Object obj2 = OdinCaptureService.f4682o;
                                                L1.g.e(mainActivity2, mapS);
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        case 3540994:
                                            if (str2.equals("stop")) {
                                                i0.f1096a.h("");
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        case 109757538:
                                            if (str2.equals("start")) {
                                                i0 i0Var3 = i0.f1096a;
                                                String str3 = (String) mVar.a("parent");
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                String str4 = (String) mVar.a("name");
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                String str5 = (String) mVar.a("key");
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                Map mapG = i0.g(str3, str4, str5);
                                                Intent intent3 = new Intent(mainActivity2, (Class<?>) OdinCaptureService.class);
                                                try {
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                        mainActivity2.startForegroundService(intent3);
                                                    } else {
                                                        mainActivity2.startService(intent3);
                                                    }
                                                    ((M2.f) oVar2).c(mapG);
                                                    return;
                                                } catch (Exception e5) {
                                                    i0.f1096a.h("");
                                                    throw e5;
                                                }
                                            }
                                            break;
                                            break;
                                        case 284874180:
                                            if (str2.equals(SentryStackTrace.JsonKeys.SNAPSHOT)) {
                                                i0 i0Var4 = i0.f1096a;
                                                ((M2.f) oVar2).c(i0.f());
                                                return;
                                            }
                                            break;
                                        case 483103770:
                                            if (str2.equals("getDeviceInfo")) {
                                                if (i0.f1099e.compareAndSet(false, true)) {
                                                    i0.f1098c.execute(new K((M2.f) oVar2, 6));
                                                    return;
                                                } else {
                                                    ((M2.f) oVar2).b("ODIN_QUERY_BUSY", "上一查询尚未完成", null);
                                                    return;
                                                }
                                            }
                                            break;
                                            break;
                                        case 1489015447:
                                            if (str2.equals("retryPermission")) {
                                                UsbBridge.requestPermissionFromNative();
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        default:
                                            break;
                                    }
                                } catch (Exception e6) {
                                    Log.e("OdinCapture", "Odin bridge failed: " + str2, e6);
                                    ((M2.f) oVar2).b("ODIN_OPERATION_FAILED", e6.getMessage(), null);
                                    return;
                                }
                            }
                            ((M2.f) oVar2).a();
                            return;
                        case 1:
                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                            K3.i.e(mVar, "call");
                            final MainActivity mainActivity3 = mainActivity;
                            final W0 w4 = mainActivity3.f4635M;
                            K3.i.b(w4);
                            String str6 = mVar.f5976a;
                            if (str6 != null) {
                                switch (str6.hashCode()) {
                                    case -1650803129:
                                        if (str6.equals("startContinuousRead")) {
                                            Integer num = (Integer) mVar.a("socketId");
                                            iIntValue = num != null ? num.intValue() : -1;
                                            final C0055f c0055f = (C0055f) ((ConcurrentHashMap) w4.f7005m).get(Integer.valueOf(iIntValue));
                                            if (c0055f != null) {
                                                c0055f.d = p093w.k.k(A2.j.i(iIntValue, "cellular-read-"), new J3.a() { // from class: L2.a
                                                    @Override // J3.a
                                                    public final Object invoke() {
                                                        Handler handler;
                                                        RunnableC0052c runnableC0052c;
                                                        int i19;
                                                        C0055f c0055f2 = c0055f;
                                                        Socket socket = c0055f2.f1078a;
                                                        W0 w5 = w4;
                                                        int i110 = iIntValue;
                                                        byte[] bArr = new byte[4096];
                                                        try {
                                                            try {
                                                                socket.setSoTimeout(0);
                                                                while (!Thread.currentThread().isInterrupted() && !socket.isClosed() && (i19 = c0055f2.f1079b.read(bArr)) != -1) {
                                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i19);
                                                                    K3.i.d(bArrCopyOf, "copyOf(...)");
                                                                    ((Handler) w5.f7007p).post(new RunnableC0051b(w5, i110, bArrCopyOf, 0));
                                                                }
                                                                handler = (Handler) w5.f7007p;
                                                                runnableC0052c = new RunnableC0052c(i110, 0, w5);
                                                            } catch (Exception e7) {
                                                                if (!socket.isClosed()) {
                                                                    Log.e("CellularSocketHelper", "持续读取异常: socketId=" + i110, e7);
                                                                    ((Handler) w5.f7007p).post(new RunnableC0051b(w5, i110, e7, 1));
                                                                }
                                                                handler = (Handler) w5.f7007p;
                                                                runnableC0052c = new RunnableC0052c(i110, 0, w5);
                                                            }
                                                            handler.post(runnableC0052c);
                                                            return p097w3.h.f9088a;
                                                        } catch (Throwable th3) {
                                                            ((Handler) w5.f7007p).post(new RunnableC0052c(i110, 0, w5));
                                                            throw th3;
                                                        }
                                                    }
                                                }, 21);
                                            }
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 95683:
                                        if (str6.equals("sendBytes")) {
                                            Integer num2 = (Integer) mVar.a("socketId");
                                            int iIntValue2 = num2 != null ? num2.intValue() : -1;
                                            byte[] bArr = (byte[]) mVar.a("data");
                                            if (bArr == null) {
                                                bArr = new byte[0];
                                            }
                                            new Thread(new B(w4, iIntValue2, bArr, mainActivity3, (M2.f) oVar2, 1)).start();
                                            return;
                                        }
                                        break;
                                    case 94756344:
                                        if (str6.equals("close")) {
                                            Integer num3 = (Integer) mVar.a("socketId");
                                            w4.d(num3 != null ? num3.intValue() : -1);
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 484988345:
                                        if (str6.equals("sendString")) {
                                            Integer num4 = (Integer) mVar.a("socketId");
                                            int iIntValue3 = num4 != null ? num4.intValue() : -1;
                                            String str7 = (String) mVar.a("data");
                                            new Thread(new B(w4, iIntValue3, str7 == null ? "" : str7, mainActivity3, (M2.f) oVar2, 0)).start();
                                            return;
                                        }
                                        break;
                                    case 951351530:
                                        if (str6.equals("connect")) {
                                            String str8 = (String) mVar.a("host");
                                            String str9 = str8 != null ? str8 : "";
                                            Integer num5 = (Integer) mVar.a("port");
                                            final int iIntValue4 = num5 != null ? num5.intValue() : 0;
                                            Integer num6 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            final M2.f fVar = (M2.f) oVar2;
                                            final String str10 = str9;
                                            final int iIntValue5 = num6 != null ? num6.intValue() : MetricsBatchProcessor.MAX_QUEUE_SIZE;
                                            new Thread(new Runnable() { // from class: L2.A
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i19 = iIntValue5;
                                                    MainActivity.Companion companion3 = MainActivity.f4623n0;
                                                    W0 w5 = w4;
                                                    w5.getClass();
                                                    Network network = (Network) w5.n;
                                                    String str11 = str10;
                                                    int i110 = iIntValue4;
                                                    int i111 = -1;
                                                    if (network == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用, 无法连接 " + str11 + ":" + i110);
                                                    } else {
                                                        try {
                                                            InetAddress[] allByName = network.getAllByName(str11);
                                                            K3.i.b(allByName);
                                                            if (allByName.length == 0) {
                                                                Log.e("CellularSocketHelper", "DNS解析失败: ".concat(str11));
                                                            } else {
                                                                InetAddress inetAddress = allByName[0];
                                                                Log.i("CellularSocketHelper", "蜂窝DNS解析: " + str11 + " -> " + inetAddress.getHostAddress());
                                                                Socket socketCreateSocket = network.getSocketFactory().createSocket();
                                                                socketCreateSocket.connect(new InetSocketAddress(inetAddress, i110), i19);
                                                                int iIncrementAndGet = ((AtomicInteger) w5.f7004l).incrementAndGet();
                                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w5.f7005m;
                                                                Integer numValueOf = Integer.valueOf(iIncrementAndGet);
                                                                InputStream inputStream = socketCreateSocket.getInputStream();
                                                                K3.i.d(inputStream, "getInputStream(...)");
                                                                OutputStream outputStream = socketCreateSocket.getOutputStream();
                                                                K3.i.d(outputStream, "getOutputStream(...)");
                                                                concurrentHashMap.put(numValueOf, new C0055f(socketCreateSocket, inputStream, outputStream));
                                                                Log.i("CellularSocketHelper", "蜂窝Socket连接成功: id=" + iIncrementAndGet + ", " + str11 + ":" + i110 + " (" + inetAddress.getHostAddress() + ")");
                                                                i111 = iIncrementAndGet;
                                                            }
                                                        } catch (Exception e7) {
                                                            Log.e("CellularSocketHelper", "蜂窝Socket连接失败: " + str11 + ":" + i110, e7);
                                                        }
                                                    }
                                                    mainActivity3.runOnUiThread(new H(fVar, i111, 1));
                                                }
                                            }).start();
                                            return;
                                        }
                                        break;
                                    case 1014001297:
                                        if (str6.equals("releaseCellular")) {
                                            w4.l();
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 1080375339:
                                        if (str6.equals("readAll")) {
                                            Integer num7 = (Integer) mVar.a("socketId");
                                            iIntValue = num7 != null ? num7.intValue() : -1;
                                            Integer num8 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            final M2.f fVar2 = (M2.f) oVar2;
                                            final int i19 = iIntValue;
                                            final int iIntValue6 = num8 != null ? num8.intValue() : 5000;
                                            new Thread(new Runnable() { // from class: L2.C
                                                /* JADX WARN: Code duplicated, block: B:17:0x006d A[PHI: r0
                                                  0x006d: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v5 java.lang.String) binds: [B:15:0x006a, B:19:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    String string;
                                                    int i110 = iIntValue6;
                                                    MainActivity.Companion companion3 = MainActivity.f4623n0;
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w4.f7005m;
                                                    int i111 = i19;
                                                    C0055f c0055f2 = (C0055f) concurrentHashMap.get(Integer.valueOf(i111));
                                                    String string2 = null;
                                                    if (c0055f2 != null) {
                                                        Socket socket = c0055f2.f1078a;
                                                        StringBuilder sb = new StringBuilder();
                                                        try {
                                                            socket.setSoTimeout(i110);
                                                            byte[] bArr2 = new byte[8192];
                                                            while (true) {
                                                                int i112 = c0055f2.f1079b.read(bArr2);
                                                                if (i112 == -1) {
                                                                    break;
                                                                }
                                                                sb.append(new String(bArr2, 0, i112, T3.a.f2007a));
                                                                socket.setSoTimeout(HttpStatusCodeRange.DEFAULT_MIN);
                                                            }
                                                            string2 = sb.toString();
                                                        } catch (SocketTimeoutException unused2) {
                                                            string = sb.toString();
                                                            K3.i.d(string, "toString(...)");
                                                            Log.d("CellularSocketHelper", "readAll 超时返回已读数据: " + string.length() + " 字节");
                                                            if (string.length() != 0) {
                                                                string2 = string;
                                                            }
                                                        } catch (Exception e7) {
                                                            Log.e("CellularSocketHelper", "读取数据失败: socketId=" + i111, e7);
                                                            string = sb.toString();
                                                            K3.i.d(string, "toString(...)");
                                                            if (string.length() != 0) {
                                                                string2 = string;
                                                            }
                                                        }
                                                    }
                                                    mainActivity3.runOnUiThread(new G2.b(6, fVar2, string2));
                                                }
                                            }).start();
                                            return;
                                        }
                                        break;
                                    case 1672425753:
                                        if (str6.equals("requestCellular")) {
                                            Integer num9 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            new Thread(new RunnableC0074z(w4, num9 != null ? num9.intValue() : 10000L, mainActivity3, (M2.f) oVar2)).start();
                                            return;
                                        }
                                        break;
                                }
                            }
                            ((M2.f) oVar2).a();
                            return;
                        case 2:
                            a(mVar, oVar2);
                            return;
                        default:
                            MainActivity.m(mainActivity2, mVar, (M2.f) oVar2);
                            return;
                    }
                }
            });
            new C1.i(cVar4.f2912c.f3136o, mainActivity.u).b0(new Y(mainActivity, 14));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4667v).b0(new Y(mainActivity, 15));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4668w).b0(new Y(mainActivity, 16));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.x).b0(new Y(mainActivity, 17));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.y).b0(new Y(mainActivity, 18));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4669z).b0(new Y(mainActivity, i10));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4624A).b0(new Y(mainActivity, i9));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4625B).b0(new Y(mainActivity, i14));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4626C).b0(new Y(mainActivity, i16));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4627D).b0(new Y(mainActivity, i15));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4628E).b0(new Y(mainActivity, i17));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4629F).b0(new Y(mainActivity, 6));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4630G).b0(new Y(mainActivity, 7));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4631H).b0(new Y(mainActivity, 8));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4632I).b0(new Y(mainActivity, 9));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4633J).b0(new Y(mainActivity, 10));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.f4634K).b0(new Y(mainActivity, 11));
            new C1.i(cVar4.f2912c.f3136o, mainActivity.L).b0(new Y(mainActivity, 12));
            new h3.p(cVar4.f2912c.f3136o, mainActivity.f4663q).b(new h3.n() { // from class: L2.J
                /* JADX WARN: Code duplicated, block: B:475:0x0856  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                private final void a(h3.m mVar, h3.o oVar2) {
                    Object objE;
                    Object objE2;
                    String str2;
                    Boolean bool;
                    Object objE3;
                    LinkedHashMap linkedHashMap;
                    Set<Map.Entry> setEntrySet;
                    String string;
                    String string2;
                    final X x;
                    final MainActivity mainActivity2 = mainActivity;
                    MainActivity.Companion companion = MainActivity.f4623n0;
                    K3.i.e(mVar, "call");
                    String str3 = mVar.f5976a;
                    if (str3 != null) {
                        boolean zBooleanValue = false;
                        switch (str3.hashCode()) {
                            case -2096263152:
                                if (str3.equals("stopForegroundService")) {
                                    mainActivity2.stopService(new Intent(mainActivity2, (Class<?>) DeviceConnectionService.class));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case -1822313338:
                                if (str3.equals("restoreUploadNetworkBinding")) {
                                    ConnectivityManager connectivityManager = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    K3.i.b(connectivityManager);
                                    Integer num = (Integer) mVar.a("id");
                                    synchronized (mainActivity2) {
                                        X x4 = mainActivity2.f4640R;
                                        if (x4 == null) {
                                            str2 = "superseded";
                                        } else {
                                            int i18 = x4.f1028a;
                                            if (num != null && i18 == num.intValue()) {
                                                mainActivity2.f4640R = null;
                                                try {
                                                    objE = Boolean.valueOf(connectivityManager.bindProcessToNetwork(x4.f1029b));
                                                } catch (Throwable th3) {
                                                    objE = p095w1.g.e(th3);
                                                }
                                                Object obj = Boolean.FALSE;
                                                if (objE instanceof p097w3.d) {
                                                    objE = obj;
                                                }
                                                if (((Boolean) objE).booleanValue()) {
                                                    str2 = "restored";
                                                } else if (x4.f1029b != null) {
                                                    try {
                                                        objE2 = Boolean.valueOf(connectivityManager.bindProcessToNetwork(null));
                                                    } catch (Throwable th4) {
                                                        objE2 = p095w1.g.e(th4);
                                                    }
                                                    Object obj2 = Boolean.FALSE;
                                                    if (objE2 instanceof p097w3.d) {
                                                        objE2 = obj2;
                                                    }
                                                    if (((Boolean) objE2).booleanValue()) {
                                                        str2 = "default";
                                                    } else {
                                                        str2 = "failed";
                                                    }
                                                } else {
                                                    str2 = "failed";
                                                }
                                            } else {
                                                str2 = "superseded";
                                            }
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(str2);
                                    return;
                                }
                                break;
                            case -1559734937:
                                if (str3.equals("isHuaweiDevice")) {
                                    String lowerCase = (Build.BRAND + " " + Build.MANUFACTURER).toLowerCase(Locale.ROOT);
                                    K3.i.d(lowerCase, "toLowerCase(...)");
                                    ((M2.f) oVar2).c(Boolean.valueOf(T3.o.R(lowerCase, "huawei", false) || T3.o.R(lowerCase, "honor", false)));
                                    return;
                                }
                                break;
                            case -1555293673:
                                if (str3.equals("bindProcessToCellular")) {
                                    final M2.f fVar = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.r
                                        @Override // J3.a
                                        public final Object invoke() {
                                            boolean zC;
                                            MainActivity mainActivity3 = mainActivity2;
                                            M2.f fVar2 = fVar;
                                            W0 w4 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w4 == null) {
                                                w4 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w4;
                                            }
                                            if (w4.n(5000L)) {
                                                synchronized (mainActivity3) {
                                                    MainActivity.Companion companion2 = MainActivity.f4623n0;
                                                    zC = w4.c();
                                                    if (zC) {
                                                        mainActivity3.f4640R = null;
                                                    }
                                                }
                                                handler.post(new I(fVar2, zC, 3));
                                            } else {
                                                handler.post(new K(fVar2, 0));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case -1191468605:
                                if (str3.equals("getAvailableStorageGB")) {
                                    try {
                                        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                                        ((M2.f) oVar2).c(Double.valueOf((statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1.073741824E9d));
                                        return;
                                    } catch (Exception unused2) {
                                        ((M2.f) oVar2).c(null);
                                        return;
                                    }
                                }
                                break;
                            case -1154065019:
                                if (str3.equals("hasCellularInternet")) {
                                    Object systemService = mainActivity2.getSystemService("connectivity");
                                    K3.i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                    ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService;
                                    Network[] allNetworks = connectivityManager2.getAllNetworks();
                                    K3.i.d(allNetworks, "getAllNetworks(...)");
                                    for (Network network : allNetworks) {
                                        NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(network);
                                        if (networkCapabilities != null && networkCapabilities.hasTransport(0) && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
                                            zBooleanValue = true;
                                            ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case -1131196862:
                                if (str3.equals("bindProcessToWifi")) {
                                    W0 w4 = mainActivity2.f4635M;
                                    if (w4 == null) {
                                        w4 = new W0(mainActivity2, 3);
                                        mainActivity2.f4635M = w4;
                                    }
                                    J2.a aVar = new J2.a(2, w4);
                                    synchronized (mainActivity2) {
                                        bool = (Boolean) aVar.invoke();
                                        if (bool.booleanValue()) {
                                            mainActivity2.f4640R = null;
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(bool);
                                    return;
                                }
                                break;
                            case -1115092550:
                                if (str3.equals("connectToWifi")) {
                                    String str4 = (String) mVar.a("ssid");
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    String str5 = str4;
                                    String str6 = (String) mVar.a("password");
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    String str7 = str6;
                                    if (Build.VERSION.SDK_INT < 29 || str5.length() == 0) {
                                        ((M2.f) oVar2).c(Boolean.FALSE);
                                        return;
                                    }
                                    final ConnectivityManager connectivityManager3 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    Network network2 = mainActivity2.f4637O;
                                    if (network2 != null && K3.i.a(mainActivity2.f4638P, str5)) {
                                        try {
                                            objE3 = connectivityManager3.getNetworkCapabilities(network2);
                                        } catch (Throwable th5) {
                                            objE3 = p095w1.g.e(th5);
                                        }
                                        if (objE3 instanceof p097w3.d) {
                                            objE3 = null;
                                        }
                                        NetworkCapabilities networkCapabilities2 = (NetworkCapabilities) objE3;
                                        if (networkCapabilities2 != null && networkCapabilities2.hasTransport(1)) {
                                            synchronized (mainActivity2) {
                                                if (connectivityManager3.bindProcessToNetwork(network2)) {
                                                    mainActivity2.f4640R = null;
                                                }
                                                break;
                                            }
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                    }
                                    Network network3 = mainActivity2.f4637O;
                                    if (network3 != null && K3.i.a(connectivityManager3.getBoundNetworkForProcess(), network3)) {
                                        synchronized (mainActivity2) {
                                            if (connectivityManager3.bindProcessToNetwork(null)) {
                                                mainActivity2.f4640R = null;
                                            }
                                        }
                                    }
                                    Z z6 = mainActivity2.f4636N;
                                    if (z6 != null) {
                                        try {
                                            connectivityManager3.unregisterNetworkCallback(z6);
                                        } catch (Throwable th6) {
                                            p095w1.g.e(th6);
                                        }
                                    }
                                    mainActivity2.f4636N = null;
                                    mainActivity2.f4637O = null;
                                    mainActivity2.f4638P = null;
                                    WifiNetworkSpecifier.Builder ssid = E.L.c().setSsid(str5);
                                    K3.i.d(ssid, "setSsid(...)");
                                    if (str7.length() > 0) {
                                        ssid.setWpa2Passphrase(str7);
                                    }
                                    final NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).removeCapability(12).setNetworkSpecifier(AbstractC0061l.n(ssid.build())).build();
                                    final K3.o oVar3 = new K3.o();
                                    final M2.f fVar2 = (M2.f) oVar2;
                                    final Z z7 = new Z(network3, mainActivity2, str5, connectivityManager3, oVar3, fVar2);
                                    mainActivity2.f4636N = z7;
                                    Runnable runnable = new Runnable() { // from class: L2.Q
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ConnectivityManager connectivityManager4 = connectivityManager3;
                                            NetworkRequest networkRequest = networkRequestBuild;
                                            MainActivity mainActivity3 = mainActivity2;
                                            Z z8 = mainActivity3.f4636N;
                                            Z z9 = z7;
                                            if (z8 != z9) {
                                                return;
                                            }
                                            try {
                                                connectivityManager4.requestNetwork(networkRequest, z9);
                                            } catch (RuntimeException e5) {
                                                mainActivity3.f4636N = null;
                                                mainActivity3.f4637O = null;
                                                mainActivity3.f4638P = null;
                                                K3.o oVar4 = oVar3;
                                                if (oVar4.f897k) {
                                                    return;
                                                }
                                                oVar4.f897k = true;
                                                fVar2.b("WIFI_REQUEST_FAILED", e5.getMessage(), null);
                                            }
                                        }
                                    };
                                    if (network3 != null) {
                                        mainActivity2.f4639Q.postDelayed(runnable, 350L);
                                        return;
                                    } else {
                                        runnable.run();
                                        return;
                                    }
                                }
                                break;
                            case -968171806:
                                if (str3.equals("isWifiEnabled")) {
                                    Object systemService2 = mainActivity2.getApplicationContext().getSystemService("wifi");
                                    WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
                                    if (wifiManager != null && wifiManager.isWifiEnabled()) {
                                        zBooleanValue = true;
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case -903509049:
                                if (str3.equals("openBluetoothSettings")) {
                                    mainActivity2.getClass();
                                    for (Intent intent3 : p100x3.f.q(new Intent[]{new Intent("android.settings.BLUETOOTH_SETTINGS"), new Intent("android.settings.WIRELESS_SETTINGS")})) {
                                        try {
                                            mainActivity2.startActivity(intent3);
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        } catch (Exception e5) {
                                            Log.w("MCG_MainActivity", "无法打开蓝牙设置页面: " + intent3, e5);
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.FALSE);
                                    return;
                                }
                                break;
                            case -608175086:
                                if (str3.equals("cellularDownload")) {
                                    String str8 = (String) mVar.a("url");
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    final String str9 = str8;
                                    String str10 = (String) mVar.a("filePath");
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    final String str11 = str10;
                                    Map map = (Map) mVar.a("headers");
                                    if (map == null) {
                                        map = p100x3.p.f9258k;
                                    }
                                    final Map map2 = map;
                                    Integer num2 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue = num2 != null ? num2.intValue() : 600000;
                                    final M2.f fVar3 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.p
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r10v0 */
                                        /* JADX WARN: Type inference failed for: r10v1 */
                                        /* JADX WARN: Type inference failed for: r10v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str12 = str11;
                                            Map map3 = map2;
                                            int i19 = iIntValue;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w5 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w5 == null) {
                                                w5 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w5;
                                            }
                                            boolean zN = w5.n(5000L);
                                            M2.f fVar4 = fVar3;
                                            if (zN) {
                                                Network network4 = (Network) w5.n;
                                                String str13 = str9;
                                                ?? r10 = 0;
                                                try {
                                                    if (network4 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法下载: ".concat(str13));
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network4.openConnection(new URL(str13));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("GET");
                                                                httpURLConnection.setConnectTimeout(i19);
                                                                httpURLConnection.setReadTimeout(i19);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry : map3.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                }
                                                                int responseCode = httpURLConnection.getResponseCode();
                                                                if (200 > responseCode || responseCode >= 300) {
                                                                    InputStream errorStream = httpURLConnection.getErrorStream();
                                                                    if (errorStream != null) {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, T3.a.f2007a), 8192);
                                                                        try {
                                                                            strW = p000a.a.W(bufferedReader);
                                                                            bufferedReader.close();
                                                                        } catch (Throwable th7) {
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th8) {
                                                                                k2.a.i(bufferedReader, th7);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strW = null;
                                                                    }
                                                                    Log.e("CellularSocketHelper", "蜂窝下载失败: " + str13 + ", code=" + responseCode);
                                                                    if (strW == null) {
                                                                        strW = "HTTP " + responseCode;
                                                                    }
                                                                    c0053d = new C0053d(responseCode, null, strW, false);
                                                                } else {
                                                                    File file = new File(str12);
                                                                    File parentFile = file.getParentFile();
                                                                    if (parentFile != null && !parentFile.exists()) {
                                                                        parentFile.mkdirs();
                                                                    }
                                                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                                    try {
                                                                        try {
                                                                            byte[] bArr = new byte[8192];
                                                                            while (true) {
                                                                                int i110 = bufferedInputStream.read(bArr);
                                                                                if (i110 == -1) {
                                                                                    break;
                                                                                }
                                                                                fileOutputStream.write(bArr, 0, i110);
                                                                                try {
                                                                                    throw th12;
                                                                                } catch (Throwable th9) {
                                                                                    k2.a.i(fileOutputStream, th12);
                                                                                    throw th9;
                                                                                }
                                                                            }
                                                                            fileOutputStream.flush();
                                                                            bufferedInputStream.close();
                                                                            fileOutputStream.close();
                                                                            Log.i("CellularSocketHelper", "蜂窝下载完成: " + str13 + " -> " + str12);
                                                                            c0053d = new C0053d(responseCode, null, null, true);
                                                                        } catch (Throwable th10) {
                                                                            try {
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                k2.a.i(bufferedInputStream, th10);
                                                                                throw th11;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th12) {
                                                                        throw th12;
                                                                    }
                                                                }
                                                                httpURLConnection.disconnect();
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                Log.e("CellularSocketHelper", "蜂窝下载异常: " + str13, e);
                                                                C0053d c0053d2 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d2;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (r10 != 0) {
                                                                r10.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar4, c0053d, 1));
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r10 = network4;
                                                }
                                            } else {
                                                handler.post(new K(fVar4, 3));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case -454474302:
                                if (str3.equals("openWifiSettings")) {
                                    mainActivity2.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case -208530204:
                                if (str3.equals("cellularHttpGet")) {
                                    String str12 = (String) mVar.a("url");
                                    if (str12 == null) {
                                        str12 = "";
                                    }
                                    final String str13 = str12;
                                    Map map3 = (Map) mVar.a("headers");
                                    if (map3 == null) {
                                        map3 = p100x3.p.f9258k;
                                    }
                                    final Map map4 = map3;
                                    Integer num3 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue2 = num3 != null ? num3.intValue() : 30000;
                                    Boolean bool2 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
                                    final M2.f fVar4 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.q
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r11v0 */
                                        /* JADX WARN: Type inference failed for: r11v1 */
                                        /* JADX WARN: Type inference failed for: r11v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str14 = str13;
                                            Map map5 = map4;
                                            int i19 = iIntValue2;
                                            boolean z8 = zBooleanValue2;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w5 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w5 == null) {
                                                w5 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w5;
                                            }
                                            boolean zN = w5.n(5000L);
                                            M2.f fVar5 = fVar4;
                                            if (zN) {
                                                Network network4 = (Network) w5.n;
                                                ?? r11 = 0;
                                                try {
                                                    if (network4 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法发送 HTTP 请求");
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network4.openConnection(new URL(str14));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("GET");
                                                                httpURLConnection.setInstanceFollowRedirects(z8);
                                                                httpURLConnection.setConnectTimeout(i19);
                                                                httpURLConnection.setReadTimeout(i19);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry : map5.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                }
                                                                int responseCode = httpURLConnection.getResponseCode();
                                                                if (200 > responseCode || responseCode >= 300) {
                                                                    InputStream errorStream = httpURLConnection.getErrorStream();
                                                                    if (errorStream != null) {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, T3.a.f2007a), 8192);
                                                                        try {
                                                                            String strW2 = p000a.a.W(bufferedReader);
                                                                            bufferedReader.close();
                                                                            strW = strW2;
                                                                        } catch (Throwable th7) {
                                                                            try {
                                                                                throw th7;
                                                                            } catch (Throwable th8) {
                                                                                k2.a.i(bufferedReader, th7);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strW = null;
                                                                    }
                                                                } else {
                                                                    InputStream inputStream = httpURLConnection.getInputStream();
                                                                    K3.i.d(inputStream, "getInputStream(...)");
                                                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, T3.a.f2007a), 8192);
                                                                    try {
                                                                        strW = p000a.a.W(bufferedReader2);
                                                                        bufferedReader2.close();
                                                                    } catch (Throwable th9) {
                                                                        try {
                                                                            throw th9;
                                                                        } catch (Throwable th10) {
                                                                            k2.a.i(bufferedReader2, th9);
                                                                            throw th10;
                                                                        }
                                                                    }
                                                                }
                                                                Log.i("CellularSocketHelper", "蜂窝 HTTP GET 完成: " + str14 + ", code=" + responseCode);
                                                                C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                                                                httpURLConnection.disconnect();
                                                                c0053d = c0053d2;
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                Log.e("CellularSocketHelper", "蜂窝 HTTP GET 失败: " + str14, e);
                                                                C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d3;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            if (r11 != 0) {
                                                                r11.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar5, c0053d, 3));
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    r11 = network4;
                                                }
                                            } else {
                                                handler.post(new K(fVar5, 5));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 141465131:
                                if (str3.equals("unbindProcessFromNetwork")) {
                                    ConnectivityManager connectivityManager4 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    synchronized (mainActivity2) {
                                        if (connectivityManager4.bindProcessToNetwork(null)) {
                                            mainActivity2.f4640R = null;
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 192633603:
                                if (str3.equals("cellularMultipartUpload")) {
                                    String str14 = (String) mVar.a("url");
                                    if (str14 == null) {
                                        str14 = "";
                                    }
                                    final String str15 = str14;
                                    Map map5 = (Map) mVar.a("headers");
                                    if (map5 == null) {
                                        map5 = p100x3.p.f9258k;
                                    }
                                    Set<Map.Entry> setEntrySet2 = map5.entrySet();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Map.Entry entry : setEntrySet2) {
                                        Object key = entry.getKey();
                                        Object value = entry.getValue();
                                        String str16 = key instanceof String ? (String) key : null;
                                        p097w3.c cVar5 = (str16 == null || value == null || (string2 = value.toString()) == null) ? null : new p097w3.c(str16, string2);
                                        if (cVar5 != null) {
                                            arrayList2.add(cVar5);
                                        }
                                    }
                                    final Map mapS = p100x3.r.s(arrayList2);
                                    Map map6 = (Map) mVar.a("fields");
                                    if (map6 == null) {
                                        map6 = p100x3.p.f9258k;
                                    }
                                    Set<Map.Entry> setEntrySet3 = map6.entrySet();
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Map.Entry entry2 : setEntrySet3) {
                                        Object key2 = entry2.getKey();
                                        Object value2 = entry2.getValue();
                                        String str17 = key2 instanceof String ? (String) key2 : null;
                                        p097w3.c cVar6 = (str17 == null || value2 == null || (string = value2.toString()) == null) ? null : new p097w3.c(str17, string);
                                        if (cVar6 != null) {
                                            arrayList3.add(cVar6);
                                        }
                                    }
                                    final Map mapS2 = p100x3.r.s(arrayList3);
                                    Iterable iterable = (List) mVar.a("files");
                                    if (iterable == null) {
                                        iterable = p100x3.o.f9257k;
                                    }
                                    final ArrayList arrayList4 = new ArrayList();
                                    for (Object obj3 : iterable) {
                                        Map map7 = obj3 instanceof Map ? (Map) obj3 : null;
                                        if (map7 == null || (setEntrySet = map7.entrySet()) == null) {
                                            linkedHashMap = null;
                                        } else {
                                            int iO = p100x3.r.o(p100x3.i.p(setEntrySet));
                                            if (iO < 16) {
                                                iO = 16;
                                            }
                                            linkedHashMap = new LinkedHashMap(iO);
                                            for (Map.Entry entry3 : setEntrySet) {
                                                linkedHashMap.put(String.valueOf(entry3.getKey()), entry3.getValue());
                                            }
                                        }
                                        if (linkedHashMap != null) {
                                            arrayList4.add(linkedHashMap);
                                        }
                                    }
                                    String str18 = (String) mVar.a("fileField");
                                    if (str18 == null) {
                                        str18 = "files";
                                    }
                                    final String str19 = str18;
                                    Integer num4 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue3 = num4 != null ? num4.intValue() : 300000;
                                    Boolean bool3 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
                                    final M2.f fVar5 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.o
                                        @Override // J3.a
                                        public final Object invoke() {
                                            MainActivity mainActivity3 = mainActivity2;
                                            String str20 = str15;
                                            ArrayList arrayList5 = arrayList4;
                                            Map map8 = mapS;
                                            Map map9 = mapS2;
                                            String str21 = str19;
                                            int i19 = iIntValue3;
                                            boolean z8 = zBooleanValue3;
                                            M2.f fVar6 = fVar5;
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            try {
                                                W0 w5 = mainActivity3.f4635M;
                                                Handler handler = mainActivity3.f4639Q;
                                                if (w5 == null) {
                                                    w5 = new W0(mainActivity3, 3);
                                                    mainActivity3.f4635M = w5;
                                                }
                                                W0 w6 = w5;
                                                if (w6.n(5000L)) {
                                                    handler.post(new M(fVar6, w6.g(str20, arrayList5, map8, map9, str21, i19, z8), 0));
                                                } else {
                                                    handler.post(new K(fVar6, 2));
                                                }
                                            } catch (Exception e6) {
                                                Log.e("MCG_MainActivity", "蜂窝 multipart 上传调度异常", e6);
                                                mainActivity3.f4639Q.post(new N(fVar6, e6, 0));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 744374049:
                                if (str3.equals("beginUploadNetworkBinding")) {
                                    ConnectivityManager connectivityManager5 = (ConnectivityManager) mainActivity2.getSystemService(ConnectivityManager.class);
                                    K3.i.b(connectivityManager5);
                                    synchronized (mainActivity2) {
                                        if (mainActivity2.f4640R != null) {
                                            x = null;
                                        } else {
                                            int i19 = mainActivity2.f4641S + 1;
                                            mainActivity2.f4641S = i19;
                                            x = new X(i19, connectivityManager5.getBoundNetworkForProcess());
                                            mainActivity2.f4640R = x;
                                        }
                                    }
                                    if (x == null) {
                                        ((M2.f) oVar2).c(null);
                                        return;
                                    }
                                    if (!K3.i.a(mVar.a("useCellular"), Boolean.TRUE)) {
                                        ((M2.f) oVar2).c(mainActivity2.l(x, new J2.a(1, connectivityManager5)));
                                        return;
                                    }
                                    final W0 w5 = mainActivity2.f4635M;
                                    if (w5 == null) {
                                        w5 = new W0(mainActivity2, 3);
                                        mainActivity2.f4635M = w5;
                                    }
                                    final M2.f fVar6 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.m
                                        @Override // J3.a
                                        public final Object invoke() {
                                            Object objE4;
                                            W0 w6 = w5;
                                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                                            try {
                                                objE4 = Boolean.valueOf(w6.n(5000L));
                                            } catch (Throwable th7) {
                                                objE4 = p095w1.g.e(th7);
                                            }
                                            Object obj4 = Boolean.FALSE;
                                            if (objE4 instanceof p097w3.d) {
                                                objE4 = obj4;
                                            }
                                            boolean zBooleanValue4 = ((Boolean) objE4).booleanValue();
                                            MainActivity mainActivity3 = mainActivity2;
                                            mainActivity3.f4639Q.post(new L(fVar6, mainActivity3, x, zBooleanValue4, w6));
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                            case 895730992:
                                if (str3.equals("hasWifiInternet")) {
                                    Object systemService3 = mainActivity2.getSystemService("connectivity");
                                    K3.i.c(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                    ConnectivityManager connectivityManager6 = (ConnectivityManager) systemService3;
                                    Network[] allNetworks2 = connectivityManager6.getAllNetworks();
                                    K3.i.d(allNetworks2, "getAllNetworks(...)");
                                    for (Network network4 : allNetworks2) {
                                        NetworkCapabilities networkCapabilities3 = connectivityManager6.getNetworkCapabilities(network4);
                                        if (networkCapabilities3 != null && networkCapabilities3.hasTransport(1) && networkCapabilities3.hasCapability(12) && networkCapabilities3.hasCapability(16)) {
                                            zBooleanValue = true;
                                            ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                            return;
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case 1102541928:
                                if (str3.equals("openHotspotSettings")) {
                                    mainActivity2.getClass();
                                    for (String str20 : p100x3.f.q(new String[]{"android.settings.TETHER_SETTINGS", "android.settings.WIRELESS_SETTINGS"})) {
                                        try {
                                            mainActivity2.startActivity(new Intent(str20));
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        } catch (ActivityNotFoundException e6) {
                                            Log.w("MCG_MainActivity", "无法打开热点设置页面: action=" + str20, e6);
                                        }
                                    }
                                    ((M2.f) oVar2).c(Boolean.FALSE);
                                    return;
                                }
                                break;
                            case 1206469164:
                                if (str3.equals("isNearbyWifiPermissionRequired")) {
                                    ((M2.f) oVar2).c(Boolean.valueOf(Build.VERSION.SDK_INT >= 33));
                                    return;
                                }
                                break;
                            case 1207771056:
                                if (str3.equals("startForegroundService")) {
                                    Intent intent4 = new Intent(mainActivity2, (Class<?>) DeviceConnectionService.class);
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        mainActivity2.startForegroundService(intent4);
                                    } else {
                                        mainActivity2.startService(intent4);
                                    }
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 1209109262:
                                if (str3.equals("buildStoreZip")) {
                                    String str21 = (String) mVar.a("zipPath");
                                    if (str21 == null) {
                                        str21 = "";
                                    }
                                    List list = (List) mVar.a("entries");
                                    if (list == null) {
                                        list = p100x3.o.f9257k;
                                    }
                                    Boolean bool4 = (Boolean) mVar.a("strict");
                                    new Thread(new L(str21, list, bool4 != null ? bool4.booleanValue() : false, mainActivity2, (M2.f) oVar2)).start();
                                    return;
                                }
                                break;
                            case 1215036613:
                                if (str3.equals("openWifiPanel")) {
                                    mainActivity2.startActivity((Build.VERSION.SDK_INT >= 29 ? new Intent("android.settings.panel.action.WIFI") : new Intent("android.settings.WIFI_SETTINGS")).addFlags(268435456));
                                    ((M2.f) oVar2).c(Boolean.TRUE);
                                    return;
                                }
                                break;
                            case 1911461180:
                                if (str3.equals("isHotspotEnabled")) {
                                    Object systemService4 = mainActivity2.getApplicationContext().getSystemService("wifi");
                                    WifiManager wifiManager2 = systemService4 instanceof WifiManager ? (WifiManager) systemService4 : null;
                                    if (wifiManager2 != null) {
                                        try {
                                            Method declaredMethod = wifiManager2.getClass().getDeclaredMethod("isWifiApEnabled", null);
                                            declaredMethod.setAccessible(true);
                                            Object objInvoke = declaredMethod.invoke(wifiManager2, null);
                                            K3.i.c(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                        } catch (Exception e7) {
                                            Log.w("MCG_MainActivity", "读取个人热点状态失败", e7);
                                        }
                                        break;
                                    }
                                    ((M2.f) oVar2).c(Boolean.valueOf(zBooleanValue));
                                    return;
                                }
                                break;
                            case 2039817991:
                                if (str3.equals("elapsedRealtime")) {
                                    ((M2.f) oVar2).c(Long.valueOf(SystemClock.elapsedRealtime()));
                                    return;
                                }
                                break;
                            case 2125776082:
                                if (str3.equals("cellularHttpPost")) {
                                    String str22 = (String) mVar.a("url");
                                    if (str22 == null) {
                                        str22 = "";
                                    }
                                    final String str23 = str22;
                                    String str24 = (String) mVar.a(SentryLogEvent.JsonKeys.BODY);
                                    if (str24 == null) {
                                        str24 = "";
                                    }
                                    final String str25 = str24;
                                    Map map8 = (Map) mVar.a("headers");
                                    if (map8 == null) {
                                        map8 = p100x3.p.f9258k;
                                    }
                                    final Map map9 = map8;
                                    Integer num5 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                    final int iIntValue4 = num5 != null ? num5.intValue() : 30000;
                                    Boolean bool5 = (Boolean) mVar.a("followRedirects");
                                    final boolean zBooleanValue4 = bool5 != null ? bool5.booleanValue() : true;
                                    final M2.f fVar7 = (M2.f) oVar2;
                                    p093w.k.k(null, new J3.a() { // from class: L2.n
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r12v0 */
                                        /* JADX WARN: Type inference failed for: r12v1 */
                                        /* JADX WARN: Type inference failed for: r12v2, types: [java.net.HttpURLConnection] */
                                        @Override // J3.a
                                        public final Object invoke() throws Throwable {
                                            HttpURLConnection httpURLConnection;
                                            C0053d c0053d;
                                            String strW;
                                            String str26 = str23;
                                            String str27 = str25;
                                            Map map10 = map9;
                                            int i110 = iIntValue4;
                                            boolean z8 = zBooleanValue4;
                                            MainActivity mainActivity3 = mainActivity2;
                                            W0 w6 = mainActivity3.f4635M;
                                            Handler handler = mainActivity3.f4639Q;
                                            if (w6 == null) {
                                                w6 = new W0(mainActivity3, 3);
                                                mainActivity3.f4635M = w6;
                                            }
                                            boolean zN = w6.n(5000L);
                                            M2.f fVar8 = fVar7;
                                            if (zN) {
                                                Network network5 = (Network) w6.n;
                                                ?? r12 = 0;
                                                try {
                                                    if (network5 == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用，无法发送 HTTP 请求");
                                                        c0053d = new C0053d(-1, null, "蜂窝网络不可用", false);
                                                    } else {
                                                        try {
                                                            URLConnection uRLConnectionOpenConnection = network5.openConnection(new URL(str26));
                                                            K3.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                                            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                            try {
                                                                httpURLConnection.setRequestMethod("POST");
                                                                httpURLConnection.setInstanceFollowRedirects(z8);
                                                                httpURLConnection.setConnectTimeout(i110);
                                                                httpURLConnection.setReadTimeout(i110);
                                                                httpURLConnection.setDoOutput(true);
                                                                httpURLConnection.setDoInput(true);
                                                                for (Map.Entry entry4 : map10.entrySet()) {
                                                                    httpURLConnection.setRequestProperty((String) entry4.getKey(), (String) entry4.getValue());
                                                                }
                                                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                                                try {
                                                                    Charset charset = T3.a.f2007a;
                                                                    byte[] bytes = str27.getBytes(charset);
                                                                    K3.i.d(bytes, "getBytes(...)");
                                                                    outputStream.write(bytes);
                                                                    outputStream.flush();
                                                                    outputStream.close();
                                                                    int responseCode = httpURLConnection.getResponseCode();
                                                                    if (200 > responseCode || responseCode >= 300) {
                                                                        InputStream errorStream = httpURLConnection.getErrorStream();
                                                                        if (errorStream != null) {
                                                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charset), 8192);
                                                                            try {
                                                                                strW = p000a.a.W(bufferedReader);
                                                                                bufferedReader.close();
                                                                            } catch (Throwable th7) {
                                                                                try {
                                                                                    throw th7;
                                                                                } catch (Throwable th8) {
                                                                                    k2.a.i(bufferedReader, th7);
                                                                                    throw th8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            strW = null;
                                                                        }
                                                                    } else {
                                                                        InputStream inputStream = httpURLConnection.getInputStream();
                                                                        K3.i.d(inputStream, "getInputStream(...)");
                                                                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                                                                        try {
                                                                            strW = p000a.a.W(bufferedReader2);
                                                                            bufferedReader2.close();
                                                                        } catch (Throwable th9) {
                                                                            try {
                                                                                throw th9;
                                                                            } catch (Throwable th10) {
                                                                                k2.a.i(bufferedReader2, th9);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    Log.i("CellularSocketHelper", "蜂窝 HTTP POST 完成: " + str26 + ", code=" + responseCode);
                                                                    C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                                                                    httpURLConnection.disconnect();
                                                                    c0053d = c0053d2;
                                                                } catch (Throwable th11) {
                                                                    try {
                                                                        throw th11;
                                                                    } catch (Throwable th12) {
                                                                        k2.a.i(outputStream, th11);
                                                                        throw th12;
                                                                    }
                                                                }
                                                            } catch (Exception e8) {
                                                                e = e8;
                                                                Log.e("CellularSocketHelper", "蜂窝 HTTP POST 失败: " + str26, e);
                                                                C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                c0053d = c0053d3;
                                                            }
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            httpURLConnection = null;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (r12 != 0) {
                                                                r12.disconnect();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    handler.post(new M(fVar8, c0053d, 2));
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r12 = network5;
                                                }
                                            } else {
                                                handler.post(new K(fVar8, 4));
                                            }
                                            return p097w3.h.f9088a;
                                        }
                                    }, 31);
                                    return;
                                }
                                break;
                        }
                    }
                    ((M2.f) oVar2).a();
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Serializable] */
                @Override // h3.n
                public final void onMethodCall(h3.m mVar, h3.o oVar2) {
                    final int iIntValue;
                    int i18 = i16;
                    MainActivity mainActivity2 = mainActivity;
                    switch (i18) {
                        case 0:
                            MainActivity.Companion companion = MainActivity.f4623n0;
                            K3.i.e(mVar, "call");
                            String str2 = mVar.f5976a;
                            if (str2 != null) {
                                try {
                                    switch (str2.hashCode()) {
                                        case -1884274053:
                                            if (str2.equals("storage")) {
                                                String absolutePath = (String) mVar.a("path");
                                                if (absolutePath == null) {
                                                    File externalFilesDir2 = mainActivity2.getExternalFilesDir(null);
                                                    if (externalFilesDir2 == null) {
                                                        externalFilesDir2 = mainActivity2.getFilesDir();
                                                    }
                                                    absolutePath = externalFilesDir2.getAbsolutePath();
                                                }
                                                K3.i.b(absolutePath);
                                                StatFs statFs = new StatFs(absolutePath);
                                                ((M2.f) oVar2).c(p100x3.r.q(new p097w3.c("availableBytes", Long.valueOf(statFs.getAvailableBytes())), new p097w3.c("totalBytes", Long.valueOf(statFs.getTotalBytes()))));
                                                return;
                                            }
                                            break;
                                            break;
                                        case -1124415582:
                                            if (str2.equals("configureNotifications")) {
                                                Object obj = mVar.f5977b;
                                                Map map = obj instanceof Map ? (Map) obj : null;
                                                if (map == null) {
                                                    map = p100x3.p.f9258k;
                                                }
                                                Set<Map.Entry> setEntrySet = map.entrySet();
                                                ArrayList arrayList2 = new ArrayList();
                                                for (Map.Entry entry : setEntrySet) {
                                                    Object key = entry.getKey();
                                                    Object value = entry.getValue();
                                                    p097w3.c cVar5 = ((key instanceof String) && (value instanceof String)) ? new p097w3.c(key, value) : null;
                                                    if (cVar5 != null) {
                                                        arrayList2.add(cVar5);
                                                    }
                                                }
                                                Map mapS = p100x3.r.s(arrayList2);
                                                Object obj2 = OdinCaptureService.f4682o;
                                                L1.g.e(mainActivity2, mapS);
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        case 3540994:
                                            if (str2.equals("stop")) {
                                                i0.f1096a.h("");
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        case 109757538:
                                            if (str2.equals("start")) {
                                                i0 i0Var3 = i0.f1096a;
                                                String str3 = (String) mVar.a("parent");
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                String str4 = (String) mVar.a("name");
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                String str5 = (String) mVar.a("key");
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                Map mapG = i0.g(str3, str4, str5);
                                                Intent intent3 = new Intent(mainActivity2, (Class<?>) OdinCaptureService.class);
                                                try {
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                        mainActivity2.startForegroundService(intent3);
                                                    } else {
                                                        mainActivity2.startService(intent3);
                                                    }
                                                    ((M2.f) oVar2).c(mapG);
                                                    return;
                                                } catch (Exception e5) {
                                                    i0.f1096a.h("");
                                                    throw e5;
                                                }
                                            }
                                            break;
                                            break;
                                        case 284874180:
                                            if (str2.equals(SentryStackTrace.JsonKeys.SNAPSHOT)) {
                                                i0 i0Var4 = i0.f1096a;
                                                ((M2.f) oVar2).c(i0.f());
                                                return;
                                            }
                                            break;
                                        case 483103770:
                                            if (str2.equals("getDeviceInfo")) {
                                                if (i0.f1099e.compareAndSet(false, true)) {
                                                    i0.f1098c.execute(new K((M2.f) oVar2, 6));
                                                    return;
                                                } else {
                                                    ((M2.f) oVar2).b("ODIN_QUERY_BUSY", "上一查询尚未完成", null);
                                                    return;
                                                }
                                            }
                                            break;
                                            break;
                                        case 1489015447:
                                            if (str2.equals("retryPermission")) {
                                                UsbBridge.requestPermissionFromNative();
                                                ((M2.f) oVar2).c(null);
                                                return;
                                            }
                                            break;
                                            break;
                                        default:
                                            break;
                                    }
                                } catch (Exception e6) {
                                    Log.e("OdinCapture", "Odin bridge failed: " + str2, e6);
                                    ((M2.f) oVar2).b("ODIN_OPERATION_FAILED", e6.getMessage(), null);
                                    return;
                                }
                            }
                            ((M2.f) oVar2).a();
                            return;
                        case 1:
                            MainActivity.Companion companion2 = MainActivity.f4623n0;
                            K3.i.e(mVar, "call");
                            final MainActivity mainActivity3 = mainActivity;
                            final W0 w4 = mainActivity3.f4635M;
                            K3.i.b(w4);
                            String str6 = mVar.f5976a;
                            if (str6 != null) {
                                switch (str6.hashCode()) {
                                    case -1650803129:
                                        if (str6.equals("startContinuousRead")) {
                                            Integer num = (Integer) mVar.a("socketId");
                                            iIntValue = num != null ? num.intValue() : -1;
                                            final C0055f c0055f = (C0055f) ((ConcurrentHashMap) w4.f7005m).get(Integer.valueOf(iIntValue));
                                            if (c0055f != null) {
                                                c0055f.d = p093w.k.k(A2.j.i(iIntValue, "cellular-read-"), new J3.a() { // from class: L2.a
                                                    @Override // J3.a
                                                    public final Object invoke() {
                                                        Handler handler;
                                                        RunnableC0052c runnableC0052c;
                                                        int i19;
                                                        C0055f c0055f2 = c0055f;
                                                        Socket socket = c0055f2.f1078a;
                                                        W0 w5 = w4;
                                                        int i110 = iIntValue;
                                                        byte[] bArr = new byte[4096];
                                                        try {
                                                            try {
                                                                socket.setSoTimeout(0);
                                                                while (!Thread.currentThread().isInterrupted() && !socket.isClosed() && (i19 = c0055f2.f1079b.read(bArr)) != -1) {
                                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i19);
                                                                    K3.i.d(bArrCopyOf, "copyOf(...)");
                                                                    ((Handler) w5.f7007p).post(new RunnableC0051b(w5, i110, bArrCopyOf, 0));
                                                                }
                                                                handler = (Handler) w5.f7007p;
                                                                runnableC0052c = new RunnableC0052c(i110, 0, w5);
                                                            } catch (Exception e7) {
                                                                if (!socket.isClosed()) {
                                                                    Log.e("CellularSocketHelper", "持续读取异常: socketId=" + i110, e7);
                                                                    ((Handler) w5.f7007p).post(new RunnableC0051b(w5, i110, e7, 1));
                                                                }
                                                                handler = (Handler) w5.f7007p;
                                                                runnableC0052c = new RunnableC0052c(i110, 0, w5);
                                                            }
                                                            handler.post(runnableC0052c);
                                                            return p097w3.h.f9088a;
                                                        } catch (Throwable th3) {
                                                            ((Handler) w5.f7007p).post(new RunnableC0052c(i110, 0, w5));
                                                            throw th3;
                                                        }
                                                    }
                                                }, 21);
                                            }
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 95683:
                                        if (str6.equals("sendBytes")) {
                                            Integer num2 = (Integer) mVar.a("socketId");
                                            int iIntValue2 = num2 != null ? num2.intValue() : -1;
                                            byte[] bArr = (byte[]) mVar.a("data");
                                            if (bArr == null) {
                                                bArr = new byte[0];
                                            }
                                            new Thread(new B(w4, iIntValue2, bArr, mainActivity3, (M2.f) oVar2, 1)).start();
                                            return;
                                        }
                                        break;
                                    case 94756344:
                                        if (str6.equals("close")) {
                                            Integer num3 = (Integer) mVar.a("socketId");
                                            w4.d(num3 != null ? num3.intValue() : -1);
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 484988345:
                                        if (str6.equals("sendString")) {
                                            Integer num4 = (Integer) mVar.a("socketId");
                                            int iIntValue3 = num4 != null ? num4.intValue() : -1;
                                            String str7 = (String) mVar.a("data");
                                            new Thread(new B(w4, iIntValue3, str7 == null ? "" : str7, mainActivity3, (M2.f) oVar2, 0)).start();
                                            return;
                                        }
                                        break;
                                    case 951351530:
                                        if (str6.equals("connect")) {
                                            String str8 = (String) mVar.a("host");
                                            String str9 = str8 != null ? str8 : "";
                                            Integer num5 = (Integer) mVar.a("port");
                                            final int iIntValue4 = num5 != null ? num5.intValue() : 0;
                                            Integer num6 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            final M2.f fVar = (M2.f) oVar2;
                                            final String str10 = str9;
                                            final int iIntValue5 = num6 != null ? num6.intValue() : MetricsBatchProcessor.MAX_QUEUE_SIZE;
                                            new Thread(new Runnable() { // from class: L2.A
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i19 = iIntValue5;
                                                    MainActivity.Companion companion3 = MainActivity.f4623n0;
                                                    W0 w5 = w4;
                                                    w5.getClass();
                                                    Network network = (Network) w5.n;
                                                    String str11 = str10;
                                                    int i110 = iIntValue4;
                                                    int i111 = -1;
                                                    if (network == null) {
                                                        Log.e("CellularSocketHelper", "蜂窝网络不可用, 无法连接 " + str11 + ":" + i110);
                                                    } else {
                                                        try {
                                                            InetAddress[] allByName = network.getAllByName(str11);
                                                            K3.i.b(allByName);
                                                            if (allByName.length == 0) {
                                                                Log.e("CellularSocketHelper", "DNS解析失败: ".concat(str11));
                                                            } else {
                                                                InetAddress inetAddress = allByName[0];
                                                                Log.i("CellularSocketHelper", "蜂窝DNS解析: " + str11 + " -> " + inetAddress.getHostAddress());
                                                                Socket socketCreateSocket = network.getSocketFactory().createSocket();
                                                                socketCreateSocket.connect(new InetSocketAddress(inetAddress, i110), i19);
                                                                int iIncrementAndGet = ((AtomicInteger) w5.f7004l).incrementAndGet();
                                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w5.f7005m;
                                                                Integer numValueOf = Integer.valueOf(iIncrementAndGet);
                                                                InputStream inputStream = socketCreateSocket.getInputStream();
                                                                K3.i.d(inputStream, "getInputStream(...)");
                                                                OutputStream outputStream = socketCreateSocket.getOutputStream();
                                                                K3.i.d(outputStream, "getOutputStream(...)");
                                                                concurrentHashMap.put(numValueOf, new C0055f(socketCreateSocket, inputStream, outputStream));
                                                                Log.i("CellularSocketHelper", "蜂窝Socket连接成功: id=" + iIncrementAndGet + ", " + str11 + ":" + i110 + " (" + inetAddress.getHostAddress() + ")");
                                                                i111 = iIncrementAndGet;
                                                            }
                                                        } catch (Exception e7) {
                                                            Log.e("CellularSocketHelper", "蜂窝Socket连接失败: " + str11 + ":" + i110, e7);
                                                        }
                                                    }
                                                    mainActivity3.runOnUiThread(new H(fVar, i111, 1));
                                                }
                                            }).start();
                                            return;
                                        }
                                        break;
                                    case 1014001297:
                                        if (str6.equals("releaseCellular")) {
                                            w4.l();
                                            ((M2.f) oVar2).c(Boolean.TRUE);
                                            return;
                                        }
                                        break;
                                    case 1080375339:
                                        if (str6.equals("readAll")) {
                                            Integer num7 = (Integer) mVar.a("socketId");
                                            iIntValue = num7 != null ? num7.intValue() : -1;
                                            Integer num8 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            final M2.f fVar2 = (M2.f) oVar2;
                                            final int i19 = iIntValue;
                                            final int iIntValue6 = num8 != null ? num8.intValue() : 5000;
                                            new Thread(new Runnable() { // from class: L2.C
                                                /* JADX WARN: Code duplicated, block: B:17:0x006d A[PHI: r0
                                                  0x006d: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v5 java.lang.String) binds: [B:15:0x006a, B:19:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    String string;
                                                    int i110 = iIntValue6;
                                                    MainActivity.Companion companion3 = MainActivity.f4623n0;
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) w4.f7005m;
                                                    int i111 = i19;
                                                    C0055f c0055f2 = (C0055f) concurrentHashMap.get(Integer.valueOf(i111));
                                                    String string2 = null;
                                                    if (c0055f2 != null) {
                                                        Socket socket = c0055f2.f1078a;
                                                        StringBuilder sb = new StringBuilder();
                                                        try {
                                                            socket.setSoTimeout(i110);
                                                            byte[] bArr2 = new byte[8192];
                                                            while (true) {
                                                                int i112 = c0055f2.f1079b.read(bArr2);
                                                                if (i112 == -1) {
                                                                    break;
                                                                }
                                                                sb.append(new String(bArr2, 0, i112, T3.a.f2007a));
                                                                socket.setSoTimeout(HttpStatusCodeRange.DEFAULT_MIN);
                                                            }
                                                            string2 = sb.toString();
                                                        } catch (SocketTimeoutException unused2) {
                                                            string = sb.toString();
                                                            K3.i.d(string, "toString(...)");
                                                            Log.d("CellularSocketHelper", "readAll 超时返回已读数据: " + string.length() + " 字节");
                                                            if (string.length() != 0) {
                                                                string2 = string;
                                                            }
                                                        } catch (Exception e7) {
                                                            Log.e("CellularSocketHelper", "读取数据失败: socketId=" + i111, e7);
                                                            string = sb.toString();
                                                            K3.i.d(string, "toString(...)");
                                                            if (string.length() != 0) {
                                                                string2 = string;
                                                            }
                                                        }
                                                    }
                                                    mainActivity3.runOnUiThread(new G2.b(6, fVar2, string2));
                                                }
                                            }).start();
                                            return;
                                        }
                                        break;
                                    case 1672425753:
                                        if (str6.equals("requestCellular")) {
                                            Integer num9 = (Integer) mVar.a(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
                                            new Thread(new RunnableC0074z(w4, num9 != null ? num9.intValue() : 10000L, mainActivity3, (M2.f) oVar2)).start();
                                            return;
                                        }
                                        break;
                                }
                            }
                            ((M2.f) oVar2).a();
                            return;
                        case 2:
                            a(mVar, oVar2);
                            return;
                        default:
                            MainActivity.m(mainActivity2, mVar, (M2.f) oVar2);
                            return;
                    }
                }
            });
            gVar.f2616h = true;
            g gVar3 = this.f2607l;
            gVar3.c();
            if (bundle != null) {
                bundle.getBundle("plugins");
                byteArray = bundle.getByteArray("framework");
            } else {
                byteArray = null;
            }
            if (gVar3.f2611a.j()) {
                p030g3.k kVar2 = gVar3.f2612b.f2918k;
                kVar2.f5699e = true;
                M2.f fVar = kVar2.d;
                if (fVar != null) {
                    fVar.c(p030g3.k.a(byteArray));
                    kVar2.d = null;
                    kVar2.f5697b = byteArray;
                } else if (kVar2.f5700f) {
                    kVar2.f5698c.a("push", p030g3.k.a(byteArray), new M2.f(1, kVar2, byteArray));
                } else {
                    kVar2.f5697b = byteArray;
                }
            }
            gVar3.f2611a.getClass();
            X2.d dVar11 = gVar3.f2612b.d;
            if (dVar11.f()) {
                p092v3.a.b("FlutterEngineConnectionRegistry#onRestoreInstanceState");
                try {
                    Iterator it2 = ((HashSet) ((W0) dVar11.f2934h).f7008q).iterator();
                    if (it2.hasNext()) {
                        if (it2.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    Trace.endSection();
                } catch (Throwable th3) {
                    try {
                        Trace.endSection();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
            }
            this.f2608m.e(androidx.lifecycle.j.ON_CREATE);
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            g gVar4 = this.f2607l;
            int i18 = f2605o;
            gVar4.c();
            gVar4.f2611a.getClass();
            d dVar12 = gVar4.f2611a;
            dVar12.getClass();
            j jVar2 = new j(dVar12);
            gVar4.f2611a.getClass();
            jVar2.setOpaque(false);
            gVar4.f2611a.getClass();
            d dVar13 = gVar4.f2611a;
            dVar13.getClass();
            n nVar = new n(dVar13, jVar2);
            gVar4.f2613c = nVar;
            nVar.f2649o.add(gVar4.f2618j);
            gVar4.f2611a.getClass();
            n nVar2 = gVar4.f2613c;
            X2.c cVar5 = gVar4.f2612b;
            e eVar = nVar2.f2641F;
            Objects.toString(cVar5);
            if (!nVar2.b()) {
                nVar2.f2651q = cVar5;
                jVar = cVar5.f2911b;
                nVar2.f2650p = jVar.d;
                nVar2.f2648m.b(jVar);
                jVar.a(eVar);
                if (nVar2.f2646k) {
                    jVar.f6252a.addResizingFlutterUiListener(nVar2.f2640E);
                }
                nVar2.f2653s = new p017d2.j(nVar2, nVar2.f2651q.f2915h);
                X2.c cVar6 = nVar2.f2651q;
                nVar2.f2654t = new io.flutter.plugin.editing.k(nVar2, cVar6.f2924r, cVar6.f2920m, cVar6.f2925s, cVar6.f2926t);
                try {
                    TextServicesManager textServicesManager = (TextServicesManager) nVar2.getContext().getSystemService("textservices");
                    nVar2.f2657z = textServicesManager;
                    nVar2.u = new io.flutter.plugin.editing.g(textServicesManager, nVar2.f2651q.f2922p);
                } catch (Exception unused2) {
                    Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
                }
                new p017d2.j(nVar2, nVar2.f2654t.f6298b, nVar2.f2651q.f2920m);
                nVar2.f2655v = nVar2.f2651q.f2913e;
                nVar2.f2656w = new C1.i(nVar2);
                nVar2.x = new a(nVar2.f2651q.f2911b, false);
                io.flutter.view.o oVar2 = new io.flutter.view.o(nVar2, cVar5.f2914f, (AccessibilityManager) nVar2.getContext().getSystemService("accessibility"), nVar2.getContext().getContentResolver(), cVar5.u);
                nVar2.y = oVar2;
                oVar2.f6524s = nVar2.f2638C;
                zIsEnabled = oVar2.f6511c.isEnabled();
                boolean zIsTouchExplorationEnabled = nVar2.y.f6511c.isTouchExplorationEnabled();
                if (nVar2.f2651q.f2911b.f6252a.getIsSoftwareRenderingEnabled()) {
                    nVar2.setWillNotDraw(false);
                } else {
                    if (!zIsEnabled || zIsTouchExplorationEnabled) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    nVar2.setWillNotDraw(z4);
                }
                X2.c cVar7 = nVar2.f2651q;
                io.flutter.plugin.platform.s sVar3 = cVar7.f2925s;
                sVar3.f6383s.f6323a = nVar2.y;
                sVar3.f6377l = new a(cVar7.f2911b, true);
                X2.c cVar8 = nVar2.f2651q;
                io.flutter.plugin.platform.r rVar2 = cVar8.f2926t;
                rVar2.f6362r.f6323a = nVar2.y;
                rVar2.f6357l = new a(cVar8.f2911b, true);
                nVar2.f2654t.f6298b.restartInput(nVar2);
                nVar2.c();
                nVar2.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, nVar2.f2639D);
                nVar2.d();
                sVar = cVar5.f2925s;
                sparseArray = sVar.f6385v;
                sparseArray2 = sVar.f6386w;
                sparseArray3 = sVar.y;
                sVar.n = nVar2;
                for (i4 = 0; i4 < sparseArray3.size(); i4++) {
                    sVar.n.addView((io.flutter.plugin.platform.j) sparseArray3.valueAt(i4));
                }
                for (i5 = 0; i5 < sparseArray2.size(); i5++) {
                    sVar.n.addView((p014c3.b) sparseArray2.valueAt(i5));
                }
                for (i6 = 0; i6 < sparseArray.size(); i6++) {
                    ((io.flutter.plugin.platform.g) sparseArray.valueAt(i6)).getClass();
                }
                rVar = cVar5.f2926t;
                sparseArray4 = rVar.f6363s;
                sparseArray5 = rVar.f6364t;
                rVar.n = nVar2;
                for (i7 = 0; i7 < sparseArray5.size(); i7++) {
                    rVar.n.addView((p014c3.b) sparseArray5.valueAt(i7));
                }
                while (i10 < sparseArray4.size()) {
                    ((io.flutter.plugin.platform.g) sparseArray4.valueAt(i10)).getClass();
                    i10++;
                }
                it = nVar2.f2652r.iterator();
                if (!it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (nVar2.f2650p) {
                    eVar.b();
                }
            } else if (cVar5 != nVar2.f2651q) {
                nVar2.a();
                nVar2.f2651q = cVar5;
                jVar = cVar5.f2911b;
                nVar2.f2650p = jVar.d;
                nVar2.f2648m.b(jVar);
                jVar.a(eVar);
                if (nVar2.f2646k) {
                    jVar.f6252a.addResizingFlutterUiListener(nVar2.f2640E);
                }
                nVar2.f2653s = new p017d2.j(nVar2, nVar2.f2651q.f2915h);
                X2.c cVar9 = nVar2.f2651q;
                nVar2.f2654t = new io.flutter.plugin.editing.k(nVar2, cVar9.f2924r, cVar9.f2920m, cVar9.f2925s, cVar9.f2926t);
                TextServicesManager textServicesManager2 = (TextServicesManager) nVar2.getContext().getSystemService("textservices");
                nVar2.f2657z = textServicesManager2;
                nVar2.u = new io.flutter.plugin.editing.g(textServicesManager2, nVar2.f2651q.f2922p);
                new p017d2.j(nVar2, nVar2.f2654t.f6298b, nVar2.f2651q.f2920m);
                nVar2.f2655v = nVar2.f2651q.f2913e;
                nVar2.f2656w = new C1.i(nVar2);
                nVar2.x = new a(nVar2.f2651q.f2911b, false);
                io.flutter.view.o oVar3 = new io.flutter.view.o(nVar2, cVar5.f2914f, (AccessibilityManager) nVar2.getContext().getSystemService("accessibility"), nVar2.getContext().getContentResolver(), cVar5.u);
                nVar2.y = oVar3;
                oVar3.f6524s = nVar2.f2638C;
                zIsEnabled = oVar3.f6511c.isEnabled();
                boolean zIsTouchExplorationEnabled2 = nVar2.y.f6511c.isTouchExplorationEnabled();
                if (nVar2.f2651q.f2911b.f6252a.getIsSoftwareRenderingEnabled()) {
                    if (zIsEnabled) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    nVar2.setWillNotDraw(z4);
                } else {
                    nVar2.setWillNotDraw(false);
                }
                X2.c cVar10 = nVar2.f2651q;
                io.flutter.plugin.platform.s sVar4 = cVar10.f2925s;
                sVar4.f6383s.f6323a = nVar2.y;
                sVar4.f6377l = new a(cVar10.f2911b, true);
                X2.c cVar11 = nVar2.f2651q;
                io.flutter.plugin.platform.r rVar3 = cVar11.f2926t;
                rVar3.f6362r.f6323a = nVar2.y;
                rVar3.f6357l = new a(cVar11.f2911b, true);
                nVar2.f2654t.f6298b.restartInput(nVar2);
                nVar2.c();
                nVar2.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, nVar2.f2639D);
                nVar2.d();
                sVar = cVar5.f2925s;
                sparseArray = sVar.f6385v;
                sparseArray2 = sVar.f6386w;
                sparseArray3 = sVar.y;
                sVar.n = nVar2;
                while (i4 < sparseArray3.size()) {
                    sVar.n.addView((io.flutter.plugin.platform.j) sparseArray3.valueAt(i4));
                }
                while (i5 < sparseArray2.size()) {
                    sVar.n.addView((p014c3.b) sparseArray2.valueAt(i5));
                }
                while (i6 < sparseArray.size()) {
                    ((io.flutter.plugin.platform.g) sparseArray.valueAt(i6)).getClass();
                }
                rVar = cVar5.f2926t;
                sparseArray4 = rVar.f6363s;
                sparseArray5 = rVar.f6364t;
                rVar.n = nVar2;
                while (i7 < sparseArray5.size()) {
                    rVar.n.addView((p014c3.b) sparseArray5.valueAt(i7));
                }
                while (i10 < sparseArray4.size()) {
                    ((io.flutter.plugin.platform.g) sparseArray4.valueAt(i10)).getClass();
                    i10++;
                }
                it = nVar2.f2652r.iterator();
                if (!it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (nVar2.f2650p) {
                    eVar.b();
                }
            }
            gVar4.f2613c.setId(i18);
            setContentView(gVar4.f2613c);
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            if (Build.VERSION.SDK_INT < 35) {
                window.setStatusBarColor(1073741824);
            }
            window.getDecorView().setSystemUiVisibility(1280);
        } catch (Throwable th5) {
            try {
                Trace.endSection();
                throw th5;
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
                throw th5;
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (k("onDestroy")) {
            this.f2607l.e();
            this.f2607l.f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.n);
            this.f2606k = false;
        }
        g gVar = this.f2607l;
        if (gVar != null) {
            gVar.f2611a = null;
            gVar.f2612b = null;
            gVar.f2613c = null;
            gVar.d = null;
            gVar.f2614e = null;
            this.f2607l = null;
        }
        this.f2608m.e(androidx.lifecycle.j.ON_DESTROY);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (k("onNewIntent")) {
            g gVar = this.f2607l;
            gVar.c();
            X2.c cVar = gVar.f2612b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            X2.d dVar = cVar.d;
            if (dVar.f()) {
                p092v3.a.b("FlutterEngineConnectionRegistry#onNewIntent");
                try {
                    Iterator it = ((HashSet) ((W0) dVar.f2934h).f7006o).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    Trace.endSection();
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
            }
            String strD = gVar.d(intent);
            if (strD == null || strD.isEmpty()) {
                return;
            }
            p030g3.a aVar = gVar.f2612b.f2916i;
            aVar.getClass();
            HashMap map = new HashMap();
            map.put("location", strD);
            aVar.f5658a.a("pushRouteInformation", map, null);
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (k("onPause")) {
            g gVar = this.f2607l;
            gVar.c();
            gVar.f2611a.getClass();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                p030g3.c cVar2 = cVar.g;
                cVar2.e(3, cVar2.f5662c);
            }
        }
        this.f2608m.e(androidx.lifecycle.j.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (k("onPostResume")) {
            g gVar = this.f2607l;
            gVar.c();
            if (gVar.f2612b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            io.flutter.plugin.platform.f fVar = gVar.d;
            if (fVar != null) {
                fVar.h();
            }
            gVar.f2612b.f2925s.h();
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        if (!k("onRequestPermissionsResult")) {
            return;
        }
        g gVar = this.f2607l;
        gVar.c();
        if (gVar.f2612b == null) {
            Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        Arrays.toString(strArr);
        Arrays.toString(iArr);
        X2.d dVar = gVar.f2612b.d;
        if (!dVar.f()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
            return;
        }
        p092v3.a.b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
        try {
            Iterator it = ((HashSet) ((W0) dVar.f2934h).f7005m).iterator();
            while (true) {
                boolean z4 = false;
                while (true) {
                    if (!it.hasNext()) {
                        Trace.endSection();
                        return;
                    } else if (((h3.s) it.next()).b(i4, strArr, iArr) || z4) {
                        z4 = true;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f2608m.e(androidx.lifecycle.j.ON_RESUME);
        if (k("onResume")) {
            g gVar = this.f2607l;
            gVar.c();
            gVar.f2612b.f2911b.i();
            gVar.f2611a.getClass();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                p030g3.c cVar2 = cVar.g;
                cVar2.e(2, cVar2.f5662c);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (k("onSaveInstanceState")) {
            g gVar = this.f2607l;
            gVar.c();
            if (gVar.f2611a.j()) {
                bundle.putByteArray("framework", gVar.f2612b.f2918k.f5697b);
            }
            gVar.f2611a.getClass();
            Bundle bundle2 = new Bundle();
            X2.d dVar = gVar.f2612b.d;
            if (dVar.f()) {
                p092v3.a.b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    Iterator it = ((HashSet) ((W0) dVar.f2934h).f7008q).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    Trace.endSection();
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            }
            bundle.putBundle("plugins", bundle2);
            if (gVar.f2611a.d() == null || gVar.f2611a.i()) {
                return;
            }
            bundle.putBoolean("enableOnBackInvokedCallbackState", gVar.f2611a.f2606k);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        String string;
        super.onStart();
        this.f2608m.e(androidx.lifecycle.j.ON_START);
        if (k("onStart")) {
            g gVar = this.f2607l;
            gVar.c();
            if (gVar.f2611a.d() == null && !gVar.f2612b.f2912c.f3137p) {
                String strF = gVar.f2611a.f();
                if (strF == null) {
                    d dVar = gVar.f2611a;
                    dVar.getClass();
                    strF = gVar.d(dVar.getIntent());
                    if (strF == null) {
                        strF = "/";
                    }
                }
                d dVar2 = gVar.f2611a;
                dVar2.getClass();
                try {
                    Bundle bundleG = dVar2.g();
                    string = bundleG != null ? bundleG.getString("io.flutter.EntrypointUri") : null;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                gVar.f2611a.e();
                gVar.f2612b.f2916i.f5658a.a("setInitialRoute", strF, null);
                String strC = gVar.f2611a.c();
                if (strC == null || strC.isEmpty()) {
                    strC = (String) ((C1.i) ((p009b3.c) C1.i.O().f205l).f4362e).f206m;
                }
                gVar.f2612b.f2912c.a(string == null ? new Y2.a(strC, gVar.f2611a.e()) : new Y2.a(strC, string, gVar.f2611a.e()), (List) gVar.f2611a.getIntent().getSerializableExtra("dart_entrypoint_args"));
            }
            Integer num = gVar.f2617i;
            if (num != null) {
                gVar.f2613c.setVisibility(num.intValue());
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (k("onStop")) {
            g gVar = this.f2607l;
            gVar.c();
            gVar.f2611a.getClass();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                p030g3.c cVar2 = cVar.g;
                cVar2.e(5, cVar2.f5662c);
            }
            gVar.f2617i = Integer.valueOf(gVar.f2613c.getVisibility());
            gVar.f2613c.setVisibility(8);
            X2.c cVar3 = gVar.f2612b;
            if (cVar3 != null) {
                cVar3.f2911b.f(40);
            }
        }
        this.f2608m.e(androidx.lifecycle.j.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        if (k("onTrimMemory")) {
            g gVar = this.f2607l;
            gVar.c();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                if (gVar.g && i4 >= 10) {
                    FlutterJNI flutterJNI = cVar.f2912c.f3133k;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    p030g3.b bVar = gVar.f2612b.f2923q;
                    bVar.getClass();
                    HashMap map = new HashMap(1);
                    map.put("type", "memoryPressure");
                    bVar.f5659a.n(map, null);
                }
                gVar.f2612b.f2911b.f(i4);
                io.flutter.plugin.platform.s sVar = gVar.f2612b.f2925s;
                if (i4 < 40) {
                    sVar.getClass();
                    return;
                }
                Iterator it = sVar.f6384t.values().iterator();
                while (it.hasNext()) {
                    ((D) it.next()).f6320h.setSurface(null);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (k("onUserLeaveHint")) {
            g gVar = this.f2607l;
            gVar.c();
            X2.c cVar = gVar.f2612b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            X2.d dVar = cVar.d;
            if (!dVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            p092v3.a.b("FlutterEngineConnectionRegistry#onUserLeaveHint");
            try {
                Iterator it = ((HashSet) ((W0) dVar.f2934h).f7007p).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        if (k("onWindowFocusChanged")) {
            g gVar = this.f2607l;
            gVar.c();
            gVar.f2611a.getClass();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                p030g3.c cVar2 = cVar.g;
                if (z4) {
                    cVar2.e(cVar2.f5660a, true);
                } else {
                    cVar2.e(cVar2.f5660a, false);
                }
            }
        }
    }
}
