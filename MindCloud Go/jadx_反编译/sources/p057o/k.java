package p057o;

import K3.i;
import java.util.Arrays;
import p062p.a;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ int[] f7678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object[] f7679l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ int f7680m;

    public final void a(int i4, Object obj) {
        int i5 = this.f7680m;
        if (i5 == 0 || i4 > this.f7678k[i5 - 1]) {
            if (i5 >= this.f7678k.length) {
                int i6 = (i5 + 1) * 4;
                for (int i7 = 4; i7 < 32; i7++) {
                    int i8 = (1 << i7) - 12;
                    if (i6 <= i8) {
                        i6 = i8;
                        break;
                    }
                }
                int i9 = i6 / 4;
                int[] iArrCopyOf = Arrays.copyOf(this.f7678k, i9);
                i.d(iArrCopyOf, "copyOf(this, newSize)");
                this.f7678k = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.f7679l, i9);
                i.d(objArrCopyOf, "copyOf(this, newSize)");
                this.f7679l = objArrCopyOf;
            }
            this.f7678k[i5] = i4;
            this.f7679l[i5] = obj;
            this.f7680m = i5 + 1;
            return;
        }
        int iA = a.a(this.f7680m, i4, this.f7678k);
        if (iA >= 0) {
            this.f7679l[iA] = obj;
            return;
        }
        int i10 = ~iA;
        int i11 = this.f7680m;
        if (i10 < i11) {
            Object[] objArr = this.f7679l;
            if (objArr[i10] == h.f7669b) {
                this.f7678k[i10] = i4;
                objArr[i10] = obj;
                return;
            }
        }
        if (i11 >= this.f7678k.length) {
            int i12 = (i11 + 1) * 4;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 4;
            int[] iArrCopyOf2 = Arrays.copyOf(this.f7678k, i15);
            i.d(iArrCopyOf2, "copyOf(this, newSize)");
            this.f7678k = iArrCopyOf2;
            Object[] objArrCopyOf2 = Arrays.copyOf(this.f7679l, i15);
            i.d(objArrCopyOf2, "copyOf(this, newSize)");
            this.f7679l = objArrCopyOf2;
        }
        int i16 = this.f7680m;
        if (i16 - i10 != 0) {
            int[] iArr = this.f7678k;
            int i17 = i10 + 1;
            f.r(i17, i10, i16, iArr, iArr);
            Object[] objArr2 = this.f7679l;
            f.s(i17, i10, this.f7680m, objArr2, objArr2);
        }
        this.f7678k[i10] = i4;
        this.f7679l[i10] = obj;
        this.f7680m++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        i.c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        k kVar = (k) objClone;
        kVar.f7678k = (int[]) this.f7678k.clone();
        kVar.f7679l = (Object[]) this.f7679l.clone();
        return kVar;
    }

    public final String toString() {
        int i4 = this.f7680m;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i4 * 28);
        sb.append('{');
        int i5 = this.f7680m;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(this.f7678k[i6]);
            sb.append('=');
            Object obj = this.f7679l[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "buffer.toString()");
        return string;
    }
}
