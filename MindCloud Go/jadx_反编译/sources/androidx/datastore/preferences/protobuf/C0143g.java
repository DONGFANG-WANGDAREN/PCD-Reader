package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0143g implements Iterable, Serializable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0143g f3716m = new C0143g(AbstractC0159x.f3779b);
    public static final C0141e n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3717k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f3718l;

    static {
        n = AbstractC0139c.a() ? new C0141e(1) : new C0141e(0);
    }

    public C0143g(byte[] bArr) {
        bArr.getClass();
        this.f3718l = bArr;
    }

    public static int b(int i4, int i5, int i6) {
        int i7 = i5 - i4;
        if ((i4 | i5 | i7 | (i6 - i5)) >= 0) {
            return i7;
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(A2.j.j("Beginning index: ", i4, " < 0"));
        }
        if (i5 < i4) {
            throw new IndexOutOfBoundsException(A2.j.h(i4, i5, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(A2.j.h(i5, i6, "End index: ", " >= "));
    }

    public static C0143g c(byte[] bArr, int i4, int i5) {
        byte[] bArrCopyOfRange;
        b(i4, i4 + i5, bArr.length);
        switch (n.f3712a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5 + i4);
                break;
            default:
                bArrCopyOfRange = new byte[i5];
                System.arraycopy(bArr, i4, bArrCopyOfRange, 0, i5);
                break;
        }
        return new C0143g(bArrCopyOfRange);
    }

    public byte a(int i4) {
        return this.f3718l[i4];
    }

    public void d(byte[] bArr, int i4) {
        System.arraycopy(this.f3718l, 0, bArr, 0, i4);
    }

    public int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0143g) || size() != ((C0143g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0143g)) {
            return obj.equals(this);
        }
        C0143g c0143g = (C0143g) obj;
        int i4 = this.f3717k;
        int i5 = c0143g.f3717k;
        if (i4 != 0 && i5 != 0 && i4 != i5) {
            return false;
        }
        int size = size();
        if (size > c0143g.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0143g.size()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + size + ", " + c0143g.size());
        }
        byte[] bArr = c0143g.f3718l;
        int iE = e() + size;
        int iE2 = e();
        int iE3 = c0143g.e();
        while (iE2 < iE) {
            if (this.f3718l[iE2] != bArr[iE3]) {
                return false;
            }
            iE2++;
            iE3++;
        }
        return true;
    }

    public byte f(int i4) {
        return this.f3718l[i4];
    }

    public final int hashCode() {
        int i4 = this.f3717k;
        if (i4 != 0) {
            return i4;
        }
        int size = size();
        int iE = e();
        int i5 = size;
        for (int i6 = iE; i6 < iE + size; i6++) {
            i5 = (i5 * 31) + this.f3718l[i6];
        }
        if (i5 == 0) {
            i5 = 1;
        }
        this.f3717k = i5;
        return i5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0140d(this);
    }

    public int size() {
        return this.f3718l.length;
    }

    public final String toString() {
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = k2.a.q(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int iB = b(0, 47, size());
            sb.append(k2.a.q(iB == 0 ? f3716m : new C0142f(this.f3718l, e(), iB)));
            sb.append("...");
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return p066q.a.f(sb2, string, "\">");
    }
}
