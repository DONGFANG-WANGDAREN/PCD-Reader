package p042k;

import A2.j;
import C1.l;
import E.AbstractC0009j;
import J1.e;
import K3.i;
import L1.f;
import L1.g;
import L2.C0053d;
import L2.C0054e;
import L2.C0055f;
import T2.d;
import T3.a;
import T3.o;
import android.app.Activity;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.baseflow.geolocator.GeolocatorLocationService;
import com.mindcloudgo.go.R;
import h3.h;
import h3.m;
import h3.n;
import h3.r;
import h3.s;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import p022e3.b;
import p076s.c;

/* JADX INFO: loaded from: classes.dex */
public final class W0 implements n, h, b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f7003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f7004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f7005m;
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f7006o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f7007p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f7008q;

    public W0(Context context, int i4) {
        switch (i4) {
            case 3:
                i.e(context, "context");
                this.f7003k = context;
                this.f7004l = new AtomicInteger(0);
                this.f7005m = new ConcurrentHashMap();
                this.f7007p = new Handler(Looper.getMainLooper());
                break;
            default:
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                this.n = layoutParams;
                this.f7006o = new Rect();
                this.f7007p = new int[2];
                this.f7008q = new int[2];
                this.f7003k = context;
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
                this.f7004l = viewInflate;
                this.f7005m = (TextView) viewInflate.findViewById(R.id.message);
                layoutParams.setTitle(W0.class.getSimpleName());
                layoutParams.packageName = context.getPackageName();
                layoutParams.type = 1002;
                layoutParams.width = -2;
                layoutParams.height = -2;
                layoutParams.format = -3;
                layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
                layoutParams.flags = 24;
                break;
        }
    }

    public static String f(String str) {
        Pattern patternCompile = Pattern.compile("\r\n|\r|\n");
        i.d(patternCompile, "compile(...)");
        i.e(str, "input");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("%0D%0A");
        i.d(strReplaceAll, "replaceAll(...)");
        return o.d0(strReplaceAll, "\"", "%22");
    }

    public static final byte[] h(String str) {
        byte[] bytes = str.getBytes(a.f2007a);
        i.d(bytes, "getBytes(...)");
        return bytes;
    }

    public static final String i(String str, String str2) {
        return "--" + str + "\r\nContent-Disposition: form-data; name=\"" + f(str2) + "\"\r\n\r\n";
    }

    public static final String j(String str, W0 w4, String str2, C0054e c0054e) {
        return "--" + str + "\r\nContent-Disposition: form-data; name=\"" + f(str2) + "\"; filename=\"" + f(c0054e.f1073b) + "\"\r\nContent-Type: " + c0054e.f1074c + "\r\n\r\n";
    }

    public static final void k(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        bufferedOutputStream.write(h(str));
    }

    public void a(r rVar) {
        ((HashSet) this.n).add(rVar);
    }

    public void b(s sVar) {
        ((HashSet) this.f7005m).add(sVar);
    }

    public boolean c() {
        Network network = (Network) this.n;
        if (network == null) {
            Log.w("CellularSocketHelper", "蜂窝网络不可用，无法绑定进程");
            return false;
        }
        Object systemService = this.f7003k.getSystemService("connectivity");
        i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        boolean zBindProcessToNetwork = ((ConnectivityManager) systemService).bindProcessToNetwork(network);
        Log.i("CellularSocketHelper", "进程绑定到蜂窝网络: " + network + ", 结果: " + zBindProcessToNetwork);
        return zBindProcessToNetwork;
    }

    public void d(int i4) {
        C0055f c0055f = (C0055f) ((ConcurrentHashMap) this.f7005m).remove(Integer.valueOf(i4));
        if (c0055f == null) {
            return;
        }
        try {
            p001a0.h hVar = c0055f.d;
            if (hVar != null) {
                hVar.interrupt();
            }
            c0055f.f1078a.close();
            Log.i("CellularSocketHelper", "Socket关闭: id=" + i4);
        } catch (Exception e5) {
            Log.w("CellularSocketHelper", "关闭Socket异常: id=" + i4, e5);
        }
    }

    public void e(boolean z4) {
        f fVar;
        f fVar2;
        Log.e("FlutterGeolocator", "Geolocator position updates stopped");
        GeolocatorLocationService geolocatorLocationService = (GeolocatorLocationService) this.f7006o;
        if (geolocatorLocationService == null || (!z4 ? geolocatorLocationService.f4560m == 0 : geolocatorLocationService.n == 1)) {
            Log.e("FlutterGeolocator", "There is still another flutter engine connected, not stopping location service");
        } else {
            geolocatorLocationService.n--;
            Log.d("FlutterGeolocator", "Stopping location service.");
            L1.h hVar = geolocatorLocationService.f4563q;
            if (hVar != null && (fVar2 = geolocatorLocationService.f4562p) != null) {
                fVar2.f930k.remove(hVar);
                hVar.d();
            }
            GeolocatorLocationService geolocatorLocationService2 = (GeolocatorLocationService) this.f7006o;
            if (geolocatorLocationService2.f4559l) {
                Log.d("FlutterGeolocator", "Stop service in foreground.");
                geolocatorLocationService2.stopForeground(1);
                geolocatorLocationService2.b();
                geolocatorLocationService2.f4559l = false;
                geolocatorLocationService2.f4566t = null;
            }
        }
        L1.h hVar2 = (L1.h) this.f7008q;
        if (hVar2 == null || (fVar = (f) this.f7007p) == null) {
            return;
        }
        fVar.f930k.remove(hVar2);
        hVar2.d();
        this.f7008q = null;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x038c  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x02ee: MOVE (r4 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]) (LINE:751), block:B:129:0x02ee */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public C0053d g(String str, ArrayList arrayList, Map map, Map map2, String str2, int i4, boolean z4) throws Throwable {
        ?? r8;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        Throwable th;
        String strW;
        W0 w4 = this;
        String str3 = str2;
        Network network = (Network) w4.n;
        if (network == null) {
            Log.e("CellularSocketHelper", "蜂窝网络不可用，无法 multipart 上传");
            return new C0053d(-1, null, "蜂窝网络不可用", false);
        }
        ArrayList<C0054e> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map map3 = (Map) it.next();
            Object obj = map3.get("path");
            String str4 = obj instanceof String ? (String) obj : null;
            if (str4 == null || o.a0(str4)) {
                return new C0053d(-1, null, "multipart 文件路径为空", false);
            }
            File file = new File(str4);
            if (!file.isFile() || !file.canRead()) {
                return new C0053d(-1, null, "multipart 文件不可读: ".concat(str4), false);
            }
            Object obj2 = map3.get("fileName");
            String name = obj2 instanceof String ? (String) obj2 : null;
            if (name == null) {
                name = file.getName();
            } else {
                if (o.a0(name)) {
                    name = null;
                }
                if (name == null) {
                    name = file.getName();
                }
            }
            String str5 = name;
            Object obj3 = map3.get("contentType");
            String str6 = obj3 instanceof String ? (String) obj3 : null;
            if (str6 == null) {
                str6 = "application/octet-stream";
            } else {
                if (o.a0(str6) || o.S(str6, '\r') || o.S(str6, '\n')) {
                    str6 = null;
                }
                if (str6 == null) {
                    str6 = "application/octet-stream";
                }
            }
            String str7 = str6;
            i.b(str5);
            arrayList2.add(new C0054e(file, str5, str7, file.length()));
        }
        if (arrayList2.isEmpty() && map2.isEmpty()) {
            return new C0053d(-1, null, "multipart 请求内容为空", false);
        }
        String string = UUID.randomUUID().toString();
        i.d(string, "toString(...)");
        String strConcat = "----MCGCellularBoundary".concat(o.d0(string, "-", ""));
        long length = 0;
        for (Map.Entry entry : map2.entrySet()) {
            length = length + ((long) h(i(strConcat, (String) entry.getKey())).length) + ((long) h((String) entry.getValue()).length) + ((long) 2);
        }
        for (C0054e c0054e : arrayList2) {
            length = length + ((long) h(j(strConcat, w4, str3, c0054e)).length) + c0054e.d + ((long) 2);
        }
        String strD = p066q.a.d("--", strConcat, "--\r\n");
        long length2 = length + ((long) h(strD).length);
        try {
            try {
                URLConnection uRLConnectionOpenConnection = network.openConnection(new URL(str));
                i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setInstanceFollowRedirects(z4);
                    httpURLConnection.setConnectTimeout(i4);
                    httpURLConnection.setReadTimeout(i4);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setFixedLengthStreamingMode(length2);
                    for (Map.Entry entry2 : map.entrySet()) {
                        try {
                            httpURLConnection.setRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
                        } catch (Exception e5) {
                            e = e5;
                            Log.e("CellularSocketHelper", "蜂窝 multipart 上传失败: " + str, e);
                            C0053d c0053d = new C0053d(-1, null, e.getMessage(), false);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            return c0053d;
                        }
                    }
                    try {
                        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + strConcat);
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        try {
                            for (Map.Entry entry3 : map2.entrySet()) {
                                try {
                                    String str8 = (String) entry3.getKey();
                                    String str9 = (String) entry3.getValue();
                                    k(bufferedOutputStream, i(strConcat, str8));
                                    k(bufferedOutputStream, str9);
                                    k(bufferedOutputStream, "\r\n");
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        k2.a.i(bufferedOutputStream, th);
                                        throw th3;
                                    }
                                }
                            }
                            byte[] bArr = new byte[65536];
                            for (C0054e c0054e2 : arrayList2) {
                                k(bufferedOutputStream, j(strConcat, w4, str3, c0054e2));
                                FileInputStream fileInputStream = new FileInputStream(c0054e2.f1072a);
                                ArrayList arrayList3 = arrayList2;
                                try {
                                    long j4 = c0054e2.d;
                                    while (j4 > 0) {
                                        ArrayList arrayList4 = arrayList3;
                                        HttpURLConnection httpURLConnection3 = httpURLConnection;
                                        try {
                                            int i5 = fileInputStream.read(bArr, 0, (int) Math.min(65536, j4));
                                            if (i5 == -1) {
                                                throw new IOException("multipart 文件上传过程中变小: " + c0054e2.f1073b);
                                            }
                                            bufferedOutputStream.write(bArr, 0, i5);
                                            j4 -= (long) i5;
                                            arrayList3 = arrayList4;
                                            httpURLConnection = httpURLConnection3;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            Throwable th5 = th;
                                            try {
                                                throw th5;
                                            } catch (Throwable th6) {
                                                k2.a.i(fileInputStream, th5);
                                                throw th6;
                                            }
                                        }
                                    }
                                    ArrayList arrayList5 = arrayList3;
                                    HttpURLConnection httpURLConnection4 = httpURLConnection;
                                    try {
                                        fileInputStream.close();
                                        k(bufferedOutputStream, "\r\n");
                                        w4 = this;
                                        arrayList2 = arrayList5;
                                        httpURLConnection = httpURLConnection4;
                                        str3 = str2;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        th = th;
                                        throw th;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            }
                            HttpURLConnection httpURLConnection5 = httpURLConnection;
                            ArrayList arrayList6 = arrayList2;
                            k(bufferedOutputStream, strD);
                            bufferedOutputStream.flush();
                            bufferedOutputStream.close();
                            int responseCode = httpURLConnection5.getResponseCode();
                            if (200 > responseCode || responseCode >= 300) {
                                InputStream errorStream = httpURLConnection5.getErrorStream();
                                if (errorStream != null) {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, a.f2007a), 8192);
                                    try {
                                        strW = p000a.a.W(bufferedReader);
                                        bufferedReader.close();
                                    } catch (Throwable th9) {
                                        try {
                                            throw th9;
                                        } catch (Throwable th10) {
                                            k2.a.i(bufferedReader, th9);
                                            throw th10;
                                        }
                                    }
                                } else {
                                    strW = null;
                                }
                            } else {
                                InputStream inputStream = httpURLConnection5.getInputStream();
                                i.d(inputStream, "getInputStream(...)");
                                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, a.f2007a), 8192);
                                try {
                                    strW = p000a.a.W(bufferedReader2);
                                    bufferedReader2.close();
                                } catch (Throwable th11) {
                                    try {
                                        throw th11;
                                    } catch (Throwable th12) {
                                        k2.a.i(bufferedReader2, th11);
                                        throw th12;
                                    }
                                }
                            }
                            Log.i("CellularSocketHelper", "蜂窝 multipart 上传完成: " + str + ", code=" + responseCode + ", files=" + arrayList6.size());
                            C0053d c0053d2 = new C0053d(responseCode, strW, null, 200 <= responseCode && responseCode < 300);
                            httpURLConnection5.disconnect();
                            return c0053d2;
                        } catch (Throwable th13) {
                            th = th13;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        httpURLConnection = httpURLConnection2;
                        Log.e("CellularSocketHelper", "蜂窝 multipart 上传失败: " + str, e);
                        C0053d c0053d3 = new C0053d(-1, null, e.getMessage(), false);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return c0053d3;
                    } catch (Throwable th14) {
                        th = th14;
                        r8 = httpURLConnection;
                        if (r8 != 0) {
                            r8.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                } catch (Throwable th15) {
                    th = th15;
                }
            } catch (Throwable th16) {
                th = th16;
                r8 = network;
            }
        } catch (Exception e8) {
            e = e8;
            httpURLConnection = null;
        } catch (Throwable th17) {
            th = th17;
            r8 = 0;
        }
    }

    public void l() {
        I1.h hVar = (I1.h) this.f7006o;
        if (hVar != null) {
            try {
                Object systemService = this.f7003k.getSystemService("connectivity");
                i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ((ConnectivityManager) systemService).unregisterNetworkCallback(hVar);
            } catch (Exception e5) {
                Log.w("CellularSocketHelper", "释放蜂窝网络回调异常", e5);
            }
        }
        this.f7006o = null;
        this.n = null;
    }

    public void m(r rVar) {
        ((HashSet) this.n).remove(rVar);
    }

    public synchronized boolean n(long j4) {
        if (((Network) this.n) != null) {
            return true;
        }
        Object systemService = this.f7003k.getSystemService("connectivity");
        i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addCapability(12).build();
        I1.h hVar = new I1.h(this, countDownLatch);
        this.f7006o = hVar;
        connectivityManager.requestNetwork(networkRequestBuild, hVar);
        boolean zAwait = countDownLatch.await(j4, TimeUnit.MILLISECONDS);
        if (!zAwait) {
            Log.e("CellularSocketHelper", "请求蜂窝网络超时");
            connectivityManager.unregisterNetworkCallback(hVar);
            this.f7006o = null;
        }
        return zAwait;
    }

    public void o() {
        if (((C1.i) this.f7005m) == null) {
            Log.d("FlutterGeolocator", "Tried to stop listening when no MethodChannel had been initialized.");
            return;
        }
        e(false);
        ((C1.i) this.f7005m).b0(null);
        this.f7005m = null;
    }

    @Override // h3.h
    public void onCancel() {
        e(true);
    }

    @Override // h3.n
    public void onMethodCall(m mVar, h3.o oVar) {
        HashMap map = (HashMap) this.f7006o;
        f fVar = (f) this.f7005m;
        M1.a aVar = (M1.a) this.f7004l;
        String str = mVar.f5976a;
        Object obj = mVar.f5977b;
        str.getClass();
        int i4 = 7;
        int i5 = 2;
        boolean z4 = false;
        switch (str) {
            case "getCurrentPosition":
                try {
                    Context context = this.f7003k;
                    aVar.getClass();
                    int iA = M1.a.a(context);
                    if (!(iA == 3 || iA == 4)) {
                        ((M2.f) oVar).b(j.e(5), j.d(5), null);
                        return;
                    }
                    Map map2 = (Map) obj;
                    boolean zBooleanValue = map2.get("forceLocationManager") != null ? ((Boolean) map2.get("forceLocationManager")).booleanValue() : false;
                    L1.j jVarA = L1.j.a(map2);
                    String str2 = (String) map2.get("requestId");
                    boolean[] zArr = {false};
                    Context context2 = this.f7003k;
                    fVar.getClass();
                    L1.h hVarB = f.b(context2, zBooleanValue, jVarA);
                    map.put(str2, hVarB);
                    Activity activity = (Activity) this.f7007p;
                    M2.f fVar2 = (M2.f) oVar;
                    e eVar = new e(this, zArr, hVarB, str2, fVar2);
                    e eVar2 = new e(this, zArr, hVarB, str2, fVar2);
                    fVar.f930k.add(hVarB);
                    hVarB.f(activity, eVar, eVar2);
                    return;
                } catch (K1.b unused) {
                    ((M2.f) oVar).b(j.e(4), j.d(4), null);
                    return;
                }
            case "getLastKnownPosition":
                try {
                    Context context3 = this.f7003k;
                    aVar.getClass();
                    int iA2 = M1.a.a(context3);
                    if (!(iA2 == 3 || iA2 == 4)) {
                        ((M2.f) oVar).b(j.e(5), j.d(5), null);
                        return;
                    }
                    Boolean bool = (Boolean) mVar.a("forceLocationManager");
                    Context context4 = this.f7003k;
                    if (bool != null && bool.booleanValue()) {
                        z4 = true;
                    }
                    M2.f fVar3 = (M2.f) oVar;
                    J1.f fVar4 = new J1.f(fVar3, 2);
                    J1.f fVar5 = new J1.f(fVar3, 3);
                    fVar.getClass();
                    f.b(context4, z4, null).c(fVar4, fVar5);
                    return;
                } catch (K1.b unused2) {
                    ((M2.f) oVar).b(j.e(4), j.d(4), null);
                    return;
                }
            case "openLocationSettings":
                Context context5 = this.f7003k;
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.addFlags(268435456);
                    intent.addFlags(1073741824);
                    intent.addFlags(8388608);
                    context5.startActivity(intent);
                    z4 = true;
                } catch (Exception unused3) {
                }
                ((M2.f) oVar).c(Boolean.valueOf(z4));
                return;
            case "openAppSettings":
                Context context6 = this.f7003k;
                try {
                    Intent intent2 = new Intent();
                    intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.addCategory("android.intent.category.DEFAULT");
                    intent2.setData(Uri.parse("package:" + context6.getPackageName()));
                    intent2.addFlags(268435456);
                    intent2.addFlags(1073741824);
                    intent2.addFlags(8388608);
                    context6.startActivity(intent2);
                    z4 = true;
                } catch (Exception unused4) {
                }
                ((M2.f) oVar).c(Boolean.valueOf(z4));
                return;
            case "isLocationServiceEnabled":
                Context context7 = this.f7003k;
                l lVar = new l(i4, z4);
                lVar.f215l = (M2.f) oVar;
                if (context7 == null) {
                    fVar.getClass();
                    ((M2.f) lVar.f215l).b(j.e(3), j.d(3), null);
                }
                fVar.getClass();
                f.b(context7, false, null).e(lVar);
                return;
            case "checkPermission":
                try {
                    Context context8 = this.f7003k;
                    aVar.getClass();
                    int iA3 = M.i.a(M1.a.a(context8));
                    if (iA3 == 0) {
                        i5 = 0;
                    } else if (iA3 == 1) {
                        i5 = 1;
                    } else if (iA3 != 2) {
                        if (iA3 != 3) {
                            throw new IndexOutOfBoundsException();
                        }
                        i5 = 3;
                    }
                    ((M2.f) oVar).c(Integer.valueOf(i5));
                    return;
                } catch (K1.b unused5) {
                    ((M2.f) oVar).b(j.e(4), j.d(4), null);
                    return;
                }
            case "requestPermission":
                try {
                    aVar.d((Activity) this.f7007p, new J1.f((M2.f) oVar, 0), new J1.f((M2.f) oVar, 1));
                    return;
                } catch (K1.b unused6) {
                    ((M2.f) oVar).b(j.e(4), j.d(4), null);
                    return;
                }
            case "getLocationAccuracy":
                Context context9 = this.f7003k;
                ((g) this.n).getClass();
                if (k2.a.h(context9, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                    if (k2.a.h(context9, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        i5 = 1;
                    } else {
                        ((M2.f) oVar).b(j.e(5), j.d(5), null);
                        i5 = 0;
                    }
                }
                if (i5 != 0) {
                    ((M2.f) oVar).c(Integer.valueOf(M.i.a(i5)));
                    return;
                }
                return;
            case "cancelGetCurrentPosition":
                String str3 = (String) ((Map) obj).get("requestId");
                L1.h hVar = (L1.h) map.get(str3);
                if (hVar != null) {
                    hVar.d();
                }
                map.remove(str3);
                ((M2.f) oVar).c(null);
                return;
            default:
                ((M2.f) oVar).a();
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // h3.h
    public void s(Object obj, h3.g gVar) {
        Map map;
        f fVar = (f) this.f7007p;
        L1.b bVar = null;
        bVar = null;
        try {
            M1.a aVar = (M1.a) this.f7004l;
            Context context = this.f7003k;
            aVar.getClass();
            int iA = M1.a.a(context);
            boolean zBooleanValue = false;
            if ((iA == 3 || iA == 4) != true) {
                gVar.b(j.e(5), j.d(5), null);
                return;
            }
            if (((GeolocatorLocationService) this.f7006o) == null) {
                Log.e("FlutterGeolocator", "Location background service has not started correctly");
                return;
            }
            Map map2 = (Map) obj;
            if (map2 != null && map2.get("forceLocationManager") != null) {
                zBooleanValue = ((Boolean) map2.get("forceLocationManager")).booleanValue();
            }
            L1.j jVarA = L1.j.a(map2);
            if (map2 != null && (map = (Map) map2.get("foregroundNotificationConfig")) != null) {
                Map map3 = (Map) map.get("notificationIcon");
                L1.a aVar2 = map3 == null ? null : new L1.a((String) map3.get("name"), 0, (String) map3.get("defType"));
                String str = (String) map.get("notificationTitle");
                String str2 = (String) map.get("notificationChannelName");
                String str3 = (String) map.get("notificationText");
                Boolean bool = (Boolean) map.get("enableWifiLock");
                Boolean bool2 = (Boolean) map.get("enableWakeLock");
                Boolean bool3 = (Boolean) map.get("setOngoing");
                Object obj2 = map.get("color");
                bVar = new L1.b(str, str3, str2, aVar2, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), obj2 != null ? Integer.valueOf(((Number) obj2).intValue()) : null);
            }
            if (bVar == null) {
                Log.e("FlutterGeolocator", "Geolocator position updates started");
                Context context2 = this.f7003k;
                boolean zEquals = Boolean.TRUE.equals(Boolean.valueOf(zBooleanValue));
                fVar.getClass();
                L1.h hVarB = f.b(context2, zEquals, jVarA);
                this.f7008q = hVarB;
                Activity activity = (Activity) this.n;
                J1.a aVar3 = new J1.a(gVar, 2);
                J1.a aVar4 = new J1.a(gVar, 3);
                fVar.f930k.add(hVarB);
                hVarB.f(activity, aVar3, aVar4);
                return;
            }
            Log.e("FlutterGeolocator", "Geolocator position updates started using Android foreground service");
            GeolocatorLocationService geolocatorLocationService = (GeolocatorLocationService) this.f7006o;
            geolocatorLocationService.n++;
            if (geolocatorLocationService.f4562p != null) {
                L1.h hVarB2 = f.b(geolocatorLocationService.getApplicationContext(), Boolean.TRUE.equals(Boolean.valueOf(zBooleanValue)), jVarA);
                geolocatorLocationService.f4563q = hVarB2;
                f fVar2 = geolocatorLocationService.f4562p;
                Activity activity2 = geolocatorLocationService.f4561o;
                J1.a aVar5 = new J1.a(gVar, 0);
                J1.a aVar6 = new J1.a(gVar, 1);
                fVar2.f930k.add(hVarB2);
                hVarB2.f(activity2, aVar5, aVar6);
            }
            GeolocatorLocationService geolocatorLocationService2 = (GeolocatorLocationService) this.f7006o;
            if (geolocatorLocationService2.f4566t != null) {
                Log.d("FlutterGeolocator", "Service already in foreground mode.");
                d dVar = geolocatorLocationService2.f4566t;
                if (dVar != null) {
                    dVar.y(bVar, geolocatorLocationService2.f4559l);
                    geolocatorLocationService2.a(bVar);
                }
            } else {
                Log.d("FlutterGeolocator", "Start service in foreground mode.");
                Context applicationContext = geolocatorLocationService2.getApplicationContext();
                geolocatorLocationService2.f4566t = new d(applicationContext, bVar);
                String str4 = bVar.f913c;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 26) {
                    p076s.j jVar = new p076s.j(applicationContext);
                    A2.a.k();
                    NotificationChannel notificationChannelC = A2.a.c(str4);
                    notificationChannelC.setLockscreenVisibility(0);
                    if (i4 >= 26) {
                        AbstractC0009j.b(jVar.f8406a, notificationChannelC);
                    }
                }
                geolocatorLocationService2.startForeground(75415, ((c) geolocatorLocationService2.f4566t.f2005l).a());
                geolocatorLocationService2.f4559l = true;
            }
            geolocatorLocationService2.a(bVar);
        } catch (K1.b unused) {
            gVar.b(j.e(4), j.d(4), null);
        }
    }
}
