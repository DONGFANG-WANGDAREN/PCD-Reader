package p058o0;

import X.AbstractC0126a;
import X.G;
import X.s;
import d4.a;
import java.util.Locale;
import p053n0.C0288i;
import p053n0.C0290k;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f7695r = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f7696s = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0290k f7697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f7698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f7699m;
    public F n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f7700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f7701p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7702q;

    public c(C0290k c0290k) {
        this.f7697k = c0290k;
        String str = c0290k.f7434c.n;
        str.getClass();
        this.f7698l = "audio/amr-wb".equals(str);
        this.f7699m = c0290k.f7433b;
        this.f7700o = -9223372036854775807L;
        this.f7702q = -1;
        this.f7701p = 0L;
    }

    @Override // p058o0.i
    public final void a(long j4, long j5) {
        this.f7700o = j4;
        this.f7701p = j5;
    }

    @Override // p058o0.i
    public final void b(q qVar, int i4) {
        F fU = qVar.u(i4, 1);
        this.n = fU;
        fU.a(this.f7697k.f7434c);
    }

    @Override // p058o0.i
    public final void c(long j4) {
        this.f7700o = j4;
    }

    @Override // p058o0.i
    public final void d(s sVar, long j4, int i4, boolean z4) {
        int iA;
        this.n.getClass();
        int i5 = this.f7702q;
        if (i5 != -1 && i4 != (iA = C0288i.a(i5))) {
            String str = G.f2730a;
            Locale locale = Locale.US;
            AbstractC0126a.s("RtpAmrReader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i4 + ".");
        }
        sVar.N(1);
        int iJ = (sVar.j() >> 3) & 15;
        boolean z5 = (iJ >= 0 && iJ <= 8) || iJ == 15;
        boolean z6 = this.f7698l;
        String str2 = z6 ? "WB" : "NB";
        if (!z5) {
            throw new IllegalArgumentException(a.A("Illegal AMR %s frame type %s", str2, Integer.valueOf(iJ)));
        }
        int i6 = z6 ? f7696s[iJ] : f7695r[iJ];
        int iA2 = sVar.a();
        p000a.a.h("compound payload not supported currently", iA2 == i6);
        this.n.e(iA2, sVar);
        this.n.g(p000a.a.g0(this.f7701p, this.f7699m, j4, this.f7700o), 1, iA2, 0, null);
        this.f7702q = i4;
    }
}
