package U0;

import U.C0090o;
import U.C0091p;
import U.F;
import U.G;
import X.s;
import java.util.ArrayList;
import java.util.Arrays;
import p091v2.I;
import p104z0.AbstractC0392b;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f2317o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f2318p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(s sVar, byte[] bArr) {
        if (sVar.a() < bArr.length) {
            return false;
        }
        int i4 = sVar.f2799b;
        byte[] bArr2 = new byte[bArr.length];
        sVar.k(bArr2, 0, bArr.length);
        sVar.M(i4);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // U0.i
    public final long b(s sVar) {
        byte[] bArr = sVar.f2798a;
        return (((long) this.f2325i) * AbstractC0392b.o(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // U0.i
    public final boolean c(s sVar, long j4, T2.d dVar) {
        if (e(sVar, f2317o)) {
            byte[] bArrCopyOf = Arrays.copyOf(sVar.f2798a, sVar.f2800c);
            int i4 = bArrCopyOf[9] & 255;
            ArrayList arrayListC = AbstractC0392b.c(bArrCopyOf);
            if (((C0091p) dVar.f2005l) == null) {
                C0090o c0090o = new C0090o();
                c0090o.f2229l = G.n("audio/ogg");
                c0090o.f2230m = G.n("audio/opus");
                c0090o.f2211E = i4;
                c0090o.f2212F = 48000;
                c0090o.f2232p = arrayListC;
                dVar.f2005l = new C0091p(c0090o);
                return true;
            }
        } else {
            if (!e(sVar, f2318p)) {
                ((C0091p) dVar.f2005l).getClass();
                return false;
            }
            ((C0091p) dVar.f2005l).getClass();
            if (!this.n) {
                this.n = true;
                sVar.N(8);
                F fW = AbstractC0392b.w(I.k((String[]) AbstractC0392b.z(sVar, false, false).f8656a));
                if (fW != null) {
                    C0090o c0090oA = ((C0091p) dVar.f2005l).a();
                    c0090oA.f2228k = fW.b(((C0091p) dVar.f2005l).f2264l);
                    dVar.f2005l = new C0091p(c0090oA);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // U0.i
    public final void d(boolean z4) {
        super.d(z4);
        if (z4) {
            this.n = false;
        }
    }
}
