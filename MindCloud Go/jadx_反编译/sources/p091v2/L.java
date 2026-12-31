package p091v2;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class L extends C {
    @Override // p091v2.C
    public final C a(Object obj) {
        obj.getClass();
        b(obj);
        return this;
    }

    public final M f() {
        int i4 = this.f8902b;
        if (i4 == 0) {
            int i5 = M.f8916m;
            return h0.f8967t;
        }
        if (i4 != 1) {
            M mI = M.i(i4, this.f8901a);
            this.f8902b = mI.size();
            this.f8903c = true;
            return mI;
        }
        Object obj = this.f8901a[0];
        Objects.requireNonNull(obj);
        int i6 = M.f8916m;
        return new n0(obj);
    }
}
