package S2;

import C1.i;
import E.AbstractC0004e;
import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.util.Log;
import h3.f;
import h3.g;
import h3.h;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import h3.s;
import io.sentry.protocol.App;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p042k.W0;
import p100x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class e implements p018d3.b, n, p022e3.a, s, h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f1815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Activity f1816m;
    public WifiManager n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f1817o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String[] f1819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String[] f1820r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String[] f1821s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p f1822t;
    public i u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g f1823v;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f1814k = e.class.getSimpleName();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LinkedHashMap f1818p = new LinkedHashMap();

    public e() {
        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION"};
        this.f1819q = strArr;
        String[] strArr2 = {"android.permission.ACCESS_FINE_LOCATION"};
        this.f1820r = strArr2;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, 2);
        System.arraycopy(strArr2, 0, objArrCopyOf, 1, 1);
        K3.i.b(objArrCopyOf);
        this.f1821s = (String[]) objArrCopyOf;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    public final void a(Function1 function1) {
        boolean z4;
        String[] strArr;
        if (this.f1816m == null) {
            function1.invoke(c.n);
            return;
        }
        int i4 = Build.VERSION.SDK_INT;
        boolean z5 = false;
        if (i4 < 29) {
            z4 = false;
        } else {
            Context context = this.f1815l;
            if (context == null) {
                K3.i.g("context");
                throw null;
            }
            if (context.getApplicationInfo().targetSdkVersion >= 29) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        if (z4 && i4 > 30) {
            z5 = true;
        }
        if (z5) {
            strArr = this.f1821s;
        } else {
            strArr = z4 ? this.f1820r : this.f1819q;
        }
        O3.a aVar = O3.e.f1369k;
        int iNextInt = O3.e.f1369k.a().nextInt(100) + 6567800;
        this.f1818p.put(Integer.valueOf(iNextInt), new b(this, function1, z5));
        Activity activity = this.f1816m;
        K3.i.b(activity);
        k2.a.E(activity, strArr, iNextInt);
    }

    @Override // h3.s
    public final boolean b(int i4, String[] strArr, int[] iArr) {
        K3.i.e(strArr, App.JsonKeys.APP_PERMISSIONS);
        K3.i.e(iArr, "grantResults");
        String str = this.f1814k;
        Log.d(str, "onRequestPermissionsResult: arguments (" + i4 + ", " + strArr + ", " + iArr + ')');
        StringBuilder sb = new StringBuilder("requestPermissionCookie: ");
        LinkedHashMap linkedHashMap = this.f1818p;
        sb.append(linkedHashMap);
        Log.d(str, sb.toString());
        Function1 function1 = (Function1) linkedHashMap.get(Integer.valueOf(i4));
        if (function1 != null) {
            return ((Boolean) function1.invoke(iArr)).booleanValue();
        }
        return false;
    }

    public final int c(boolean z4) {
        boolean zE = e();
        boolean zF = f();
        if (Build.VERSION.SDK_INT < 28) {
            return 1;
        }
        if (zE && zF) {
            return 1;
        }
        if (zE) {
            return 5;
        }
        return z4 ? -1 : 2;
    }

    public final ArrayList d() {
        WifiManager wifiManager = this.n;
        K3.i.b(wifiManager);
        List<ScanResult> scanResults = wifiManager.getScanResults();
        K3.i.d(scanResults, "getScanResults(...)");
        ArrayList arrayList = new ArrayList(p100x3.i.p(scanResults));
        for (Iterator it = scanResults.iterator(); it.hasNext(); it = it) {
            ScanResult scanResult = (ScanResult) it.next();
            arrayList.add(r.q(new p097w3.c("ssid", scanResult.SSID), new p097w3.c("bssid", scanResult.BSSID), new p097w3.c("capabilities", scanResult.capabilities), new p097w3.c("frequency", Integer.valueOf(scanResult.frequency)), new p097w3.c("level", Integer.valueOf(scanResult.level)), new p097w3.c("timestamp", Long.valueOf(scanResult.timestamp)), new p097w3.c("standard", Build.VERSION.SDK_INT >= 30 ? Integer.valueOf(scanResult.getWifiStandard()) : null), new p097w3.c("centerFrequency0", Integer.valueOf(scanResult.centerFreq0)), new p097w3.c("centerFrequency1", Integer.valueOf(scanResult.centerFreq1)), new p097w3.c("channelWidth", Integer.valueOf(scanResult.channelWidth)), new p097w3.c("isPasspoint", Boolean.valueOf(scanResult.isPasspointNetwork())), new p097w3.c("operatorFriendlyName", scanResult.operatorFriendlyName), new p097w3.c("venueName", scanResult.venueName), new p097w3.c("is80211mcResponder", Boolean.valueOf(scanResult.is80211mcResponder()))));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public final boolean e() {
        String[] strArr;
        if (Build.VERSION.SDK_INT < 29) {
            strArr = this.f1821s;
        } else {
            Context context = this.f1815l;
            if (context == null) {
                K3.i.g("context");
                throw null;
            }
            if (context.getApplicationInfo().targetSdkVersion >= 29) {
                strArr = this.f1820r;
            } else {
                strArr = this.f1821s;
            }
        }
        for (String str : strArr) {
            Context context2 = this.f1815l;
            if (context2 == null) {
                K3.i.g("context");
                throw null;
            }
            if (k2.a.h(context2, str) == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        Context context = this.f1815l;
        if (context == null) {
            K3.i.g("context");
            throw null;
        }
        Object systemService = context.getApplicationContext().getSystemService("location");
        K3.i.c(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        int i4 = p103z.a.f9271a;
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0004e.n(locationManager);
        }
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        K3.i.e(bVar, "binding");
        W0 w4 = (W0) bVar;
        this.f1816m = (Activity) w4.f7003k;
        w4.b(this);
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        K3.i.e(aVar, "flutterPluginBinding");
        f fVar = aVar.f5011b;
        Context context = aVar.f5010a;
        K3.i.d(context, "getApplicationContext(...)");
        this.f1815l = context;
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        K3.i.c(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        this.n = (WifiManager) systemService;
        this.f1817o = new d(0, this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        Context context2 = this.f1815l;
        if (context2 == null) {
            K3.i.g("context");
            throw null;
        }
        context2.registerReceiver(this.f1817o, intentFilter);
        p pVar = new p(fVar, "wifi_scan");
        this.f1822t = pVar;
        pVar.b(this);
        i iVar = new i(fVar, "wifi_scan/onScannedResultsAvailable");
        this.u = iVar;
        iVar.b0(this);
    }

    @Override // h3.h
    public final void onCancel() {
        g gVar = this.f1823v;
        if (gVar != null) {
            gVar.a();
        }
        this.f1823v = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        this.f1816m = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f1816m = null;
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        K3.i.e(aVar, "binding");
        p pVar = this.f1822t;
        if (pVar == null) {
            K3.i.g("channel");
            throw null;
        }
        pVar.b(null);
        i iVar = this.u;
        if (iVar == null) {
            K3.i.g("eventChannel");
            throw null;
        }
        iVar.b0(null);
        g gVar = this.f1823v;
        if (gVar != null) {
            gVar.a();
        }
        this.f1823v = null;
        this.n = null;
        Context context = this.f1815l;
        if (context == null) {
            K3.i.g("context");
            throw null;
        }
        context.unregisterReceiver(this.f1817o);
        this.f1817o = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h3.n
    public final void onMethodCall(m mVar, o oVar) {
        int i4;
        K3.i.e(mVar, "call");
        String str = mVar.f5976a;
        if (str != null) {
            switch (str.hashCode()) {
                case -2129330689:
                    if (str.equals("startScan")) {
                        WifiManager wifiManager = this.n;
                        K3.i.b(wifiManager);
                        ((M2.f) oVar).c(Boolean.valueOf(wifiManager.startScan()));
                        return;
                    }
                    break;
                case 406419180:
                    if (str.equals("canGetScannedResults")) {
                        Boolean bool = (Boolean) mVar.a("askPermissions");
                        if (bool == null) {
                            ((M2.f) oVar).b("InvalidArgs", "askPermissions argument is null", null);
                            return;
                        }
                        boolean zBooleanValue = bool.booleanValue();
                        boolean zE = e();
                        boolean zF = f();
                        if (zE && zF) {
                            i4 = 1;
                        } else if (zE) {
                            i4 = 5;
                        } else {
                            i4 = zBooleanValue ? -1 : 2;
                        }
                        if (i4 == -1) {
                            a(new a(1, (M2.f) oVar, this));
                            return;
                        } else {
                            ((M2.f) oVar).c(Integer.valueOf(i4));
                            return;
                        }
                    }
                    break;
                case 899751132:
                    if (str.equals("getScannedResults")) {
                        ((M2.f) oVar).c(d());
                        return;
                    }
                    break;
                case 1416652815:
                    if (str.equals("canStartScan")) {
                        Boolean bool2 = (Boolean) mVar.a("askPermissions");
                        if (bool2 == null) {
                            ((M2.f) oVar).b("InvalidArgs", "askPermissions argument is null", null);
                            return;
                        }
                        int iC = c(bool2.booleanValue());
                        if (iC == -1) {
                            a(new a(0, (M2.f) oVar, this));
                            return;
                        } else {
                            ((M2.f) oVar).c(Integer.valueOf(iC));
                            return;
                        }
                    }
                    break;
            }
        }
        ((M2.f) oVar).a();
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        K3.i.e(bVar, "binding");
        W0 w4 = (W0) bVar;
        this.f1816m = (Activity) w4.f7003k;
        w4.b(this);
    }

    @Override // h3.h
    public final void s(Object obj, g gVar) {
        this.f1823v = gVar;
        gVar.c(d());
    }
}
