package p006b0;

import p072r0.A;
import p086u0.p;
import p087u2.m;

/* JADX INFO: renamed from: b0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0176k implements m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4252l;

    public /* synthetic */ C0176k(int i4, Object obj) {
        this.f4251k = i4;
        this.f4252l = obj;
    }

    @Override // p087u2.m
    public final Object get() {
        switch (this.f4251k) {
            case 0:
                return (p) this.f4252l;
            case 1:
                return (A) this.f4252l;
            default:
                try {
                    return (A) ((Class) this.f4252l).getConstructor(null).newInstance(null);
                } catch (Exception e5) {
                    throw new IllegalStateException(e5);
                }
        }
    }
}
