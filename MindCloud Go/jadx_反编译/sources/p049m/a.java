package p049m;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap f7315o = new HashMap();

    @Override // p049m.f
    public final c a(Object obj) {
        return (c) this.f7315o.get(obj);
    }

    @Override // p049m.f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f7315o.remove(obj);
        return objB;
    }
}
