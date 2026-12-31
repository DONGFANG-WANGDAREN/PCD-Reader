package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3803k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f3804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f3805m;

    public e(DefaultLifecycleObserver defaultLifecycleObserver, o oVar) {
        K3.i.e(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f3804l = defaultLifecycleObserver;
        this.f3805m = oVar;
    }

    @Override // androidx.lifecycle.o
    public final void a(q qVar, j jVar) {
        switch (this.f3803k) {
            case 0:
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) this.f3804l;
                switch (AbstractC0165d.f3802a[jVar.ordinal()]) {
                    case 1:
                        defaultLifecycleObserver.onCreate(qVar);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(qVar);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(qVar);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(qVar);
                        break;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        defaultLifecycleObserver.onStop(qVar);
                        break;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        defaultLifecycleObserver.onDestroy(qVar);
                        break;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                o oVar = (o) this.f3805m;
                if (oVar != null) {
                    oVar.a(qVar, jVar);
                    return;
                }
                return;
            default:
                HashMap map = ((C0162a) this.f3805m).f3795a;
                List list = (List) map.get(jVar);
                Object obj = this.f3804l;
                C0162a.a(list, qVar, jVar, obj);
                C0162a.a((List) map.get(j.ON_ANY), qVar, jVar, obj);
                return;
        }
    }

    public e(p pVar) {
        this.f3804l = pVar;
        C0164c c0164c = C0164c.f3799c;
        Class<?> cls = pVar.getClass();
        C0162a c0162a = (C0162a) c0164c.f3800a.get(cls);
        this.f3805m = c0162a == null ? c0164c.a(cls, null) : c0162a;
    }
}
