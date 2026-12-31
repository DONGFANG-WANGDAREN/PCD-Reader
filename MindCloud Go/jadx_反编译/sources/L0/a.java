package L0;

import U.C;
import U.E;
import U.G;
import X.s;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f904c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f906f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f907h;

    public a(int i4, String str, String str2, int i5, int i6, int i7, int i8, byte[] bArr) {
        this.f902a = i4;
        this.f903b = str;
        this.f904c = str2;
        this.d = i5;
        this.f905e = i6;
        this.f906f = i7;
        this.g = i8;
        this.f907h = bArr;
    }

    public static a d(s sVar) {
        int iM = sVar.m();
        String strN = G.n(sVar.x(sVar.m(), StandardCharsets.US_ASCII));
        String strX = sVar.x(sVar.m(), StandardCharsets.UTF_8);
        int iM2 = sVar.m();
        int iM3 = sVar.m();
        int iM4 = sVar.m();
        int iM5 = sVar.m();
        int iM6 = sVar.m();
        byte[] bArr = new byte[iM6];
        sVar.k(bArr, 0, iM6);
        return new a(iM, strN, strX, iM2, iM3, iM4, iM5, bArr);
    }

    @Override // U.E
    public final void c(C c5) {
        c5.a(this.f907h, this.f902a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f902a == aVar.f902a && this.f903b.equals(aVar.f903b) && this.f904c.equals(aVar.f904c) && this.d == aVar.d && this.f905e == aVar.f905e && this.f906f == aVar.f906f && this.g == aVar.g && Arrays.equals(this.f907h, aVar.f907h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f907h) + ((((((((((this.f904c.hashCode() + ((this.f903b.hashCode() + ((527 + this.f902a) * 31)) * 31)) * 31) + this.d) * 31) + this.f905e) * 31) + this.f906f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f903b + ", description=" + this.f904c;
    }
}
