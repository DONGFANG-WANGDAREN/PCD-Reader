package p057o;

import A2.j;
import K3.i;
import java.util.Arrays;
import p062p.a;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ boolean f7665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ long[] f7666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object[] f7667m;
    public /* synthetic */ int n;

    public g() {
        int i4;
        int i5 = 4;
        while (true) {
            i4 = 80;
            if (i5 >= 32) {
                break;
            }
            int i6 = (1 << i5) - 12;
            if (80 <= i6) {
                i4 = i6;
                break;
            }
            i5++;
        }
        int i7 = i4 / 8;
        this.f7666l = new long[i7];
        this.f7667m = new Object[i7];
    }

    public final void a(long j4, Object obj) {
        Object obj2 = h.f7668a;
        int iB = a.b(this.f7666l, this.n, j4);
        if (iB >= 0) {
            this.f7667m[iB] = obj;
            return;
        }
        int i4 = ~iB;
        int i5 = this.n;
        if (i4 < i5) {
            Object[] objArr = this.f7667m;
            if (objArr[i4] == obj2) {
                this.f7666l[i4] = j4;
                objArr[i4] = obj;
                return;
            }
        }
        if (this.f7665k) {
            long[] jArr = this.f7666l;
            if (i5 >= jArr.length) {
                Object[] objArr2 = this.f7667m;
                int i6 = 0;
                for (int i7 = 0; i7 < i5; i7++) {
                    Object obj3 = objArr2[i7];
                    if (obj3 != obj2) {
                        if (i7 != i6) {
                            jArr[i6] = jArr[i7];
                            objArr2[i6] = obj3;
                            objArr2[i7] = null;
                        }
                        i6++;
                    }
                }
                this.f7665k = false;
                this.n = i6;
                i4 = ~a.b(this.f7666l, i6, j4);
            }
        }
        int i8 = this.n;
        if (i8 >= this.f7666l.length) {
            int i9 = (i8 + 1) * 8;
            for (int i10 = 4; i10 < 32; i10++) {
                int i11 = (1 << i10) - 12;
                if (i9 <= i11) {
                    i9 = i11;
                    break;
                }
            }
            int i12 = i9 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f7666l, i12);
            i.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f7666l = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7667m, i12);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f7667m = objArrCopyOf;
        }
        int i13 = this.n - i4;
        if (i13 != 0) {
            long[] jArr2 = this.f7666l;
            int i14 = i4 + 1;
            i.e(jArr2, "<this>");
            System.arraycopy(jArr2, i4, jArr2, i14, i13);
            Object[] objArr3 = this.f7667m;
            f.s(i14, i4, this.n, objArr3, objArr3);
        }
        this.f7666l[i4] = j4;
        this.f7667m[i4] = obj;
        this.n++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        i.c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        g gVar = (g) objClone;
        gVar.f7666l = (long[]) this.f7666l.clone();
        gVar.f7667m = (Object[]) this.f7667m.clone();
        return gVar;
    }

    public final String toString() {
        int i4;
        int i5;
        if (this.f7665k) {
            int i6 = this.n;
            long[] jArr = this.f7666l;
            Object[] objArr = this.f7667m;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj = objArr[i8];
                if (obj != h.f7668a) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f7665k = false;
            this.n = i7;
        }
        if (this.n <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.n * 28);
        sb.append('{');
        int i9 = this.n;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            if (i10 < 0 || i10 >= (i4 = this.n)) {
                throw new IllegalArgumentException(j.i(i10, "Expected index to be within 0..size()-1, but was ").toString());
            }
            if (this.f7665k) {
                long[] jArr2 = this.f7666l;
                Object[] objArr2 = this.f7667m;
                int i11 = 0;
                for (int i12 = 0; i12 < i4; i12++) {
                    Object obj2 = objArr2[i12];
                    if (obj2 != h.f7668a) {
                        if (i12 != i11) {
                            jArr2[i11] = jArr2[i12];
                            objArr2[i11] = obj2;
                            objArr2[i12] = null;
                        }
                        i11++;
                    }
                }
                this.f7665k = false;
                this.n = i11;
            }
            sb.append(this.f7666l[i10]);
            sb.append('=');
            if (i10 < 0 || i10 >= (i5 = this.n)) {
                throw new IllegalArgumentException(j.i(i10, "Expected index to be within 0..size()-1, but was ").toString());
            }
            if (this.f7665k) {
                long[] jArr3 = this.f7666l;
                Object[] objArr3 = this.f7667m;
                int i13 = 0;
                for (int i14 = 0; i14 < i5; i14++) {
                    Object obj3 = objArr3[i14];
                    if (obj3 != h.f7668a) {
                        if (i14 != i13) {
                            jArr3[i13] = jArr3[i14];
                            objArr3[i13] = obj3;
                            objArr3[i14] = null;
                        }
                        i13++;
                    }
                }
                this.f7665k = false;
                this.n = i13;
            }
            Object obj4 = this.f7667m[i10];
            if (obj4 != sb) {
                sb.append(obj4);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
