package M2;

import C1.i;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import androidx.lifecycle.l;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public class g implements n, p018d3.b, p022e3.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f1232s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f1233t = false;
    public static boolean u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f1234v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f1235w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p022e3.b f1236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f1237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Application f1238m;
    public p018d3.a n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l f1239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f1240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Activity f1241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p f1242r;

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        this.f1236k = bVar;
        p018d3.a aVar = this.n;
        h3.f fVar = aVar.f5011b;
        Application application = (Application) aVar.f5010a;
        W0 w4 = (W0) bVar;
        Activity activity = (Activity) w4.f7003k;
        this.f1241q = activity;
        this.f1238m = application;
        this.f1237l = new c(activity);
        p pVar = new p(fVar, "miguelruivo.flutter.plugins.filepicker");
        this.f1242r = pVar;
        pVar.b(this);
        new i(fVar, "miguelruivo.flutter.plugins.filepickerevent").b0(new C1.l(8, this));
        this.f1240p = new d(activity);
        w4.a(this.f1237l);
        l lifecycle = ((HiddenLifecycleReference) w4.f7004l).getLifecycle();
        this.f1239o = lifecycle;
        lifecycle.a(this.f1240p);
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        this.n = aVar;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        ((W0) this.f1236k).m(this.f1237l);
        this.f1236k = null;
        d dVar = this.f1240p;
        if (dVar != null) {
            this.f1239o.b(dVar);
            this.f1238m.unregisterActivityLifecycleCallbacks(this.f1240p);
        }
        this.f1239o = null;
        this.f1237l.f1222s = null;
        this.f1237l = null;
        this.f1242r.b(null);
        this.f1242r = null;
        this.f1238m = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        this.n = null;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:159:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:162:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:163:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:166:0x0343  */
    /* JADX WARN: Code duplicated, block: B:169:0x034f  */
    /* JADX WARN: Code duplicated, block: B:172:0x035e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0364  */
    @Override // h3.n
    public final void onMethodCall(m mVar, o oVar) {
        String str;
        String[] strArrZ;
        c cVar;
        String str2;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        Activity activity;
        Intent intent;
        String str3;
        String[] strArr;
        String str4;
        boolean z7;
        if (this.f1241q == null) {
            ((f) oVar).b("no_activity", "file picker plugin requires a foreground activity", null);
            return;
        }
        f fVar = new f((f) oVar);
        Object obj = mVar.f5977b;
        String str5 = mVar.f5976a;
        HashMap map = (HashMap) obj;
        if (str5 != null && str5.equals("clear")) {
            try {
                d4.a.K(new File(this.f1241q.getApplicationContext().getCacheDir() + "/file_picker/"));
                z7 = true;
            } catch (Exception e5) {
                Log.e("FilePickerUtils", "There was an error while clearing cached files: " + e5.toString());
                z7 = false;
            }
            fVar.c(Boolean.valueOf(z7));
            return;
        }
        if (str5 != null && str5.equals("save")) {
            String str6 = (String) map.get("fileName");
            String str7 = (String) map.get("fileType");
            str7.getClass();
            switch (str7) {
                case "custom":
                case "any":
                    str4 = "*/*";
                    break;
                case "dir":
                    str4 = "dir";
                    break;
                case "audio":
                    str4 = "audio/*";
                    break;
                case "image":
                    str4 = "image/*";
                    break;
                case "media":
                    str4 = "image/*,video/*";
                    break;
                case "video":
                    str4 = "video/*";
                    break;
                default:
                    str4 = null;
                    break;
            }
            String str8 = (String) map.get("initialDirectory");
            String[] strArrZ2 = d4.a.z((ArrayList) map.get("allowedExtensions"));
            byte[] bArr = (byte[]) map.get("bytes");
            c cVar2 = this.f1237l;
            Activity activity2 = cVar2.f1215k;
            if (cVar2.f1216l != null) {
                fVar.b("already_active", "File picker is already active", null);
                return;
            }
            cVar2.f1216l = fVar;
            Intent intent2 = new Intent("android.intent.action.CREATE_DOCUMENT");
            intent2.addCategory("android.intent.category.OPENABLE");
            if (str6 != null && !str6.isEmpty()) {
                intent2.putExtra("android.intent.extra.TITLE", str6);
            }
            cVar2.f1223t = bArr;
            if (str4 == null || "dir".equals(str4) || str4.split(",").length != 1) {
                intent2.setType("*/*");
            } else {
                intent2.setType(str4);
            }
            if (str8 != null && !str8.isEmpty() && Build.VERSION.SDK_INT >= 26) {
                intent2.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str8));
            }
            if (strArrZ2 != null && strArrZ2.length > 0) {
                intent2.putExtra("android.intent.extra.MIME_TYPES", strArrZ2);
            }
            if (intent2.resolveActivity(activity2.getPackageManager()) != null) {
                activity2.startActivityForResult(intent2, c.f1214v);
                return;
            } else {
                Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
                cVar2.c("invalid_format_type", "Can't handle the provided file type.");
                return;
            }
        }
        String str9 = ",";
        str5.getClass();
        switch (str5) {
            case "custom":
            case "any":
                str = "*/*";
                break;
            case "dir":
                str = "dir";
                break;
            case "audio":
                str = "audio/*";
                break;
            case "image":
                str = "image/*";
                break;
            case "media":
                str = "image/*,video/*";
                break;
            case "video":
                str = "video/*";
                break;
            default:
                str = null;
                break;
        }
        f1232s = str;
        if (str != null) {
            if (str != "dir") {
                f1233t = ((Boolean) map.get("allowMultipleSelection")).booleanValue();
                u = ((Boolean) map.get("withData")).booleanValue();
                f1235w = ((Boolean) map.get("allowCompression")).booleanValue();
                f1234v = ((Integer) map.get("compressionQuality")).intValue();
                strArrZ = d4.a.z((ArrayList) map.get("allowedExtensions"));
            }
            if (!str5.equals("custom") && (strArrZ == null || strArrZ.length == 0)) {
                fVar.b("FilePicker", "Unsupported filter. Make sure that you are only using the extension without the dot, (ie., jpg instead of .jpg). This could also have happened because you are using an unsupported file extension.  If the problem persists, you may want to consider using FileType.any instead.", null);
                return;
            }
            cVar = this.f1237l;
            str2 = f1232s;
            z4 = f1233t;
            z5 = u;
            z6 = f1235w;
            i4 = f1234v;
            if (cVar.f1216l != null) {
                fVar.b("already_active", "File picker is already active", null);
                return;
            }
            cVar.f1216l = fVar;
            cVar.f1218o = str2;
            cVar.f1217m = z4;
            cVar.n = z5;
            cVar.f1221r = strArrZ;
            cVar.f1220q = i4;
            cVar.f1219p = z6;
            activity = cVar.f1215k;
            if (str2 == null) {
                return;
            }
            if (str2.equals("dir")) {
                intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            } else {
                if (cVar.f1218o.equals("image/*")) {
                    intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                } else {
                    intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                }
                Uri uri = Uri.parse(Environment.getExternalStorageDirectory().getPath() + File.separator);
                StringBuilder sb = new StringBuilder("Selected type ");
                sb.append(cVar.f1218o);
                Log.d("FilePickerDelegate", sb.toString());
                intent.setDataAndType(uri, cVar.f1218o);
                intent.setType(cVar.f1218o);
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f1217m);
                intent.putExtra("multi-pick", cVar.f1217m);
                str3 = str9;
                if (cVar.f1218o.contains(str3)) {
                    cVar.f1221r = cVar.f1218o.split(str3);
                }
                strArr = cVar.f1221r;
                if (strArr != null) {
                    intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
                }
            }
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                activity.startActivityForResult(intent, c.u);
            } else {
                Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
                cVar.c("invalid_format_type", "Can't handle the provided file type.");
            }
        }
        fVar.a();
        strArrZ = null;
        if (!str5.equals("custom")) {
        }
        cVar = this.f1237l;
        str2 = f1232s;
        z4 = f1233t;
        z5 = u;
        z6 = f1235w;
        i4 = f1234v;
        if (cVar.f1216l != null) {
            fVar.b("already_active", "File picker is already active", null);
            return;
        }
        cVar.f1216l = fVar;
        cVar.f1218o = str2;
        cVar.f1217m = z4;
        cVar.n = z5;
        cVar.f1221r = strArrZ;
        cVar.f1220q = i4;
        cVar.f1219p = z6;
        activity = cVar.f1215k;
        if (str2 == null) {
            return;
        }
        if (str2.equals("dir")) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        } else {
            if (cVar.f1218o.equals("image/*")) {
                intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            } else {
                intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
            }
            Uri uri2 = Uri.parse(Environment.getExternalStorageDirectory().getPath() + File.separator);
            StringBuilder sb2 = new StringBuilder("Selected type ");
            sb2.append(cVar.f1218o);
            Log.d("FilePickerDelegate", sb2.toString());
            intent.setDataAndType(uri2, cVar.f1218o);
            intent.setType(cVar.f1218o);
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.f1217m);
            intent.putExtra("multi-pick", cVar.f1217m);
            str3 = str9;
            if (cVar.f1218o.contains(str3)) {
                cVar.f1221r = cVar.f1218o.split(str3);
            }
            strArr = cVar.f1221r;
            if (strArr != null) {
                intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
            }
        }
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivityForResult(intent, c.u);
        } else {
            Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
            cVar.c("invalid_format_type", "Can't handle the provided file type.");
        }
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        onAttachedToActivity(bVar);
    }
}
