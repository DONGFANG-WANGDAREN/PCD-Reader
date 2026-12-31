package X;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f2744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f2745m;
    public final /* synthetic */ boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f2746o;

    public /* synthetic */ I(Object obj, AtomicBoolean atomicBoolean, boolean z4, boolean z5, int i4) {
        this.f2743k = i4;
        this.f2746o = obj;
        this.f2744l = atomicBoolean;
        this.f2745m = z4;
        this.n = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2743k) {
            case 0:
                R1.c cVar = (R1.c) this.f2746o;
                cVar.getClass();
                this.f2744l.set(false);
                T2.d.c((T2.d) cVar.d, this.f2745m, this.n);
                break;
            default:
                R1.c cVar2 = (R1.c) this.f2746o;
                cVar2.getClass();
                this.f2744l.set(false);
                ((T2.d) cVar2.d).z(this.f2745m, this.n);
                break;
        }
    }
}
