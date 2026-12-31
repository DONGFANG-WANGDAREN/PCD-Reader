package p096w2;

import java.math.RoundingMode;
import java.util.Arrays;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f9068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9069c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9071f;
    public final byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f9072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9073i;

    public a(String str, char[] cArr, byte[] bArr, boolean z4) {
        str.getClass();
        this.f9067a = str;
        cArr.getClass();
        this.f9068b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int iJ = g.j(length);
            this.d = iJ;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iJ);
            int i4 = 1 << (3 - iNumberOfTrailingZeros);
            this.f9070e = i4;
            this.f9071f = iJ >> iNumberOfTrailingZeros;
            this.f9069c = cArr.length - 1;
            this.g = bArr;
            boolean[] zArr = new boolean[i4];
            for (int i5 = 0; i5 < this.f9071f; i5++) {
                int i6 = this.d;
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                zArr[g.g(i5 * 8, i6)] = true;
            }
            this.f9072h = zArr;
            this.f9073i = z4;
        } catch (ArithmeticException e5) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e5);
        }
    }

    public final int a(char c5) throws d {
        if (c5 > 127) {
            throw new d("Unrecognized character: 0x" + Integer.toHexString(c5));
        }
        byte b5 = this.g[c5];
        if (b5 != -1) {
            return b5;
        }
        if (c5 <= ' ' || c5 == 127) {
            throw new d("Unrecognized character: 0x" + Integer.toHexString(c5));
        }
        throw new d("Unrecognized character: " + c5);
    }

    public final a b() {
        if (this.f9073i) {
            return this;
        }
        byte[] bArr = this.g;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i4 = 65;
        while (true) {
            if (i4 > 90) {
                return new a(p066q.a.f(new StringBuilder(), this.f9067a, ".ignoreCase()"), this.f9068b, bArrCopyOf, true);
            }
            int i5 = i4 | 32;
            byte b5 = bArr[i4];
            byte b6 = bArr[i5];
            if (b5 == -1) {
                bArrCopyOf[i4] = b6;
            } else {
                boolean z4 = b6 == -1;
                char c5 = (char) i4;
                char c6 = (char) i5;
                if (!z4) {
                    throw new IllegalStateException(d4.a.A("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c5), Character.valueOf(c6)));
                }
                bArrCopyOf[i5] = b5;
            }
            i4++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9073i == aVar.f9073i && Arrays.equals(this.f9068b, aVar.f9068b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9068b) + (this.f9073i ? 1231 : 1237);
    }

    public final String toString() {
        return this.f9067a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i4 = 0; i4 < cArr.length; i4++) {
            char c5 = cArr[i4];
            if (c5 < 128) {
                if (bArr[c5] == -1) {
                    bArr[c5] = (byte) i4;
                } else {
                    throw new IllegalArgumentException(d4.a.A("Duplicate character: %s", Character.valueOf(c5)));
                }
            } else {
                throw new IllegalArgumentException(d4.a.A("Non-ASCII character: %s", Character.valueOf(c5)));
            }
        }
        this(str, cArr, bArr, false);
    }
}
