package p058o0;

import U.C0091p;
import X.AbstractC0126a;
import X.G;
import X.s;
import java.util.Locale;
import p000a.a;
import p053n0.C0288i;
import p053n0.C0290k;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7732m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f7733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f7734p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f7735q;

    public g(C0290k c0290k) {
        this.f7734p = c0290k;
        this.n = -9223372036854775807L;
        this.f7731l = -1;
    }

    @Override // p058o0.i
    public void a(long j4, long j5) {
        this.n = j4;
        this.f7733o = j5;
        this.f7732m = 0;
    }

    @Override // p058o0.i
    public void b(q qVar, int i4) {
        F fU = qVar.u(i4, 2);
        this.f7735q = fU;
        String str = G.f2730a;
        fU.a(((C0290k) this.f7734p).f7434c);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    @Override // p058o0.i
    public void d(s sVar, long j4, int i4, boolean z4) {
        int i5;
        int iA;
        ((F) this.f7735q).getClass();
        int i6 = this.f7731l;
        if (i6 != -1 && i4 != (iA = C0288i.a(i6))) {
            String str = G.f2730a;
            Locale locale = Locale.US;
            AbstractC0126a.s("RtpMpeg4Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i4 + ". Dropping packet.");
        }
        int iA2 = sVar.a();
        ((F) this.f7735q).e(iA2, sVar);
        if (this.f7732m == 0) {
            byte[] bArr = sVar.f2798a;
            byte[] bArr2 = {0, 0, 1, -74};
            a.q(bArr, "array");
            int i7 = 0;
            loop0: while (true) {
                if (i7 >= bArr.length - 3) {
                    i7 = -1;
                    break;
                }
                int i8 = 0;
                while (true) {
                    if (i8 >= 4) {
                        break loop0;
                    } else if (bArr[i7 + i8] != bArr2[i8]) {
                        break;
                    } else {
                        i8++;
                    }
                }
                i7++;
            }
            if (i7 != -1) {
                sVar.M(i7 + 4);
                if ((sVar.j() >> 6) == 0) {
                    i5 = 1;
                } else {
                    i5 = 0;
                }
            } else {
                i5 = 0;
            }
            this.f7730k = i5;
        }
        this.f7732m += iA2;
        if (z4) {
            if (this.n == -9223372036854775807L) {
                this.n = j4;
            }
            ((F) this.f7735q).g(a.g0(this.f7733o, 90000, j4, this.n), this.f7730k, this.f7732m, 0, null);
            this.f7732m = 0;
        }
        this.f7731l = i4;
    }

    public g(int i4, int i5, C0091p c0091p, int i6, Object obj, long j4, long j5) {
        this.f7730k = i4;
        this.f7731l = i5;
        this.f7734p = c0091p;
        this.f7732m = i6;
        this.f7735q = obj;
        this.n = j4;
        this.f7733o = j5;
    }

    @Override // p058o0.i
    public void c(long j4) {
    }
}
