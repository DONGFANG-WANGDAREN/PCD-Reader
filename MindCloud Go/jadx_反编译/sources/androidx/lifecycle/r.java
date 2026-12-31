package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f3813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f3814b;

    public final void a(q qVar, j jVar) {
        k kVarA = jVar.a();
        k kVar = this.f3813a;
        K3.i.e(kVar, "state1");
        if (kVarA.compareTo(kVar) < 0) {
            kVar = kVarA;
        }
        this.f3813a = kVar;
        this.f3814b.a(qVar, jVar);
        this.f3813a = kVarA;
    }
}
