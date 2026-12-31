package U;

import java.util.Arrays;

/* JADX INFO: renamed from: U.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0078c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0078c f2173c = new C0078c(new C0076a[0]);
    public static final C0076a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0076a[] f2175b;

    static {
        C0076a c0076a = new C0076a(-1, -1, new int[0], new A[0], new long[0], new String[0], new AbstractC0077b[0]);
        int[] iArr = c0076a.f2167e;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = c0076a.f2168f;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        A[] aArr = (A[]) Arrays.copyOf(c0076a.d, 0);
        String[] strArr = (String[]) Arrays.copyOf(c0076a.g, 0);
        AbstractC0077b[] abstractC0077bArr = c0076a.f2169h;
        d = new C0076a(0, c0076a.f2165b, iArrCopyOf, aArr, jArrCopyOf, strArr, (AbstractC0077b[]) Arrays.copyOf(abstractC0077bArr, Math.max(0, abstractC0077bArr.length)));
        X.G.G(1);
        X.G.G(2);
        X.G.G(3);
        X.G.G(4);
    }

    public C0078c(C0076a[] c0076aArr) {
        this.f2174a = c0076aArr.length;
        this.f2175b = c0076aArr;
    }

    public final C0076a a(int i4) {
        return i4 < 0 ? d : this.f2175b[i4];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0078c.class != obj.getClass()) {
            return false;
        }
        C0078c c0078c = (C0078c) obj;
        return this.f2174a == c0078c.f2174a && Arrays.equals(this.f2175b, c0078c.f2175b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2175b) + (((((this.f2174a * 961) + ((int) 0)) * 31) + ((int) (-9223372036854775807L))) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i4 = 0;
        while (true) {
            C0076a[] c0076aArr = this.f2175b;
            if (i4 >= c0076aArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, ads=[");
            c0076aArr[i4].getClass();
            for (int i5 = 0; i5 < c0076aArr[i4].f2167e.length; i5++) {
                sb.append("ad(state=");
                int i6 = c0076aArr[i4].f2167e[i5];
                if (i6 == 0) {
                    sb.append('_');
                } else if (i6 == 1) {
                    sb.append('R');
                } else if (i6 == 2) {
                    sb.append('S');
                } else if (i6 == 3) {
                    sb.append('P');
                } else if (i6 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(c0076aArr[i4].f2168f[i5]);
                sb.append(')');
                if (i5 < c0076aArr[i4].f2167e.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i4 < c0076aArr.length - 1) {
                sb.append(", ");
            }
            i4++;
        }
    }
}
