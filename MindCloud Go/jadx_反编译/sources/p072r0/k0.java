package p072r0;

import U.U;
import X.AbstractC0126a;
import X.G;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public static final k0 d = new k0(new U[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f8261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8262c;

    static {
        G.G(0);
    }

    public k0(U... uArr) {
        a0 a0VarK = I.k(uArr);
        this.f8261b = a0VarK;
        this.f8260a = uArr.length;
        int i4 = 0;
        while (i4 < a0VarK.n) {
            int i5 = i4 + 1;
            for (int i6 = i5; i6 < a0VarK.n; i6++) {
                if (((U) a0VarK.get(i4)).equals(a0VarK.get(i6))) {
                    AbstractC0126a.f("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i4 = i5;
        }
    }

    public final U a(int i4) {
        return (U) this.f8261b.get(i4);
    }

    public final int b(U u) {
        int iIndexOf = this.f8261b.indexOf(u);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f8260a == k0Var.f8260a && this.f8261b.equals(k0Var.f8261b);
    }

    public final int hashCode() {
        if (this.f8262c == 0) {
            this.f8262c = this.f8261b.hashCode();
        }
        return this.f8262c;
    }

    public final String toString() {
        return this.f8261b.toString();
    }
}
