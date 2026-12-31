package p091v2;

import V.i;
import java.util.Map;

/* JADX INFO: renamed from: v2.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0380u extends AbstractC0373m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f9001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0381v f9003m;

    public C0380u(C0381v c0381v, int i4) {
        this.f9003m = c0381v;
        Object obj = C0381v.f9004t;
        this.f9001k = c0381v.j()[i4];
        this.f9002l = i4;
    }

    public final void a() {
        int i4 = this.f9002l;
        Object obj = this.f9001k;
        C0381v c0381v = this.f9003m;
        if (i4 != -1 && i4 < c0381v.size()) {
            if (i.h(obj, c0381v.j()[this.f9002l])) {
                return;
            }
        }
        Object obj2 = C0381v.f9004t;
        this.f9002l = c0381v.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f9001k;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C0381v c0381v = this.f9003m;
        Map mapC = c0381v.c();
        if (mapC != null) {
            return mapC.get(this.f9001k);
        }
        a();
        int i4 = this.f9002l;
        if (i4 == -1) {
            return null;
        }
        return c0381v.k()[i4];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C0381v c0381v = this.f9003m;
        Map mapC = c0381v.c();
        Object obj2 = this.f9001k;
        if (mapC != null) {
            return mapC.put(obj2, obj);
        }
        a();
        int i4 = this.f9002l;
        if (i4 == -1) {
            c0381v.put(obj2, obj);
            return null;
        }
        Object obj3 = c0381v.k()[i4];
        c0381v.k()[this.f9002l] = obj;
        return obj3;
    }
}
