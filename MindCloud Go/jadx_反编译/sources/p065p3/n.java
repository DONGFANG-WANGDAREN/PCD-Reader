package p065p3;

import A3.a;
import N.e;
import X3.d;
import p097w3.h;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class n implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f7910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ e f7911m;

    public /* synthetic */ n(d dVar, e eVar, int i4) {
        this.f7909k = i4;
        this.f7910l = dVar;
        this.f7911m = eVar;
    }

    @Override // X3.d
    public final Object o(X3.e eVar, c cVar) {
        switch (this.f7909k) {
            case 0:
                Object objO = this.f7910l.o(new C0313m(eVar, this.f7911m, 0), cVar);
                return objO == a.f67k ? objO : h.f9088a;
            case 1:
                Object objO2 = this.f7910l.o(new C0313m(eVar, this.f7911m, 1), cVar);
                return objO2 == a.f67k ? objO2 : h.f9088a;
            case 2:
                Object objO3 = this.f7910l.o(new C0313m(eVar, this.f7911m, 2), cVar);
                return objO3 == a.f67k ? objO3 : h.f9088a;
            default:
                Object objO4 = this.f7910l.o(new C0313m(eVar, this.f7911m, 3), cVar);
                return objO4 == a.f67k ? objO4 : h.f9088a;
        }
    }
}
