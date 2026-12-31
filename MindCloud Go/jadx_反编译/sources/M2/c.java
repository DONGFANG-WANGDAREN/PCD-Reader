package M2;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.Looper;
import android.util.Log;
import h3.r;
import io.sentry.protocol.ViewHierarchyNode;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c implements r {
    public static final int u = (g.class.hashCode() + 43) & 65535;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f1214v = (g.class.hashCode() + 83) & 65535;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Activity f1215k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f1218o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String[] f1221r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h3.g f1222s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public byte[] f1223t;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1217m = false;
    public boolean n = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1219p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1220q = 20;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f1216l = null;

    public c(Activity activity) {
        this.f1215k = activity;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    @Override // h3.r
    public final boolean a(int i4, int i5, Intent intent) {
        if (i4 == f1214v) {
            if (i5 != -1) {
                if (i5 == 0) {
                    Log.i("FilePickerDelegate", "User cancelled the save request");
                    d(null);
                }
            } else if (intent != null) {
                b(true);
                Uri data = intent.getData();
                if (data != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
                    sb.append(File.separator);
                    Activity activity = this.f1215k;
                    sb.append(d4.a.v(activity, data));
                    String string = sb.toString();
                    try {
                        OutputStream outputStreamOpenOutputStream = activity.getContentResolver().openOutputStream(data);
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.write(this.f1223t);
                            outputStreamOpenOutputStream.flush();
                            outputStreamOpenOutputStream.close();
                        }
                        d(string);
                        return true;
                    } catch (IOException e5) {
                        Log.i("FilePickerDelegate", "Error while saving file", e5);
                        c("Error while saving file", e5.getMessage());
                    }
                }
                if (i5 == 0) {
                    Log.i("FilePickerDelegate", "User cancelled the save request");
                    d(null);
                }
            }
        } else if (this.f1218o != null) {
            int i6 = u;
            if (i4 == i6 && i5 == -1) {
                b(true);
                new Thread(new B.a(this, intent, 2, false)).start();
                return true;
            }
            if (i4 == i6 && i5 == 0) {
                Log.i("FilePickerDelegate", "User cancelled the picker request");
                d(null);
                return true;
            }
            if (i4 == i6) {
                c("unknown_activity", "Unknown activity error, please fill an issue.");
            }
        }
        return false;
    }

    public final void b(boolean z4) {
        if (this.f1222s == null || this.f1218o.equals("dir")) {
            return;
        }
        new b(this, Looper.getMainLooper(), z4).obtainMessage().sendToTarget();
    }

    public final void c(String str, String str2) {
        if (this.f1216l == null) {
            return;
        }
        b(false);
        this.f1216l.b(str, str2, null);
        this.f1216l = null;
    }

    public final void d(Serializable serializable) {
        b(false);
        if (this.f1216l != null) {
            if (serializable != null && !(serializable instanceof String)) {
                ArrayList arrayList = new ArrayList();
                for (a aVar : (ArrayList) serializable) {
                    aVar.getClass();
                    HashMap map = new HashMap();
                    map.put("path", aVar.f1208a);
                    map.put("name", aVar.f1209b);
                    map.put(RRWebVideoEvent.JsonKeys.SIZE, Long.valueOf(aVar.d));
                    map.put("bytes", aVar.f1211e);
                    map.put(ViewHierarchyNode.JsonKeys.IDENTIFIER, aVar.f1210c.toString());
                    arrayList.add(map);
                }
                serializable = arrayList;
            }
            this.f1216l.c(serializable);
            this.f1216l = null;
        }
    }
}
