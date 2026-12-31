package p013c2;

import C1.i;
import F2.e;
import T2.d;
import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.Set;
import p017d2.a;
import p017d2.b;
import p017d2.g;
import p017d2.t;
import p017d2.x;
import p017d2.y;
import p021e2.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f4528c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f4529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4530f;
    public final a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p017d2.d f4531h;

    public f(Context context, d dVar, b bVar, e eVar) {
        s.e(context, "Null context is not permitted.");
        s.e(dVar, "Api must not be null.");
        s.e(eVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        s.e(applicationContext, "The provided context did not have an application context.");
        this.f4526a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.f4527b = attributionTag;
        this.f4528c = dVar;
        this.d = bVar;
        this.f4529e = new b(dVar, bVar, attributionTag);
        p017d2.d dVarF = p017d2.d.f(applicationContext);
        this.f4531h = dVarF;
        this.f4530f = dVarF.f4957r.getAndIncrement();
        this.g = eVar.f4525a;
        p052m2.f fVar = dVarF.f4961w;
        fVar.sendMessage(fVar.obtainMessage(7, this));
    }

    public final i a() {
        i iVar = new i(10, false);
        Set set = Collections.EMPTY_SET;
        if (((p057o.f) iVar.f205l) == null) {
            iVar.f205l = new p057o.f(0);
        }
        ((p057o.f) iVar.f205l).addAll(set);
        Context context = this.f4526a;
        iVar.n = context.getClass().getName();
        iVar.f206m = context.getPackageName();
        return iVar;
    }

    public final p084t2.i b(g gVar, int i4) {
        s.e(gVar, "Listener key cannot be null.");
        p017d2.d dVar = this.f4531h;
        dVar.getClass();
        p084t2.d dVar2 = new p084t2.d();
        dVar.e(dVar2, i4, this);
        t tVar = new t(new x(gVar, dVar2), dVar.f4958s.get(), this);
        p052m2.f fVar = dVar.f4961w;
        fVar.sendMessage(fVar.obtainMessage(13, tVar));
        return dVar2.f8525a;
    }

    public final p084t2.i c(int i4, e eVar) {
        p084t2.d dVar = new p084t2.d();
        p017d2.d dVar2 = this.f4531h;
        dVar2.getClass();
        dVar2.e(dVar, eVar.f425c, this);
        t tVar = new t(new y(i4, eVar, dVar, this.g), dVar2.f4958s.get(), this);
        p052m2.f fVar = dVar2.f4961w;
        fVar.sendMessage(fVar.obtainMessage(4, tVar));
        return dVar.f8525a;
    }
}
