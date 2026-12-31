package p086u0;

import U.Y;
import X.G;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;
import p072r0.k0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends Y {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final j f8589F = new j(new i());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f8590A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f8591B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f8592C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final SparseArray f8593D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final SparseBooleanArray f8594E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f8595w;
    public final boolean x;
    public final boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f8596z;

    static {
        A2.j.m(1000, 1001, 1002, 1003, 1004);
        A2.j.m(1005, 1006, 1007, 1008, 1009);
        A2.j.m(1010, 1011, 1012, 1013, 1014);
        G.G(1015);
        G.G(1016);
        G.G(1017);
        G.G(1018);
    }

    public j(i iVar) {
        super(iVar);
        this.f8595w = iVar.f8587w;
        this.x = iVar.x;
        this.y = iVar.y;
        this.f8596z = iVar.f8588z;
        this.f8590A = iVar.f8582A;
        this.f8591B = iVar.f8583B;
        this.f8592C = iVar.f8584C;
        this.f8593D = iVar.f8585D;
        this.f8594E = iVar.f8586E;
    }

    @Override // U.Y
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (super.equals(jVar) && this.f8595w == jVar.f8595w && this.x == jVar.x && this.y == jVar.y && this.f8596z == jVar.f8596z && this.f8590A == jVar.f8590A && this.f8591B == jVar.f8591B && this.f8592C == jVar.f8592C) {
                SparseBooleanArray sparseBooleanArray = jVar.f8594E;
                SparseBooleanArray sparseBooleanArray2 = this.f8594E;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i4 = 0; i4 < size; i4++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i4)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = jVar.f8593D;
                    SparseArray sparseArray2 = this.f8593D;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i5 = 0; i5 < size2; i5++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i5));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i5);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        k0 k0Var = (k0) entry.getKey();
                                        if (!map2.containsKey(k0Var) || !Objects.equals(entry.getValue(), map2.get(k0Var))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // U.Y
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f8595w ? 1 : 0)) * 961) + (this.x ? 1 : 0)) * 961) + (this.y ? 1 : 0)) * 28629151) + (this.f8596z ? 1 : 0)) * 31) + (this.f8590A ? 1 : 0)) * 31) + (this.f8591B ? 1 : 0)) * 961) + (this.f8592C ? 1 : 0)) * 31;
    }
}
