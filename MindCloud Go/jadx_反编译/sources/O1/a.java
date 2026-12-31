package O1;

import M.j;
import M2.f;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import h3.r;
import h3.s;
import io.sentry.SentryLockReason;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.vendor.Base64;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p018d3.b;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public class a implements n, b, p022e3.a, s, r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f1361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Activity f1362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p f1363m;
    public f n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f1364o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f1365p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1366q = false;

    @Override // h3.r
    public final boolean a(int i4, int i5, Intent intent) {
        if (i4 != 18) {
            return false;
        }
        f();
        return false;
    }

    @Override // h3.s
    public final boolean b(int i4, String[] strArr, int[] iArr) {
        if (i4 != 33432) {
            return false;
        }
        for (String str : strArr) {
            if (!c(str)) {
                e(-3, "Permission denied: ".concat(str));
                return false;
            }
        }
        f();
        return true;
    }

    public final boolean c(String str) {
        return k2.a.h(this.f1362l, str) == 0;
    }

    public final boolean d() {
        if (this.f1364o == null) {
            e(-4, "the file path cannot be null");
            return false;
        }
        if (new File(this.f1364o).exists()) {
            return true;
        }
        e(-2, "the " + this.f1364o + " file does not exists");
        return false;
    }

    public final void e(int i4, String str) {
        if (this.n == null || this.f1366q) {
            return;
        }
        HashMap map = new HashMap();
        map.put("type", Integer.valueOf(i4));
        map.put("message", str);
        f fVar = this.n;
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (JSONException e5) {
            e5.printStackTrace();
        }
        fVar.c(jSONObject.toString());
        this.f1366q = true;
    }

    public final void f() {
        int i4;
        String str;
        if (d()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            if ("application/vnd.android.package-archive".equals(this.f1365p)) {
                intent.setFlags(268435456);
            } else {
                intent.setFlags(536870912);
            }
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(1);
            intent.setDataAndType(p081t.b.d(this.f1361k, p066q.a.c(this.f1361k.getPackageName(), ".fileProvider.com.crazecoder.openfile"), new File(this.f1364o)), this.f1365p);
            try {
                this.f1362l.startActivity(intent);
                i4 = 0;
                str = "done";
            } catch (ActivityNotFoundException unused) {
                i4 = -1;
                str = "No APP found to open this file。";
            } catch (Exception unused2) {
                i4 = -4;
                str = "File opened incorrectly。";
            }
            e(i4, str);
        }
    }

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        W0 w4 = (W0) bVar;
        this.f1362l = (Activity) w4.f7003k;
        w4.b(this);
        w4.a(this);
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        this.f1361k = aVar.f5010a;
        p pVar = new p(aVar.f5011b, "open_file");
        this.f1363m = pVar;
        pVar.b(this);
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        p pVar = this.f1363m;
        if (pVar != null) {
            pVar.b(null);
            this.f1363m = null;
        }
        this.f1362l = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        p pVar = this.f1363m;
        if (pVar != null) {
            pVar.b(null);
            this.f1363m = null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h3.n
    public final void onMethodCall(m mVar, o oVar) {
        boolean zHas;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f1366q = false;
        if (!mVar.f5976a.equals("open_file")) {
            ((f) oVar).a();
            this.f1366q = true;
            return;
        }
        this.n = (f) oVar;
        this.f1364o = (String) mVar.a("file_path");
        Object obj = mVar.f5977b;
        if (obj == null) {
            zHas = false;
        } else if (obj instanceof Map) {
            zHas = ((Map) obj).containsKey("type");
        } else {
            if (!(obj instanceof JSONObject)) {
                throw new ClassCastException();
            }
            zHas = ((JSONObject) obj).has("type");
        }
        if (!zHas || mVar.a("type") == null) {
            String[] strArrSplit = this.f1364o.split("\\.");
            String lowerCase = strArrSplit[strArrSplit.length - 1].toLowerCase();
            lowerCase.getClass();
            byte b5 = -1;
            switch (lowerCase.hashCode()) {
                case -1137141488:
                    if (lowerCase.equals("torrent")) {
                        b5 = 0;
                    }
                    break;
                case 99:
                    if (lowerCase.equals("c")) {
                        b5 = 1;
                    }
                    break;
                case 104:
                    if (lowerCase.equals("h")) {
                        b5 = 2;
                    }
                    break;
                case 122:
                    if (lowerCase.equals("z")) {
                        b5 = 3;
                    }
                    break;
                case 3315:
                    if (lowerCase.equals("gz")) {
                        b5 = 4;
                    }
                    break;
                case 3401:
                    if (lowerCase.equals("js")) {
                        b5 = 5;
                    }
                    break;
                case 3633:
                    if (lowerCase.equals("rc")) {
                        b5 = 6;
                    }
                    break;
                case 3669:
                    if (lowerCase.equals("sh")) {
                        b5 = 7;
                    }
                    break;
                case 52316:
                    if (lowerCase.equals("3gp")) {
                        b5 = 8;
                    }
                    break;
                case 96796:
                    if (lowerCase.equals("apk")) {
                        b5 = 9;
                    }
                    break;
                case 96884:
                    if (lowerCase.equals("asf")) {
                        b5 = 10;
                    }
                    break;
                case 96980:
                    if (lowerCase.equals("avi")) {
                        b5 = 11;
                    }
                    break;
                case 97543:
                    if (lowerCase.equals("bin")) {
                        b5 = 12;
                    }
                    break;
                case 97669:
                    if (lowerCase.equals("bmp")) {
                        b5 = 13;
                    }
                    break;
                case 98723:
                    if (lowerCase.equals("cpp")) {
                        b5 = 14;
                    }
                    break;
                case 98822:
                    if (lowerCase.equals("csv")) {
                        b5 = 15;
                    }
                    break;
                case 99640:
                    if (lowerCase.equals("doc")) {
                        b5 = 16;
                    }
                    break;
                case 100882:
                    if (lowerCase.equals("exe")) {
                        b5 = 17;
                    }
                    break;
                case 102340:
                    if (lowerCase.equals("gif")) {
                        b5 = 18;
                    }
                    break;
                case 102575:
                    if (lowerCase.equals("gpx")) {
                        b5 = 19;
                    }
                    break;
                case 103649:
                    if (lowerCase.equals("htm")) {
                        b5 = 20;
                    }
                    break;
                case 104987:
                    if (lowerCase.equals("jar")) {
                        b5 = 21;
                    }
                    break;
                case 105441:
                    if (lowerCase.equals("jpg")) {
                        b5 = 22;
                    }
                    break;
                case 106314:
                    if (lowerCase.equals("kml")) {
                        b5 = 23;
                    }
                    break;
                case 106447:
                    if (lowerCase.equals("m3u")) {
                        b5 = 24;
                    }
                    break;
                case 106458:
                    if (lowerCase.equals("m4a")) {
                        b5 = 25;
                    }
                    break;
                case 106459:
                    if (lowerCase.equals("m4b")) {
                        b5 = 26;
                    }
                    break;
                case 106473:
                    if (lowerCase.equals("m4p")) {
                        b5 = 27;
                    }
                    break;
                case 106478:
                    if (lowerCase.equals("m4u")) {
                        b5 = 28;
                    }
                    break;
                case 106479:
                    if (lowerCase.equals("m4v")) {
                        b5 = 29;
                    }
                    break;
                case 107332:
                    if (lowerCase.equals("log")) {
                        b5 = 30;
                    }
                    break;
                case 108271:
                    if (lowerCase.equals("mp2")) {
                        b5 = 31;
                    }
                    break;
                case 108272:
                    if (lowerCase.equals("mp3")) {
                        b5 = 32;
                    }
                    break;
                case 108273:
                    if (lowerCase.equals(RRWebVideoEvent.REPLAY_CONTAINER)) {
                        b5 = 33;
                    }
                    break;
                case 108308:
                    if (lowerCase.equals("mov")) {
                        b5 = 34;
                    }
                    break;
                case 108320:
                    if (lowerCase.equals("mpc")) {
                        b5 = 35;
                    }
                    break;
                case 108322:
                    if (lowerCase.equals("mpe")) {
                        b5 = 36;
                    }
                    break;
                case 108324:
                    if (lowerCase.equals("mpg")) {
                        b5 = 37;
                    }
                    break;
                case 108417:
                    if (lowerCase.equals("msg")) {
                        b5 = 38;
                    }
                    break;
                case 109967:
                    if (lowerCase.equals("ogg")) {
                        b5 = 39;
                    }
                    break;
                case 110834:
                    if (lowerCase.equals("pdf")) {
                        b5 = 40;
                    }
                    break;
                case 111145:
                    if (lowerCase.equals("png")) {
                        b5 = 41;
                    }
                    break;
                case 111219:
                    if (lowerCase.equals("pps")) {
                        b5 = 42;
                    }
                    break;
                case 111220:
                    if (lowerCase.equals("ppt")) {
                        b5 = 43;
                    }
                    break;
                case 113252:
                    if (lowerCase.equals("rtf")) {
                        b5 = 44;
                    }
                    break;
                case 114597:
                    if (lowerCase.equals("tar")) {
                        b5 = 45;
                    }
                    break;
                case 114791:
                    if (lowerCase.equals("tgz")) {
                        b5 = 46;
                    }
                    break;
                case 115312:
                    if (lowerCase.equals("txt")) {
                        b5 = 47;
                    }
                    break;
                case 117484:
                    if (lowerCase.equals("wav")) {
                        b5 = 48;
                    }
                    break;
                case 117835:
                    if (lowerCase.equals("wma")) {
                        b5 = 49;
                    }
                    break;
                case 117856:
                    if (lowerCase.equals("wmv")) {
                        b5 = 50;
                    }
                    break;
                case 117946:
                    if (lowerCase.equals("wps")) {
                        b5 = 51;
                    }
                    break;
                case 118783:
                    if (lowerCase.equals("xls")) {
                        b5 = 52;
                    }
                    break;
                case 118807:
                    if (lowerCase.equals("xml")) {
                        b5 = 53;
                    }
                    break;
                case 120609:
                    if (lowerCase.equals("zip")) {
                        b5 = 54;
                    }
                    break;
                case 3059492:
                    if (lowerCase.equals("conf")) {
                        b5 = 55;
                    }
                    break;
                case 3088960:
                    if (lowerCase.equals("docx")) {
                        b5 = 56;
                    }
                    break;
                case 3183070:
                    if (lowerCase.equals("gtar")) {
                        b5 = 57;
                    }
                    break;
                case 3213227:
                    if (lowerCase.equals("html")) {
                        b5 = 58;
                    }
                    break;
                case 3254818:
                    if (lowerCase.equals("java")) {
                        b5 = 59;
                    }
                    break;
                case 3268712:
                    if (lowerCase.equals("jpeg")) {
                        b5 = 60;
                    }
                    break;
                case 3358085:
                    if (lowerCase.equals("mpeg")) {
                        b5 = 61;
                    }
                    break;
                case 3358096:
                    if (lowerCase.equals("mpg4")) {
                        b5 = 62;
                    }
                    break;
                case 3358141:
                    if (lowerCase.equals("mpga")) {
                        b5 = 63;
                    }
                    break;
                case 3447940:
                    if (lowerCase.equals("pptx")) {
                        b5 = 64;
                    }
                    break;
                case 3449699:
                    if (lowerCase.equals("prop")) {
                        b5 = 65;
                    }
                    break;
                case 3504679:
                    if (lowerCase.equals("rmvb")) {
                        b5 = 66;
                    }
                    break;
                case 3682393:
                    if (lowerCase.equals("xlsx")) {
                        b5 = 67;
                    }
                    break;
                case 94742904:
                    if (lowerCase.equals("class")) {
                        b5 = 68;
                    }
                    break;
            }
            String str = "audio/x-mpeg";
            switch (b5) {
                case 0:
                    str = "application/x-bittorrent";
                    break;
                case 1:
                case 2:
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                case 14:
                case 30:
                case 47:
                case 53:
                case 55:
                case 59:
                case 65:
                    str = "text/plain";
                    break;
                case 3:
                    str = "application/x-compress";
                    break;
                case 4:
                    str = "application/x-gzip";
                    break;
                case j.STRING_FIELD_NUMBER /* 5 */:
                    str = "application/x-javascript";
                    break;
                case 8:
                    str = "video/3gpp";
                    break;
                case 9:
                    str = "application/vnd.android.package-archive";
                    break;
                case 10:
                    str = "video/x-ms-asf";
                    break;
                case 11:
                    str = "video/x-msvideo";
                    break;
                case 12:
                case 17:
                case 68:
                    str = "application/octet-stream";
                    break;
                case 13:
                    str = "image/bmp";
                    break;
                case SentryLockReason.ANY /* 15 */:
                case 52:
                    str = "application/vnd.ms-excel";
                    break;
                case 16:
                    str = "application/msword";
                    break;
                case 18:
                    str = "image/gif";
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    str = "application/gpx+xml";
                    break;
                case 20:
                case 58:
                    str = "text/html";
                    break;
                case 21:
                    str = "application/java-archive";
                    break;
                case 22:
                case 60:
                    str = "image/jpeg";
                    break;
                case 23:
                    str = "application/vnd.google-earth.kml+xml";
                    break;
                case 24:
                    str = "audio/x-mpegurl";
                    break;
                case 25:
                case 26:
                case 27:
                    str = "audio/mp4a-latm";
                    break;
                case 28:
                    str = "video/vnd.mpegurl";
                    break;
                case 29:
                    str = "video/x-m4v";
                    break;
                case 31:
                case 32:
                    break;
                case 33:
                case 62:
                    str = "video/mp4";
                    break;
                case 34:
                    str = "video/quicktime";
                    break;
                case 35:
                    str = "application/vnd.mpohun.certificate";
                    break;
                case 36:
                case 37:
                case 61:
                    str = "video/mpeg";
                    break;
                case 38:
                    str = "application/vnd.ms-outlook";
                    break;
                case 39:
                    str = "audio/ogg";
                    break;
                case 40:
                    str = "application/pdf";
                    break;
                case 41:
                    str = "image/png";
                    break;
                case 42:
                case 43:
                    str = "application/vnd.ms-powerpoint";
                    break;
                case 44:
                    str = "application/rtf";
                    break;
                case 45:
                    str = "application/x-tar";
                    break;
                case 46:
                    str = "application/x-compressed";
                    break;
                case 48:
                    str = "audio/x-wav";
                    break;
                case 49:
                    str = "audio/x-ms-wma";
                    break;
                case 50:
                    str = "audio/x-ms-wmv";
                    break;
                case 51:
                    str = "application/vnd.ms-works";
                    break;
                case 54:
                    str = "application/x-zip-compressed";
                    break;
                case 56:
                    str = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
                    break;
                case 57:
                    str = "application/x-gtar";
                    break;
                case 63:
                    str = "audio/mpeg";
                    break;
                case 64:
                    str = "application/vnd.openxmlformats-officedocument.presentationml.presentation";
                    break;
                case 66:
                    str = "audio/x-pn-realaudio";
                    break;
                case 67:
                    str = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                    break;
                default:
                    str = "*/*";
                    break;
            }
            this.f1365p = str;
        } else {
            this.f1365p = (String) mVar.a("type");
        }
        try {
            String canonicalPath = new File(this.f1361k.getApplicationInfo().dataDir).getCanonicalPath();
            String canonicalPath2 = new File(this.f1364o).getCanonicalPath();
            z4 = (canonicalPath2.startsWith(canonicalPath) || canonicalPath2.startsWith(this.f1361k.getExternalFilesDir(null).getCanonicalPath())) ? false : true;
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        if (!z4) {
            f();
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (!d()) {
                return;
            }
            String[] strArr = {"/DCIM/", "/Pictures/", "/Movies/", "/Alarms/", "/Audiobooks/", "/Music/", "/Notifications/", "/Podcasts/", "/Ringtones/", "/Download/"};
            int i4 = 0;
            while (true) {
                if (i4 >= 10) {
                    z5 = false;
                } else if (this.f1364o.contains(strArr[i4])) {
                    z5 = true;
                } else {
                    i4++;
                }
            }
            if (!z5 && !Environment.isExternalStorageManager()) {
                e(-3, "Permission denied: android.Manifest.permission.MANAGE_EXTERNAL_STORAGE");
                return;
            }
        }
        int i5 = Build.VERSION.SDK_INT;
        if ((i5 < 33 && c("android.permission.READ_EXTERNAL_STORAGE")) || ((i5 >= 33 && this.f1365p.startsWith("image") && c("android.permission.READ_MEDIA_IMAGES")) || ((i5 >= 33 && this.f1365p.startsWith(RRWebVideoEvent.EVENT_TAG) && c("android.permission.READ_MEDIA_VIDEO")) || ((i5 >= 33 && this.f1365p.startsWith("audio") && c("android.permission.READ_MEDIA_AUDIO")) || (i5 >= 33 && !this.f1365p.startsWith("image") && !this.f1365p.startsWith(RRWebVideoEvent.EVENT_TAG) && !this.f1365p.startsWith("audio")))))) {
            z6 = true;
        }
        if (z6) {
            f();
            return;
        }
        if (i5 < 33) {
            k2.a.E(this.f1362l, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 33432);
            return;
        }
        if (this.f1365p.startsWith("image")) {
            k2.a.E(this.f1362l, new String[]{"android.permission.READ_MEDIA_IMAGES"}, 33432);
        } else if (this.f1365p.startsWith(RRWebVideoEvent.EVENT_TAG)) {
            k2.a.E(this.f1362l, new String[]{"android.permission.READ_MEDIA_VIDEO"}, 33432);
        } else if (this.f1365p.startsWith("audio")) {
            k2.a.E(this.f1362l, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 33432);
        }
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        onAttachedToActivity(bVar);
    }
}
