package G1;

import A2.j;
import T0.e;
import U.C0091p;
import X.AbstractC0126a;
import X.G;
import X.s;
import android.util.SparseArray;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f448c;

    public a(byte[] bArr) {
        int length = bArr.length;
        this.f448c = bArr;
        this.f446a = 0;
        this.f447b = length;
    }

    public static void d(int i4, int i5, int i6) {
        String str;
        if (i5 == i6) {
            return;
        }
        StringBuilder sb = new StringBuilder("Field ");
        sb.append(i4);
        sb.append(": expected ");
        String str2 = "varint";
        if (i5 == 0) {
            str = "varint";
        } else if (i5 == 1) {
            str = "fixed64";
        } else if (i5 != 2) {
            str = i5 != 5 ? "unknown" : "fixed32";
        } else {
            str = "length-delimited";
        }
        sb.append(str);
        sb.append(" (wire type ");
        sb.append(i5);
        sb.append(") but got ");
        if (i6 != 0) {
            if (i6 == 1) {
                str2 = "fixed64";
            } else if (i6 != 2) {
                str2 = i6 != 5 ? "unknown" : "fixed32";
            } else {
                str2 = "length-delimited";
            }
        }
        sb.append(str2);
        sb.append(" (wire type ");
        sb.append(i6);
        sb.append(")");
        throw new IOException(sb.toString());
    }

    @Override // T0.e
    public int a() {
        return this.f446a;
    }

    @Override // T0.e
    public int b() {
        return this.f447b;
    }

    @Override // T0.e
    public int c() {
        int i4 = this.f446a;
        return i4 == -1 ? ((s) this.f448c).D() : i4;
    }

    public boolean e() {
        return j() != 0;
    }

    public byte[] f() {
        int iJ = (int) j();
        if (iJ < 0) {
            throw new IOException(j.i(iJ, "Negative length: "));
        }
        int i4 = this.f446a;
        if (this.f447b - i4 < iJ) {
            throw new EOFException("Not enough bytes for length-delimited field");
        }
        byte[] bArr = new byte[iJ];
        System.arraycopy((byte[]) this.f448c, i4, bArr, 0, iJ);
        this.f446a += iJ;
        return bArr;
    }

    public a g() {
        return new a(f());
    }

    public String h() {
        return new String(f(), StandardCharsets.UTF_8);
    }

    public int i() {
        if (this.f446a < this.f447b) {
            return (int) j();
        }
        return 0;
    }

    public long j() {
        long j4 = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            int i5 = this.f446a;
            if (i5 >= this.f447b) {
                throw new EOFException("Truncated varint");
            }
            byte[] bArr = (byte[]) this.f448c;
            this.f446a = i5 + 1;
            byte b5 = bArr[i5];
            j4 |= ((long) (b5 & 127)) << i4;
            if ((b5 & 128) == 0) {
                return j4;
            }
        }
        throw new IOException("Malformed varint");
    }

    public void k(int i4) {
        if (i4 == 0) {
            j();
            return;
        }
        int i5 = this.f447b;
        if (i4 == 1) {
            int i6 = this.f446a;
            if (i5 - i6 < 8) {
                throw new EOFException("Not enough bytes to skip fixed64");
            }
            this.f446a = i6 + 8;
            return;
        }
        if (i4 == 2) {
            int iJ = (int) j();
            int i7 = this.f446a;
            if (i5 - i7 < iJ) {
                throw new EOFException("Not enough bytes to skip length-delimited");
            }
            this.f446a = i7 + iJ;
            return;
        }
        if (i4 != 5) {
            throw new IOException(j.i(i4, "Unknown wire type: "));
        }
        int i8 = this.f446a;
        if (i5 - i8 < 4) {
            throw new EOFException("Not enough bytes to skip fixed32");
        }
        this.f446a = i8 + 4;
    }

    public a(int i4, int i5, SparseArray sparseArray) {
        this.f446a = i4;
        this.f447b = i5;
        this.f448c = sparseArray;
    }

    public a(Y.e eVar, C0091p c0091p) {
        s sVar = eVar.f3022m;
        this.f448c = sVar;
        sVar.M(12);
        int iD = sVar.D();
        if ("audio/raw".equals(c0091p.n)) {
            int iS = G.s(c0091p.f2247H) * c0091p.f2245F;
            if (iD % iS != 0) {
                AbstractC0126a.s("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iS + ", stsz sample size: " + iD);
                iD = iS;
            }
        }
        this.f446a = iD == 0 ? -1 : iD;
        this.f447b = sVar.D();
    }
}
