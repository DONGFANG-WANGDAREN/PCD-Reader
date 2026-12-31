package W0;

import X.AbstractC0126a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p091v2.C0377q;
import p091v2.G;
import p091v2.I;
import p091v2.Y;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0377q f2565m = new C0377q(new A0.a(14), Y.f8935l);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final I f2566k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long[] f2567l;

    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    public b(a0 a0Var) {
        int i4 = a0Var.n;
        long j4 = -9223372036854775807L;
        int i5 = 0;
        if (i4 == 1) {
            G gListIterator = a0Var.listIterator(0);
            Object next = gListIterator.next();
            if (gListIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i5 < 4 && gListIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(gListIterator.next());
                    i5++;
                }
                if (gListIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            a aVar = (a) next;
            long j5 = aVar.f2563b;
            I i6 = aVar.f2562a;
            long j6 = aVar.f2564c;
            long j7 = j5 == -9223372036854775807L ? 0L : j5;
            if (j6 == -9223372036854775807L) {
                this.f2566k = I.n(i6);
                this.f2567l = new long[]{j7};
                return;
            } else {
                G g = I.f8912l;
                this.f2566k = I.o(i6, a0.f8942o);
                this.f2567l = new long[]{j7, j6 + j7};
                return;
            }
        }
        long[] jArr = new long[i4 * 2];
        this.f2567l = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        a0 a0VarP = I.p(f2565m, a0Var);
        int i7 = 0;
        while (i5 < a0VarP.n) {
            a aVar2 = (a) a0VarP.get(i5);
            long j8 = aVar2.f2563b;
            long j9 = aVar2.f2564c;
            I i8 = aVar2.f2562a;
            j8 = j8 == j4 ? 0L : j8;
            long j10 = j8 + j9;
            if (i7 != 0) {
                int i9 = i7 - 1;
                long j11 = this.f2567l[i9];
                if (j11 < j8) {
                    this.f2567l[i7] = j8;
                    arrayList.add(i8);
                    i7++;
                } else if (j11 == j8 && ((I) arrayList.get(i9)).isEmpty()) {
                    arrayList.set(i9, i8);
                } else {
                    AbstractC0126a.s("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f2567l[i9] = j8;
                    arrayList.set(i9, i8);
                }
            } else {
                this.f2567l[i7] = j8;
                arrayList.add(i8);
                i7++;
            }
            if (j9 != j4) {
                this.f2567l[i7] = j10;
                arrayList.add(a0.f8942o);
                i7++;
            }
            i5++;
            j4 = j4;
        }
        this.f2566k = I.j(arrayList);
    }

    @Override // W0.d
    public final int a(long j4) {
        int iB = X.G.b(this.f2567l, j4, false);
        if (iB < this.f2566k.size()) {
            return iB;
        }
        return -1;
    }

    @Override // W0.d
    public final long g(int i4) {
        p000a.a.i(i4 < this.f2566k.size());
        return this.f2567l[i4];
    }

    @Override // W0.d
    public final List r(long j4) {
        int iF = X.G.f(this.f2567l, j4, false);
        if (iF != -1) {
            return (I) this.f2566k.get(iF);
        }
        G g = I.f8912l;
        return a0.f8942o;
    }

    @Override // W0.d
    public final int x() {
        return this.f2566k.size();
    }
}
