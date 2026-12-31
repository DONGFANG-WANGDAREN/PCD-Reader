package O;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f1310b;

    public e(f fVar) {
        this.f1310b = fVar;
    }

    @Override // d4.a
    public final void B(Throwable th) {
        ((j) this.f1310b.f1311a).d(th);
    }

    @Override // d4.a
    public final void C(B2.b bVar) {
        f fVar = this.f1310b;
        fVar.f1313c = bVar;
        fVar.f1312b = new T2.d((B2.b) fVar.f1313c, new L1.g(), ((j) fVar.f1311a).f1321h);
        j jVar = (j) fVar.f1311a;
        jVar.getClass();
        ArrayList arrayList = new ArrayList();
        jVar.f1316a.writeLock().lock();
        try {
            jVar.f1318c = 1;
            arrayList.addAll(jVar.f1317b);
            jVar.f1317b.clear();
            jVar.f1316a.writeLock().unlock();
            jVar.d.post(new I1.c(arrayList, jVar.f1318c, (Throwable) null));
        } catch (Throwable th) {
            jVar.f1316a.writeLock().unlock();
            throw th;
        }
    }
}
