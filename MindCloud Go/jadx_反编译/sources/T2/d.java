package T2;

import K.C0038n;
import K.C0039o;
import K.C0040p;
import K3.i;
import K3.o;
import O.v;
import T0.f;
import U.C0079d;
import U.C0088m;
import U.C0091p;
import U.G;
import U0.e;
import W2.t;
import W2.u;
import W2.z;
import X.AbstractC0126a;
import X3.j;
import X3.m;
import Z.g;
import Z.l;
import android.app.Activity;
import android.app.Notification;
import android.app.PendingIntent;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.MediaCodec;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Uri;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.lifecycle.C;
import androidx.lifecycle.D;
import h3.h;
import h3.n;
import io.sentry.ProfileChunk;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.Request;
import io.sentry.vendor.Base64;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import p006b0.C0167b;
import p015d0.C0195e;
import p042k.AbstractC0253m;
import p065p3.C0313m;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h, n, u, X3.d, g {
    public static d n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f2005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f2006m;

    public /* synthetic */ d(int i4, Object obj, Object obj2) {
        this.f2004k = i4;
        this.f2005l = obj;
        this.f2006m = obj2;
    }

    public static void c(d dVar, boolean z4, boolean z5) {
        synchronized (dVar) {
            boolean z6 = false;
            if (z4) {
                if (((PowerManager.WakeLock) dVar.f2005l) == null) {
                    if (((Context) dVar.f2006m).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                        AbstractC0126a.s("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                        return;
                    }
                    PowerManager powerManager = (PowerManager) ((Context) dVar.f2006m).getSystemService("power");
                    if (powerManager == null) {
                        AbstractC0126a.s("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                        return;
                    } else {
                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                        dVar.f2005l = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.setReferenceCounted(false);
                    }
                }
            }
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) dVar.f2005l;
            if (wakeLock == null) {
                return;
            }
            if (z4 && z5) {
                z6 = true;
            }
            if (z6) {
                wakeLock.acquire();
            } else {
                wakeLock.release();
            }
        }
    }

    public static void d(d dVar, C0167b c0167b) {
        dVar.getClass();
        for (Map.Entry entry : new HashMap((HashMap) dVar.f2005l).entrySet()) {
            if (entry.getKey() != null) {
                throw new ClassCastException();
            }
            List list = (List) entry.getValue();
            if (!f(c0167b, list).equals(f((C0167b) dVar.f2006m, list))) {
                throw null;
            }
        }
        dVar.f2006m = c0167b;
    }

    public static C0167b f(C0167b c0167b, List list) {
        c0167b.getClass();
        Map map = c0167b.f4154a;
        HashMap map2 = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                map2.remove(str);
            }
        }
        return new C0167b(map2);
    }

    public static boolean g(Editable editable, KeyEvent keyEvent, boolean z4) {
        v[] vVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (vVarArr = (v[]) editable.getSpans(selectionStart, selectionEnd, v.class)) != null && vVarArr.length > 0) {
                for (v vVar : vVarArr) {
                    int spanStart = editable.getSpanStart(vVar);
                    int spanEnd = editable.getSpanEnd(vVar);
                    if ((z4 && spanStart == selectionStart) || ((!z4 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String i(int i4) {
        return String.format("%d.%d.%d.%d", Arrays.copyOf(new Object[]{Integer.valueOf(i4 & 255), Integer.valueOf((i4 >> 8) & 255), Integer.valueOf((i4 >> 16) & 255), Integer.valueOf((i4 >> 24) & 255)}, 4));
    }

    @Override // W2.u
    public void a(KeyEvent keyEvent, C0088m c0088m) {
        int action = keyEvent.getAction();
        if (action != 0 && action != 1) {
            c0088m.c(false);
            return;
        }
        Character chA = ((t) this.f2006m).a(keyEvent.getUnicodeChar());
        boolean z4 = action != 0;
        p030g3.b bVar = (p030g3.b) this.f2005l;
        E0.a aVar = new E0.a(7, c0088m);
        B2.b bVar2 = bVar.f5659a;
        HashMap map = new HashMap();
        map.put("type", z4 ? "keyup" : "keydown");
        map.put("keymap", ProfileChunk.PLATFORM_ANDROID);
        map.put(FeatureFlags.TYPE, Integer.valueOf(keyEvent.getFlags()));
        map.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        map.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        map.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        map.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        map.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        map.put("character", chA.toString());
        map.put("source", Integer.valueOf(keyEvent.getSource()));
        map.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        map.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        bVar2.n(map, new E0.a(23, aVar));
    }

    @Override // Z.g
    public Z.h b() {
        return new l((Context) this.f2006m, ((e) this.f2005l).b());
    }

    public void e() {
        this.f2005l = null;
        this.f2006m = null;
    }

    public byte[] h(K0.a aVar) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.f2006m;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f2005l;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(aVar.f876a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(aVar.f877b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(aVar.f878c);
            dataOutputStream.writeLong(aVar.d);
            dataOutputStream.write(aVar.f879e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e5) {
            throw new RuntimeException(e5);
        }
    }

    public C j(Class cls, String str) {
        i.e(str, "key");
        throw null;
    }

    public C0195e k(C0091p c0091p, C0079d c0079d) {
        boolean zBooleanValue;
        c0091p.getClass();
        int i4 = c0091p.f2246G;
        c0079d.getClass();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 29 || i4 == -1) {
            return C0195e.d;
        }
        Context context = (Context) this.f2006m;
        Boolean bool = (Boolean) this.f2005l;
        boolean z4 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = V.i.j(context).getParameters("offloadVariableRateSupported");
                this.f2005l = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.f2005l = Boolean.FALSE;
            }
            zBooleanValue = ((Boolean) this.f2005l).booleanValue();
        }
        String str = c0091p.n;
        str.getClass();
        int iC = G.c(str, c0091p.f2263k);
        if (iC == 0 || i5 < X.G.q(iC)) {
            return C0195e.d;
        }
        int iR = X.G.r(c0091p.f2245F);
        if (iR == 0) {
            return C0195e.d;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i4).setChannelMask(iR).setEncoding(iC).build();
            if (i5 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, c0079d.a())) {
                    return C0195e.d;
                }
                f fVar = new f();
                fVar.f1850a = true;
                fVar.f1852c = zBooleanValue;
                return fVar.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, c0079d.a());
            if (playbackOffloadSupport == 0) {
                return C0195e.d;
            }
            f fVar2 = new f();
            if (i5 > 32 && playbackOffloadSupport == 2) {
                z4 = true;
            }
            fVar2.f1850a = true;
            fVar2.f1851b = z4;
            fVar2.f1852c = zBooleanValue;
            return fVar2.a();
        } catch (IllegalArgumentException unused) {
            return C0195e.d;
        }
    }

    public synchronized Map l() {
        try {
            if (((Map) this.f2006m) == null) {
                this.f2006m = Collections.unmodifiableMap(new HashMap((HashMap) this.f2005l));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.f2006m;
    }

    public WifiConfiguration m() {
        WifiManager wifiManager = (WifiManager) this.f2005l;
        try {
            return (WifiConfiguration) wifiManager.getClass().getMethod("getWifiApConfiguration", null).invoke(wifiManager, null);
        } catch (Exception e5) {
            Log.e(d.class.toString(), "", e5);
            return null;
        }
    }

    public b n() {
        WifiManager wifiManager = (WifiManager) this.f2005l;
        try {
            int iIntValue = ((Integer) wifiManager.getClass().getMethod("getWifiApState", null).invoke(wifiManager, null)).intValue();
            if (iIntValue >= 10) {
                iIntValue -= 10;
            }
            return ((b[]) b.class.getEnumConstants())[iIntValue];
        } catch (Exception e5) {
            Log.e(d.class.toString(), "", e5);
            return b.f1999o;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // X3.d
    public Object o(X3.e eVar, p106z3.c cVar) throws Throwable {
        j jVar;
        Throwable th;
        Y3.l lVar;
        d dVar;
        X3.e eVar2;
        X3.d dVar2;
        m mVar;
        C0313m c0313m;
        switch (this.f2004k) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                if (cVar instanceof j) {
                    jVar = (j) cVar;
                    int i4 = jVar.f2981o;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        jVar.f2981o = i4 - Integer.MIN_VALUE;
                    } else {
                        jVar = new j(this, cVar);
                    }
                } else {
                    jVar = new j(this, cVar);
                }
                Object obj = jVar.n;
                A3.a aVar = A3.a.f67k;
                int i5 = jVar.f2981o;
                if (i5 == 0) {
                    p095w1.g.n(obj);
                    p106z3.h hVar = jVar.f184l;
                    i.b(hVar);
                    Y3.l lVar2 = new Y3.l(eVar, hVar);
                    try {
                        C0038n c0038n = (C0038n) this.f2005l;
                        jVar.f2983q = this;
                        jVar.f2984r = eVar;
                        jVar.f2985s = lVar2;
                        jVar.f2981o = 1;
                        if (c0038n.invoke(lVar2, jVar) == aVar) {
                            return aVar;
                        }
                        dVar = this;
                        eVar2 = eVar;
                        lVar = lVar2;
                        lVar.g();
                        dVar2 = (X3.d) dVar.f2006m;
                        jVar.f2983q = null;
                        jVar.f2984r = null;
                        jVar.f2985s = null;
                        jVar.f2981o = 2;
                        if (dVar2.o(eVar2, jVar) == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        lVar = lVar2;
                        lVar.g();
                        throw th;
                    }
                } else if (i5 == 1) {
                    lVar = jVar.f2985s;
                    eVar2 = jVar.f2984r;
                    dVar = jVar.f2983q;
                    try {
                        p095w1.g.n(obj);
                        lVar.g();
                        dVar2 = (X3.d) dVar.f2006m;
                        jVar.f2983q = null;
                        jVar.f2984r = null;
                        jVar.f2985s = null;
                        jVar.f2981o = 2;
                        if (dVar2.o(eVar2, jVar) == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        lVar.g();
                        throw th;
                    }
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p095w1.g.n(obj);
                }
                return p097w3.h.f9088a;
            case 20:
                Object objO = ((d) this.f2005l).o(new X3.l(new o(), eVar, (C0040p) this.f2006m), cVar);
                return objO == A3.a.f67k ? objO : p097w3.h.f9088a;
            default:
                if (cVar instanceof m) {
                    mVar = (m) cVar;
                    int i6 = mVar.f2993o;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        mVar.f2993o = i6 - Integer.MIN_VALUE;
                    } else {
                        mVar = new m(this, cVar);
                    }
                } else {
                    mVar = new m(this, cVar);
                }
                Object obj2 = mVar.n;
                A3.a aVar2 = A3.a.f67k;
                int i7 = mVar.f2993o;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0313m = mVar.f2995q;
                    try {
                        p095w1.g.n(obj2);
                    } catch (Y3.a e5) {
                        e = e5;
                        if (e.f3164k != c0313m) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    p095w1.g.n(obj2);
                    d dVar3 = (d) this.f2005l;
                    C0313m c0313m2 = new C0313m((C0039o) this.f2006m, eVar);
                    try {
                        mVar.f2995q = c0313m2;
                        mVar.f2993o = 1;
                        if (dVar3.o(c0313m2, mVar) == aVar2) {
                            return aVar2;
                        }
                    } catch (Y3.a e6) {
                        e = e6;
                        c0313m = c0313m2;
                        if (e.f3164k != c0313m) {
                            throw e;
                        }
                    }
                }
                return p097w3.h.f9088a;
        }
    }

    @Override // h3.h
    public void onCancel() {
        this.f2005l = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:212:0x04ea  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
    
        if (r7.equals("shareFilesWithResult") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (r7.equals("shareWithResult") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if ((r5 instanceof java.util.Map) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
    
        if (r11 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0092, code lost:
    
        if (r2.b((M2.f) r19) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        r2 = r18.a("text");
        K3.i.c(r2, "null cannot be cast to non-null type kotlin.String");
        r6.h((java.lang.String) r2, (java.lang.String) r18.a("subject"), r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a8, code lost:
    
        if (r11 != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        if (r11 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
    
        ((M2.f) r19).c("dev.fluttercommunity.plus/share/unavailable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b5, code lost:
    
        ((M2.f) r19).c(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c3, code lost:
    
        throw new java.lang.IllegalArgumentException("Map arguments expected");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ca, code lost:
    
        if (r7.equals("shareFiles") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d6, code lost:
    
        if ((r5 instanceof java.util.Map) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
    
        if (r11 == false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e2, code lost:
    
        if (r2.b((M2.f) r19) != false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e5, code lost:
    
        r2 = r18.a("paths");
        K3.i.b(r2);
        r6.i((java.util.List) r2, (java.util.List) r18.a("mimeTypes"), (java.lang.String) r18.a("text"), (java.lang.String) r18.a("subject"), r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010b, code lost:
    
        if (r11 != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
    
        if (r11 == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010f, code lost:
    
        ((M2.f) r19).c("dev.fluttercommunity.plus/share/unavailable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0117, code lost:
    
        ((M2.f) r19).c(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0120, code lost:
    
        ((M2.f) r19).b("Share failed", r0.getMessage(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0133, code lost:
    
        throw new java.lang.IllegalArgumentException("Map arguments expected");
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0041, code lost:
    
        if (r7.equals("share") == false) goto L41;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v57 */
    @Override // h3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMethodCall(h3.m mVar, h3.o oVar) {
        ?? IsLocationEnabled;
        switch (this.f2004k) {
            case 8:
                Context context = (Context) this.f2006m;
                N1.c cVar = (N1.c) this.f2005l;
                String str = mVar.f5976a;
                Object obj = mVar.f5977b;
                str.getClass();
                int i4 = 4;
                switch (str) {
                    case "checkServiceStatus":
                        int i5 = Integer.parseInt(obj.toString());
                        if (context == null) {
                            Log.d("permissions_handler", "Context cannot be null.");
                            ((M2.f) oVar).b("PermissionHandler.ServiceManager", "Android context cannot be null.", null);
                            return;
                        }
                        if (i5 == 3 || i5 == 4 || i5 == 5) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
                                if (locationManager == null) {
                                    IsLocationEnabled = 0;
                                } else {
                                    IsLocationEnabled = locationManager.isLocationEnabled();
                                }
                            } else {
                                try {
                                    if (Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0) {
                                        IsLocationEnabled = 1;
                                    } else {
                                        IsLocationEnabled = 0;
                                    }
                                } catch (Settings.SettingNotFoundException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            ((M2.f) oVar).c(Integer.valueOf((int) IsLocationEnabled));
                            return;
                        }
                        if (i5 == 21) {
                            ((M2.f) oVar).c(Integer.valueOf(((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().isEnabled() ? 1 : 0));
                            return;
                        }
                        if (i5 != 8) {
                            if (i5 == 16) {
                                ((M2.f) oVar).c(1);
                                return;
                            } else {
                                ((M2.f) oVar).c(2);
                                return;
                            }
                        }
                        PackageManager packageManager = context.getPackageManager();
                        if (!packageManager.hasSystemFeature("android.hardware.telephony")) {
                            ((M2.f) oVar).c(2);
                            return;
                        }
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        if (telephonyManager == null || telephonyManager.getPhoneType() == 0) {
                            ((M2.f) oVar).c(2);
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.CALL");
                        intent.setData(Uri.parse("tel:123123"));
                        if ((Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(intent, 0)).isEmpty()) {
                            ((M2.f) oVar).c(2);
                            return;
                        } else if (telephonyManager.getSimState() != 5) {
                            ((M2.f) oVar).c(0);
                            return;
                        } else {
                            ((M2.f) oVar).c(1);
                            return;
                        }
                    case "shouldShowRequestPermissionRationale":
                        int i6 = Integer.parseInt(obj.toString());
                        Activity activity = cVar.f1297m;
                        if (activity == null) {
                            Log.d("permissions_handler", "Unable to detect current Activity.");
                            ((M2.f) oVar).b("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                            return;
                        }
                        ArrayList arrayListN = V.i.n(activity, i6);
                        if (arrayListN == null) {
                            Log.d("permissions_handler", "No android specific permissions needed for: " + i6);
                            ((M2.f) oVar).c(Boolean.FALSE);
                            return;
                        }
                        if (!arrayListN.isEmpty()) {
                            ((M2.f) oVar).c(Boolean.valueOf(k2.a.M(cVar.f1297m, (String) arrayListN.get(0))));
                            return;
                        }
                        Log.d("permissions_handler", "No permissions found in manifest for: " + i6 + " no need to show request rationale");
                        ((M2.f) oVar).c(Boolean.FALSE);
                        return;
                    case "checkPermissionStatus":
                        ((M2.f) oVar).c(Integer.valueOf(cVar.c(Integer.parseInt(obj.toString()))));
                        return;
                    case "openAppSettings":
                        if (context == null) {
                            Log.d("permissions_handler", "Context cannot be null.");
                            ((M2.f) oVar).b("PermissionHandler.AppSettingsManager", "Android context cannot be null.", null);
                            return;
                        }
                        try {
                            Intent intent2 = new Intent();
                            intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.addCategory("android.intent.category.DEFAULT");
                            intent2.setData(Uri.parse("package:" + context.getPackageName()));
                            intent2.addFlags(268435456);
                            intent2.addFlags(1073741824);
                            intent2.addFlags(8388608);
                            context.startActivity(intent2);
                            ((M2.f) oVar).c(Boolean.TRUE);
                            return;
                        } catch (Exception unused) {
                            ((M2.f) oVar).c(Boolean.FALSE);
                            return;
                        }
                    case "requestPermissions":
                        List<Integer> list = (List) obj;
                        M2.f fVar = (M2.f) oVar;
                        J1.f fVar2 = new J1.f(fVar, i4);
                        if (cVar.n > 0) {
                            fVar.b("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).", null);
                            return;
                        }
                        if (cVar.f1297m == null) {
                            Log.d("permissions_handler", "Unable to detect current Activity.");
                            fVar.b("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                            return;
                        }
                        cVar.f1296l = fVar2;
                        cVar.f1298o = new HashMap();
                        cVar.n = 0;
                        ArrayList arrayList = new ArrayList();
                        for (Integer num : list) {
                            if (cVar.c(num.intValue()) != 1) {
                                ArrayList arrayListN2 = V.i.n(cVar.f1297m, num.intValue());
                                if (arrayListN2 != null && !arrayListN2.isEmpty()) {
                                    int i7 = Build.VERSION.SDK_INT;
                                    if (num.intValue() == 16) {
                                        cVar.e(209, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                                    } else if (i7 >= 30 && num.intValue() == 22) {
                                        cVar.e(210, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                                    } else if (num.intValue() == 23) {
                                        cVar.e(211, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                                    } else if (i7 >= 26 && num.intValue() == 24) {
                                        cVar.e(212, "android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                                    } else if (num.intValue() == 27) {
                                        cVar.e(213, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                                    } else if (i7 >= 31 && num.intValue() == 34) {
                                        cVar.e(214, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                                    } else if (num.intValue() != 37 && num.intValue() != 0) {
                                        arrayList.addAll(arrayListN2);
                                        cVar.n = arrayListN2.size() + cVar.n;
                                    } else if (cVar.d()) {
                                        arrayList.add("android.permission.WRITE_CALENDAR");
                                        arrayList.add("android.permission.READ_CALENDAR");
                                        cVar.n += 2;
                                    } else {
                                        cVar.f1298o.put(num, 0);
                                    }
                                } else if (!cVar.f1298o.containsKey(num)) {
                                    cVar.f1298o.put(num, 0);
                                    if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                                        cVar.f1298o.put(num, 0);
                                    } else {
                                        cVar.f1298o.put(num, 2);
                                    }
                                }
                            } else if (!cVar.f1298o.containsKey(num)) {
                                cVar.f1298o.put(num, 1);
                            }
                        }
                        if (arrayList.size() > 0) {
                            k2.a.E(cVar.f1297m, (String[]) arrayList.toArray(new String[0]), 24);
                        }
                        J1.f fVar3 = cVar.f1296l;
                        if (fVar3 == null || cVar.n != 0) {
                            return;
                        }
                        fVar3.f652b.c(cVar.f1298o);
                        return;
                    default:
                        ((M2.f) oVar).a();
                        return;
                }
            default:
                Q2.d dVar = (Q2.d) this.f2006m;
                Q2.b bVar = (Q2.b) this.f2005l;
                i.e(mVar, "call");
                Object obj2 = mVar.f5977b;
                String str2 = mVar.f5976a;
                i.d(str2, Request.JsonKeys.METHOD);
                boolean zEndsWith = str2.endsWith("WithResult");
                switch (str2.hashCode()) {
                    case -1811378728:
                        break;
                    case -1594861118:
                        break;
                    case -1212337029:
                        break;
                    case -743768819:
                        if (str2.equals("shareUri")) {
                            if (!(obj2 instanceof Map)) {
                                throw new IllegalArgumentException("Map arguments expected");
                            }
                            Object objA = mVar.a("uri");
                            i.c(objA, "null cannot be cast to non-null type kotlin.String");
                            bVar.h((String) objA, null, false);
                            if (zEndsWith) {
                                return;
                            }
                            ((M2.f) oVar).c(null);
                            return;
                        }
                        ((M2.f) oVar).a();
                        return;
                    case 109400031:
                        break;
                    default:
                        ((M2.f) oVar).a();
                        return;
                }
                break;
        }
    }

    public String p() {
        Object next;
        InetAddress address;
        String hostAddress;
        LinkProperties linkProperties;
        if (Build.VERSION.SDK_INT >= 31) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2006m;
            List<LinkAddress> linkAddresses = (connectivityManager == null || (linkProperties = connectivityManager.getLinkProperties(connectivityManager.getActiveNetwork())) == null) ? null : linkProperties.getLinkAddresses();
            if (linkAddresses != null) {
                Iterator<T> it = linkAddresses.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    hostAddress = ((LinkAddress) next).getAddress().getHostAddress();
                } while (!(hostAddress != null ? T3.o.S(hostAddress, '.') : false));
                LinkAddress linkAddress = (LinkAddress) next;
                if (linkAddress != null && (address = linkAddress.getAddress()) != null) {
                    return address.getHostAddress();
                }
            }
        } else {
            WifiInfo connectionInfo = ((WifiManager) this.f2005l).getConnectionInfo();
            i.d(connectionInfo, "getConnectionInfo(...)");
            int ipAddress = connectionInfo.getIpAddress();
            if (ipAddress != 0) {
                return i(ipAddress);
            }
        }
        return null;
    }

    public boolean q(CharSequence charSequence, int i4, int i5, O.o oVar) {
        if (oVar.f1328c == 0) {
            O.g gVar = (O.g) this.f2006m;
            P.a aVarB = oVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarB.d).getShort(iA + aVarB.f322a);
            }
            O.d dVar = (O.d) gVar;
            dVar.getClass();
            ThreadLocal threadLocal = O.d.f1308b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i4 < i5) {
                sb.append(charSequence.charAt(i4));
                i4++;
            }
            oVar.f1328c = dVar.f1309a.hasGlyph(sb.toString()) ? 2 : 1;
        }
        return oVar.f1328c == 2;
    }

    public void r(I2.c cVar, J3.a aVar) {
        if (!cVar.f618k) {
            aVar.invoke();
            return;
        }
        AudioDeviceInfo audioDeviceInfo = cVar.f613e;
        if (audioDeviceInfo != null && audioDeviceInfo.getType() != 7) {
            x();
            aVar.invoke();
            return;
        }
        if (((E2.b) this.f2005l) != null) {
            aVar.invoke();
            return;
        }
        E2.b bVar = new E2.b((Context) this.f2006m);
        this.f2005l = bVar;
        C1.l lVar = new C1.l(1, aVar);
        J3.a aVar2 = (J3.a) lVar.f215l;
        bVar.f346a.registerReceiver(bVar, bVar.f347b);
        bVar.g = true;
        bVar.d = lVar;
        E2.a aVar3 = new E2.a(0, bVar);
        bVar.f350f = aVar3;
        AudioManager audioManager = bVar.f348c;
        audioManager.registerAudioDeviceCallback(aVar3, null);
        AudioDeviceInfo[] devices = audioManager.getDevices(1);
        i.d(devices, "getDevices(...)");
        List listQ = p100x3.f.q(devices);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) obj;
            if (audioDeviceInfo2.isSource() && audioDeviceInfo2.getType() != 18 && audioDeviceInfo2.getType() != 25 && audioDeviceInfo2.getType() != 28) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = bVar.f349e;
        hashSet.addAll(arrayList);
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                if (((AudioDeviceInfo) it.next()).getType() == 7) {
                    if (!audioManager.isBluetoothScoAvailableOffCall()) {
                        break;
                    }
                    if (audioManager.isBluetoothScoAvailableOffCall()) {
                        if (Build.VERSION.SDK_INT < 31) {
                            if (audioManager.isBluetoothScoOn()) {
                                return;
                            }
                            audioManager.startBluetoothSco();
                            return;
                        }
                        for (AudioDeviceInfo audioDeviceInfo3 : audioManager.getAvailableCommunicationDevices()) {
                            if (audioDeviceInfo3.getType() == 7) {
                                audioManager.setCommunicationDevice(audioDeviceInfo3);
                                bVar.f351h = true;
                                aVar2.invoke();
                                return;
                            }
                        }
                        bVar.f351h = true;
                        aVar2.invoke();
                        return;
                    }
                    return;
                }
            }
        }
        aVar2.invoke();
    }

    @Override // h3.h
    public void s(Object obj, h3.g gVar) {
        this.f2005l = gVar;
    }

    public void t(B.i iVar) {
        A.d dVar = (A.d) this.f2006m;
        u1.n nVar = (u1.n) this.f2005l;
        int i4 = iVar.f92b;
        if (i4 != 0) {
            dVar.execute(new B.b(nVar, i4));
        } else {
            dVar.execute(new B.a(0, nVar, iVar.f91a));
        }
    }

    public MotionEvent u(z zVar) {
        long j4 = zVar.f2677a;
        LongSparseArray longSparseArray = (LongSparseArray) this.f2005l;
        PriorityQueue priorityQueue = (PriorityQueue) this.f2006m;
        while (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() < j4) {
            longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j4) {
            priorityQueue.poll();
        }
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j4);
        longSparseArray.remove(j4);
        return motionEvent;
    }

    public void v(WifiConfiguration wifiConfiguration) {
        WifiManager wifiManager = (WifiManager) this.f2005l;
        try {
            ((Boolean) wifiManager.getClass().getMethod("setWifiApConfiguration", WifiConfiguration.class).invoke(wifiManager, wifiConfiguration)).getClass();
        } catch (Exception e5) {
            Log.e(d.class.toString(), "", e5);
        }
    }

    public void w(boolean z4) {
        Context context = (Context) this.f2006m;
        if (z4 || !Settings.System.canWrite(context)) {
            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    public void x() {
        E2.b bVar = (E2.b) this.f2005l;
        if (bVar != null) {
            AudioManager audioManager = bVar.f348c;
            if (Build.VERSION.SDK_INT >= 31) {
                audioManager.clearCommunicationDevice();
            } else if (audioManager.isBluetoothScoOn()) {
                audioManager.stopBluetoothSco();
            }
            E2.a aVar = bVar.f350f;
            if (aVar != null) {
                audioManager.unregisterAudioDeviceCallback(aVar);
                bVar.f350f = null;
            }
            bVar.d = null;
            bVar.f351h = false;
            if (bVar.g) {
                bVar.f346a.unregisterReceiver(bVar);
                bVar.g = false;
            }
        }
        this.f2005l = null;
    }

    public void y(L1.b bVar, boolean z4) {
        PendingIntent activity;
        L1.a aVar = bVar.d;
        String str = aVar.f909b;
        String str2 = aVar.f910c;
        Context context = (Context) this.f2006m;
        int identifier = context.getResources().getIdentifier(str, str2, context.getPackageName());
        if (identifier == 0) {
            Context context2 = (Context) this.f2006m;
            context2.getResources().getIdentifier("ic_launcher.png", "mipmap", context2.getPackageName());
        }
        p076s.c cVar = (p076s.c) this.f2005l;
        String str3 = bVar.f911a;
        cVar.getClass();
        cVar.f8379e = p076s.c.b(str3);
        cVar.f8388p.icon = identifier;
        cVar.f8380f = p076s.c.b(bVar.f912b);
        Context context3 = (Context) this.f2006m;
        Intent launchIntentForPackage = context3.getPackageManager().getLaunchIntentForPackage(context3.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setPackage(null);
            launchIntentForPackage.setFlags(270532608);
            activity = PendingIntent.getActivity(context3, 0, launchIntentForPackage, 201326592);
        } else {
            activity = null;
        }
        cVar.g = activity;
        cVar.c(2, bVar.g);
        this.f2005l = cVar;
        Integer num = bVar.f916h;
        if (num != null) {
            cVar.f8386m = num.intValue();
            this.f2005l = cVar;
        }
        if (z4) {
            Context context4 = (Context) this.f2006m;
            p076s.j jVar = new p076s.j(context4);
            Notification notificationA = ((p076s.c) this.f2005l).a();
            Bundle bundle = notificationA.extras;
            if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
                jVar.f8406a.notify(null, 75415, notificationA);
                return;
            }
            p076s.f fVar = new p076s.f(context4.getPackageName(), 75415, notificationA);
            synchronized (p076s.j.f8404e) {
                try {
                    if (p076s.j.f8405f == null) {
                        p076s.j.f8405f = new p076s.i(context4.getApplicationContext());
                    }
                    p076s.j.f8405f.f8400l.obtainMessage(0, fVar).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            jVar.f8406a.cancel(null, 75415);
        }
    }

    public void z(boolean z4, boolean z5) {
        Context context = (Context) this.f2006m;
        if (z4 && ((WifiManager.WifiLock) this.f2005l) == null) {
            if (context.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                AbstractC0126a.s("WifiLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                return;
            }
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                AbstractC0126a.s("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f2005l = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        WifiManager.WifiLock wifiLock = (WifiManager.WifiLock) this.f2005l;
        if (wifiLock == null) {
            return;
        }
        if (z4 && z5) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public /* synthetic */ d(int i4, boolean z4) {
        this.f2004k = i4;
    }

    public /* synthetic */ d(Context context, int i4, boolean z4) {
        this.f2004k = i4;
        this.f2006m = context;
    }

    public d(String str, p000a.a aVar, L1.g gVar) {
        this.f2004k = 28;
        this.f2006m = str;
        this.f2005l = aVar;
    }

    public d(Q2.b bVar, Q2.d dVar) {
        this.f2004k = 13;
        i.e(dVar, "manager");
        this.f2005l = bVar;
        this.f2006m = dVar;
    }

    public d(Context context, p008b2.g gVar, N1.c cVar, L1.g gVar2) {
        this.f2004k = 8;
        this.f2006m = context;
        this.f2005l = cVar;
    }

    public d(p030g3.b bVar) {
        this.f2004k = 15;
        this.f2006m = new t();
        this.f2005l = bVar;
    }

    public d(int i4) {
        this.f2004k = i4;
        switch (i4) {
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f2006m = new Handler(Looper.getMainLooper());
                break;
            case 16:
                this.f2005l = new LongSparseArray();
                this.f2006m = new PriorityQueue();
                break;
            case 23:
                this.f2005l = new HashMap();
                break;
            case 26:
                this.f2005l = new HashMap();
                this.f2006m = C0167b.f4153b;
                break;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f2005l = byteArrayOutputStream;
                this.f2006m = new DataOutputStream(byteArrayOutputStream);
                break;
        }
    }

    public d(Context context, L1.b bVar) {
        this.f2004k = 7;
        this.f2006m = context;
        p076s.c cVar = new p076s.c(context, "geolocator_channel_01");
        cVar.f8381h = 1;
        this.f2005l = cVar;
        y(bVar, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context, int i4) {
        this(context, new e(1));
        this.f2004k = i4;
        switch (i4) {
            case 3:
                i.e(context, "context");
                this.f2006m = context;
                break;
            case 22:
                break;
            case 29:
                this.f2006m = context == null ? null : context.getApplicationContext();
                break;
            default:
                this.f2006m = context;
                this.f2005l = (WifiManager) context.getSystemService("wifi");
                break;
        }
    }

    public d(d4.a aVar, D d, F0.e eVar) {
        this.f2004k = 25;
        i.e(aVar, "store");
        i.e(eVar, "defaultCreationExtras");
        this.f2005l = d;
        this.f2006m = eVar;
    }

    public d(Context context, e eVar) {
        this.f2004k = 22;
        this.f2006m = context.getApplicationContext();
        this.f2005l = eVar;
    }

    public d(B2.b bVar, L1.g gVar, O.d dVar) {
        this.f2004k = 9;
        this.f2005l = bVar;
        this.f2006m = dVar;
    }

    public d(MediaCodec.CryptoInfo cryptoInfo) {
        this.f2004k = 24;
        this.f2005l = cryptoInfo;
        this.f2006m = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public d(AbstractC0253m abstractC0253m) {
        this.f2004k = 11;
        this.f2005l = abstractC0253m;
        Q.i iVar = new Q.i(abstractC0253m);
        this.f2006m = iVar;
        abstractC0253m.addTextChangedListener(iVar);
        if (Q.a.f1378b == null) {
            synchronized (Q.a.f1377a) {
                try {
                    if (Q.a.f1378b == null) {
                        Q.a aVar = new Q.a();
                        try {
                            Q.a.f1379c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, Q.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        Q.a.f1378b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        abstractC0253m.setEditableFactory(Q.a.f1378b);
    }
}
