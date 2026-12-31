package B;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h implements D.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f90b;

    public /* synthetic */ h(int i4, Object obj) {
        this.f89a = i4;
        this.f90b = obj;
    }

    @Override // D.a
    public final void accept(Object obj) {
        switch (this.f89a) {
            case 0:
                i iVar = (i) obj;
                if (iVar == null) {
                    iVar = new i(-3);
                }
                ((T2.d) this.f90b).t(iVar);
                return;
            default:
                i iVar2 = (i) obj;
                synchronized (j.f95c) {
                    try {
                        p057o.j jVar = j.d;
                        ArrayList arrayList = (ArrayList) jVar.get((String) this.f90b);
                        if (arrayList == null) {
                            return;
                        }
                        jVar.remove((String) this.f90b);
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ((D.a) arrayList.get(i4)).accept(iVar2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
