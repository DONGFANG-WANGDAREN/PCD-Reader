package p045k3;

import M2.f;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import h3.o;
import h3.r;
import java.util.HashMap;
import p017d2.j;
import p018d3.b;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public class a implements b, p022e3.a, r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PackageManager f7268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p022e3.b f7269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f7270m;
    public final HashMap n = new HashMap();

    public a(j jVar) {
        this.f7268k = (PackageManager) jVar.f4965l;
        jVar.f4966m = this;
    }

    @Override // h3.r
    public final boolean a(int i4, int i5, Intent intent) {
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.n;
        if (!map.containsKey(numValueOf)) {
            return false;
        }
        ((o) map.remove(Integer.valueOf(i4))).c(i5 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
        return true;
    }

    public final void b(String str, String str2, boolean z4, f fVar) {
        if (this.f7269l == null) {
            fVar.b("error", "Plugin not bound to an Activity", null);
            return;
        }
        HashMap map = this.f7270m;
        if (map == null) {
            fVar.b("error", "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) map.get(str);
        if (resolveInfo == null) {
            fVar.b("error", "Text processing activity not found", null);
            return;
        }
        int iHashCode = fVar.hashCode();
        this.n.put(Integer.valueOf(iHashCode), fVar);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z4);
        ((Activity) ((W0) this.f7269l).f7003k).startActivityForResult(intent, iHashCode);
    }

    public final HashMap c() {
        HashMap map = this.f7270m;
        PackageManager packageManager = this.f7268k;
        if (map == null) {
            this.f7270m = new HashMap();
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
            for (ResolveInfo resolveInfo : Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(type, 0)) {
                this.f7270m.put(resolveInfo.activityInfo.name, resolveInfo);
            }
        }
        HashMap map2 = new HashMap();
        for (String str : this.f7270m.keySet()) {
            map2.put(str, ((ResolveInfo) this.f7270m.get(str)).loadLabel(packageManager).toString());
        }
        return map2;
    }

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        this.f7269l = bVar;
        ((W0) bVar).a(this);
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        ((W0) this.f7269l).m(this);
        this.f7269l = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        ((W0) this.f7269l).m(this);
        this.f7269l = null;
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        this.f7269l = bVar;
        ((W0) bVar).a(this);
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
    }
}
