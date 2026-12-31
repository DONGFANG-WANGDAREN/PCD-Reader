package p056n3;

import O.m;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.l;
import h3.f;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import p018d3.b;
import p022e3.a;
import p042k.W0;
import p053n0.K;

/* JADX INFO: loaded from: classes.dex */
public class q implements b, a, i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p018d3.a f7636k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public W0 f7637l;

    public final b a() {
        Set<String> stringSet;
        W0 w4 = this.f7637l;
        o oVar = (w4 == null || ((Activity) w4.f7004l) == null) ? null : (o) w4.f7005m;
        if (oVar == null) {
            throw new d("no_activity", "image_picker plugin requires a foreground activity.");
        }
        m mVar = oVar.n;
        mVar.getClass();
        HashMap map = new HashMap();
        boolean z4 = false;
        SharedPreferences sharedPreferences = mVar.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0);
        boolean z5 = true;
        if (sharedPreferences.contains("flutter_image_picker_image_path") && (stringSet = sharedPreferences.getStringSet("flutter_image_picker_image_path", null)) != null) {
            map.put("pathList", new ArrayList(stringSet));
            z4 = true;
        }
        if (sharedPreferences.contains("flutter_image_picker_error_code")) {
            map.put("error", new a(sharedPreferences.getString("flutter_image_picker_error_code", ""), sharedPreferences.getString("flutter_image_picker_error_message", null)));
        } else {
            z5 = z4;
        }
        if (z5) {
            if (sharedPreferences.contains("flutter_image_picker_type")) {
                map.put("type", sharedPreferences.getString("flutter_image_picker_type", "").equals(RRWebVideoEvent.EVENT_TAG) ? c.VIDEO : c.IMAGE);
            }
            if (sharedPreferences.contains("flutter_image_picker_max_width")) {
                map.put("maxWidth", Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong("flutter_image_picker_max_width", 0L))));
            }
            if (sharedPreferences.contains("flutter_image_picker_max_height")) {
                map.put("maxHeight", Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong("flutter_image_picker_max_height", 0L))));
            }
            map.put("imageQuality", Integer.valueOf(sharedPreferences.getInt("flutter_image_picker_image_quality", 100)));
        }
        if (map.isEmpty()) {
            return 0;
        }
        c cVar = (c) map.get("type");
        ArrayList<String> arrayList = (ArrayList) map.get("pathList");
        if (cVar == null || arrayList == null) {
            mVar.c();
            return r2;
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            Double d = (Double) map.get("maxWidth");
            Double d5 = (Double) map.get("maxHeight");
            Integer num = (Integer) map.get("imageQuality");
            arrayList2.add(oVar.f7626m.d(str, d, d5, num == null ? 100 : num.intValue()));
        }
        mVar.c();
        return new b(cVar, (a) map.get("error"), arrayList2);
    }

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        p018d3.a aVar = this.f7636k;
        f fVar = aVar.f5011b;
        Application application = (Application) aVar.f5010a;
        W0 w4 = (W0) bVar;
        Activity activity = (Activity) w4.f7003k;
        W0 w5 = new W0();
        w5.f7003k = application;
        w5.f7004l = activity;
        w5.f7006o = bVar;
        w5.f7007p = fVar;
        w5.f7005m = new o(activity, new m(activity, new K()), new m((Context) activity, (byte) 0));
        i.d.getClass();
        h.a(fVar, this);
        w5.n = new p(this, activity);
        w4.a((o) w5.f7005m);
        w4.b((o) w5.f7005m);
        l lifecycle = ((HiddenLifecycleReference) w4.f7004l).getLifecycle();
        w5.f7008q = lifecycle;
        lifecycle.a((p) w5.n);
        this.f7637l = w5;
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        this.f7636k = aVar;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        W0 w4 = this.f7637l;
        if (w4 != null) {
            p022e3.b bVar = (p022e3.b) w4.f7006o;
            if (bVar != null) {
                ((W0) bVar).m((o) w4.f7005m);
                p022e3.b bVar2 = (p022e3.b) w4.f7006o;
                ((HashSet) ((W0) bVar2).f7005m).remove((o) w4.f7005m);
                w4.f7006o = null;
            }
            l lVar = (l) w4.f7008q;
            if (lVar != null) {
                lVar.b((p) w4.n);
                w4.f7008q = null;
            }
            f fVar = (f) w4.f7007p;
            i.d.getClass();
            h.a(fVar, null);
            Application application = (Application) w4.f7003k;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks((p) w4.n);
                w4.f7003k = null;
            }
            w4.f7004l = null;
            w4.n = null;
            w4.f7005m = null;
            this.f7637l = null;
        }
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        this.f7636k = null;
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        onAttachedToActivity(bVar);
    }
}
