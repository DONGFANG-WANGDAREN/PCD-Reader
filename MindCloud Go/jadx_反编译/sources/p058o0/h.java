package p058o0;

import A2.j;
import U.C0090o;
import X.AbstractC0126a;
import X.G;
import X.s;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import p000a.a;
import p053n0.C0288i;
import p053n0.C0290k;
import p104z0.AbstractC0392b;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class h implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0290k f7736k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public F f7737l;
    public long n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7740p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7741q;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7738m = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7739o = -1;

    public h(C0290k c0290k) {
        this.f7736k = c0290k;
    }

    @Override // p058o0.i
    public final void a(long j4, long j5) {
        this.f7738m = j4;
        this.n = j5;
    }

    @Override // p058o0.i
    public final void b(q qVar, int i4) {
        F fU = qVar.u(i4, 1);
        this.f7737l = fU;
        fU.a(this.f7736k.f7434c);
    }

    @Override // p058o0.i
    public final void c(long j4) {
        this.f7738m = j4;
    }

    @Override // p058o0.i
    public final void d(s sVar, long j4, int i4, boolean z4) {
        this.f7737l.getClass();
        if (!this.f7740p) {
            int i5 = sVar.f2799b;
            a.h("ID Header has insufficient data", sVar.f2800c > 18);
            a.h("ID Header missing", sVar.x(8, StandardCharsets.UTF_8).equals("OpusHead"));
            a.h("version number must always be 1", sVar.z() == 1);
            sVar.M(i5);
            ArrayList arrayListC = AbstractC0392b.c(sVar.f2798a);
            C0090o c0090oA = this.f7736k.f7434c.a();
            c0090oA.f2232p = arrayListC;
            j.p(c0090oA, this.f7737l);
            this.f7740p = true;
        } else if (this.f7741q) {
            int iA = C0288i.a(this.f7739o);
            if (i4 != iA) {
                String str = G.f2730a;
                Locale locale = Locale.US;
                AbstractC0126a.s("RtpOpusReader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i4 + ".");
            }
            int iA2 = sVar.a();
            this.f7737l.e(iA2, sVar);
            this.f7737l.g(a.g0(this.n, 48000, j4, this.f7738m), 1, iA2, 0, null);
        } else {
            a.h("Comment Header has insufficient data", sVar.f2800c >= 8);
            a.h("Comment Header should follow ID Header", sVar.x(8, StandardCharsets.UTF_8).equals("OpusTags"));
            this.f7741q = true;
        }
        this.f7739o = i4;
    }
}
