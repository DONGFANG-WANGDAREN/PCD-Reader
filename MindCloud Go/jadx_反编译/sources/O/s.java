package O;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f1345b;

    public s(int i4) {
        this.f1344a = new SparseArray(i4);
    }

    public final void a(o oVar, int i4, int i5) {
        int iA = oVar.a(i4);
        SparseArray sparseArray = this.f1344a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(iA);
        if (sVar == null) {
            sVar = new s(1);
            sparseArray.put(oVar.a(i4), sVar);
        }
        if (i5 > i4) {
            sVar.a(oVar, i4 + 1, i5);
        } else {
            sVar.f1345b = oVar;
        }
    }
}
