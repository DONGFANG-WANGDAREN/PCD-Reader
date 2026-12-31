package U;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E[] f2074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2075b;

    public F(E... eArr) {
        this(-9223372036854775807L, eArr);
    }

    public final F a(E... eArr) {
        if (eArr.length == 0) {
            return this;
        }
        String str = X.G.f2730a;
        E[] eArr2 = this.f2074a;
        Object[] objArrCopyOf = Arrays.copyOf(eArr2, eArr2.length + eArr.length);
        System.arraycopy(eArr, 0, objArrCopyOf, eArr2.length, eArr.length);
        return new F(this.f2075b, (E[]) objArrCopyOf);
    }

    public final F b(F f3) {
        return f3 == null ? this : a(f3.f2074a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && F.class == obj.getClass()) {
            F f3 = (F) obj;
            if (Arrays.equals(this.f2074a, f3.f2074a) && this.f2075b == f3.f2075b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return p092v3.d.g(this.f2075b) + (Arrays.hashCode(this.f2074a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.f2074a));
        long j4 = this.f2075b;
        if (j4 == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j4;
        }
        sb.append(str);
        return sb.toString();
    }

    public F(long j4, E... eArr) {
        this.f2075b = j4;
        this.f2074a = eArr;
    }

    public F(List list) {
        this((E[]) list.toArray(new E[0]));
    }
}
