package L1;

import E.r;
import L2.AbstractC0061l;
import L2.i0;
import U.C0091p;
import X.G;
import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.mindcloudgo.go.OdinCaptureService;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import v0.p;

/* JADX INFO: loaded from: classes.dex */
public class g implements r, W0.j, p, p043k0.j, p044k1.a, p047l1.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static g f931k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static g f932l;

    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, java.util.Map] */
    public static final String d(String str) {
        Object obj = OdinCaptureService.f4682o;
        if (T3.o.i0(str, "后台采集服务已停止")) {
            return "serviceStopped";
        }
        if (str.equals("无法读取剩余空间，正在重试")) {
            return "storageRetry";
        }
        if (str.equals("存储空间不足，即将自动结束扫描")) {
            return "lowStorage";
        }
        if (str.equals("因空间不足已结束扫描，已保存")) {
            return "lowStorageSaved";
        }
        i0 i0Var = i0.f1096a;
        if (!K3.i.a(i0.f1101h, "incomplete")) {
            String str2 = i0.f1101h;
            if (!OdinCaptureService.f4682o.containsKey(str2)) {
                str2 = null;
            }
            return str2 == null ? "idle" : str2;
        }
        Object obj2 = i0.f().get("errorCode");
        if (K3.i.a(obj2, -190)) {
            return "openFailed";
        }
        if (K3.i.a(obj2, -191)) {
            return "streamStartFailed";
        }
        if (K3.i.a(obj2, -192)) {
            return "streamStalled";
        }
        return K3.i.a(obj2, -193) ? "detached" : "incomplete";
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.Map] */
    public static void e(Context context, Map map) {
        K3.i.e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("odin_notifications", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (OdinCaptureService.f4682o.containsKey(entry.getKey()) && !T3.o.a0((CharSequence) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        editorEdit.putString("labels", new JSONObject(linkedHashMap).toString()).apply();
        g(context);
        OdinCaptureService odinCaptureService = OdinCaptureService.f4683p;
        if (odinCaptureService != null) {
            String str = odinCaptureService.f4686l;
            odinCaptureService.f4686l = str;
            ((NotificationManager) odinCaptureService.getSystemService(NotificationManager.class)).notify(1002, o(odinCaptureService, str, true));
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        K3.i.d(activeNotifications, "getActiveNotifications(...)");
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            if (statusBarNotification.getId() == 1003) {
                String string = sharedPreferences.getString("resultKey", "idle");
                notificationManager.notify(1003, o(context, string != null ? string : "idle", false));
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    public static void g(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            A2.a.k();
            notificationManager.createNotificationChannel(AbstractC0061l.d(n(context).optString("title", (String) p100x3.r.m("title", OdinCaptureService.f4682o))));
        }
    }

    public static MediaCodec i(p011c0.e eVar) throws IOException {
        String str = ((p043k0.n) eVar.f4417a).f7163a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return mediaCodecCreateByCodecName;
    }

    public static JSONObject n(Context context) {
        Object objE;
        String str = "{}";
        try {
            String string = context.getSharedPreferences("odin_notifications", 0).getString("labels", "{}");
            if (string != null) {
                str = string;
            }
            objE = new JSONObject(str);
        } catch (Throwable th) {
            objE = p095w1.g.e(th);
        }
        Throwable thA = p097w3.e.a(objE);
        if (thA != null) {
            Log.w("OdinCapture", "Invalid notification translations", thA);
            objE = new JSONObject();
        }
        return (JSONObject) objE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    public static Notification o(Context context, String str, boolean z4) {
        JSONObject jSONObjectN = n(context);
        ?? r4 = OdinCaptureService.f4682o;
        String str2 = (String) r4.get(str);
        if (str2 == null) {
            str2 = (String) p100x3.r.m("idle", r4);
        }
        String strOptString = jSONObjectN.optString(str, str2);
        p076s.c cVar = new p076s.c(context, "odin_capture");
        cVar.f8388p.icon = R.drawable.ic_menu_camera;
        cVar.f8379e = p076s.c.b(jSONObjectN.optString("title", (String) p100x3.r.m("title", r4)));
        cVar.f8380f = p076s.c.b(strOptString);
        p053n0.n nVar = new p053n0.n();
        nVar.f7455l = p076s.c.b(strOptString);
        cVar.d(nVar);
        cVar.c(2, z4);
        cVar.c(16, !z4);
        cVar.g = PendingIntent.getActivity(context, 0, context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), 201326592);
        Notification notificationA = cVar.a();
        K3.i.d(notificationA, "build(...)");
        return notificationA;
    }

    public static void p(String str) {
        K3.i.e(str, "text");
        OdinCaptureService odinCaptureService = OdinCaptureService.f4683p;
        if (odinCaptureService != null) {
            Object obj = OdinCaptureService.f4682o;
            String strD = d(str);
            odinCaptureService.f4686l = strD;
            ((NotificationManager) odinCaptureService.getSystemService(NotificationManager.class)).notify(1002, o(odinCaptureService, strD, true));
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // p043k0.j
    public p043k0.k a(p011c0.e eVar) throws Throwable {
        MediaCodec mediaCodecI = null;
        try {
            mediaCodecI = i(eVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) eVar.d;
            mediaCodecI.configure((MediaFormat) eVar.f4418b, surface, (MediaCrypto) eVar.f4420e, (surface == null && ((p043k0.n) eVar.f4417a).f7168h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodecI.start();
            Trace.endSection();
            return new p017d2.j(mediaCodecI, (C1.i) eVar.f4421f);
        } catch (IOException e5) {
            e = e5;
            if (mediaCodecI != null) {
                mediaCodecI.release();
            }
            throw e;
        } catch (RuntimeException e6) {
            e = e6;
            if (mediaCodecI != null) {
                mediaCodecI.release();
            }
            throw e;
        }
    }

    @Override // W0.j
    public boolean b(C0091p c0091p) {
        String str = c0091p.n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // W0.j
    public int c(C0091p c0091p) {
        String str = c0091p.n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException(A2.j.k("Unsupported MIME type: ", str));
    }

    @Override // p044k1.a
    public CharSequence h(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        if (TextUtils.isEmpty(null)) {
            return listPreference.f3851k.getString(com.mindcloudgo.go.R.string.not_set);
        }
        return null;
    }

    public boolean j(CharSequence charSequence) {
        return false;
    }

    @Override // p047l1.c
    public void k() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p047l1.c
    public void l(int i4, Object obj) {
        String str;
        switch (i4) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i4 == 6 || i4 == 7 || i4 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // W0.j
    public W0.l m(C0091p c0091p) {
        String str = c0091p.n;
        List list = c0091p.f2268q;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new Y0.h(list);
                case "application/pgs":
                    return new B2.b(8);
                case "application/x-mp4-vtt":
                    return new p025f1.a(0);
                case "text/vtt":
                    return new p025f1.j();
                case "application/x-quicktime-tx3g":
                    return new p016d1.a(list);
                case "text/x-ssa":
                    return new p002a1.a(list);
                case "application/vobsub":
                    return new B2.b(list);
                case "application/x-subrip":
                    return new p007b1.a();
                case "application/ttml+xml":
                    return new p012c1.e();
            }
        }
        throw new IllegalArgumentException(A2.j.k("Unsupported MIME type: ", str));
    }

    @Override // v0.p
    public Object q(Uri uri, Z.j jVar) {
        return Long.valueOf(G.P(new BufferedReader(new InputStreamReader(jVar)).readLine()));
    }

    public void f(AccessibilityNodeInfo accessibilityNodeInfo, io.flutter.view.n nVar) {
    }

    @Override // E.r
    public void onScrollLimit(int i4, int i5, int i6, boolean z4) {
    }

    @Override // E.r
    public void onScrollProgress(int i4, int i5, int i6, int i7) {
    }
}
