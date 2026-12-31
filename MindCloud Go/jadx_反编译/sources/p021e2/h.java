package p021e2;

import p008b2.a;

/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC0205b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h f5184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f5185c = new i(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5186a;

    public /* synthetic */ h(Object obj) {
        this.f5186a = obj;
    }

    public static synchronized h b() {
        try {
            if (f5184b == null) {
                f5184b = new h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5184b;
    }

    @Override // p021e2.InterfaceC0205b
    public void a(a aVar) {
        p079s2.a aVar2 = (p079s2.a) this.f5186a;
        if (aVar.f4329l == 0) {
            aVar2.c(null, aVar2.f4593G);
            return;
        }
        h hVar = aVar2.y;
        if (hVar != null) {
            ((p013c2.h) hVar.f5186a).a(aVar);
        }
    }
}
