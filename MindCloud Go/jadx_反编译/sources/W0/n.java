package W0;

import U.C0090o;
import U.C0091p;
import U.InterfaceC0083h;
import X.AbstractC0126a;
import X.G;
import X.s;
import java.io.EOFException;
import p104z0.E;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class n implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f2590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f2591b;
    public l g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0091p f2595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2596i;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2593e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f2594f = G.f2731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f2592c = new s();

    public n(F f3, j jVar) {
        this.f2590a = f3;
        this.f2591b = jVar;
    }

    @Override // p104z0.F
    public final void a(C0091p c0091p) {
        c0091p.n.getClass();
        String str = c0091p.n;
        p000a.a.i(U.G.h(str) == 3);
        boolean zEquals = c0091p.equals(this.f2595h);
        j jVar = this.f2591b;
        if (!zEquals) {
            this.f2595h = c0091p;
            this.g = jVar.b(c0091p) ? jVar.m(c0091p) : null;
        }
        l lVar = this.g;
        F f3 = this.f2590a;
        if (lVar == null) {
            f3.a(c0091p);
            return;
        }
        C0090o c0090oA = c0091p.a();
        c0090oA.f2230m = U.G.n("application/x-media3-cues");
        c0090oA.f2227j = str;
        c0090oA.f2234r = Long.MAX_VALUE;
        c0090oA.f2217K = jVar.c(c0091p);
        A2.j.p(c0090oA, f3);
    }

    @Override // p104z0.F
    public final void c(s sVar, int i4, int i5) {
        if (this.g == null) {
            this.f2590a.c(sVar, i4, i5);
            return;
        }
        h(i4);
        sVar.k(this.f2594f, this.f2593e, i4);
        this.f2593e += i4;
    }

    @Override // p104z0.F
    public final int d(InterfaceC0083h interfaceC0083h, int i4, boolean z4) throws EOFException {
        if (this.g == null) {
            return this.f2590a.d(interfaceC0083h, i4, z4);
        }
        h(i4);
        int i5 = interfaceC0083h.read(this.f2594f, this.f2593e, i4);
        if (i5 != -1) {
            this.f2593e += i5;
            return i5;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p104z0.F
    public final void g(long j4, int i4, int i5, int i6, E e5) {
        if (this.g == null) {
            this.f2590a.g(j4, i4, i5, i6, e5);
            return;
        }
        p000a.a.h("DRM on subtitles is not supported", e5 == null);
        int i7 = (this.f2593e - i6) - i5;
        try {
            this.g.a(this.f2594f, i7, i5, k.f2584c, new m(this, j4, i4));
        } catch (RuntimeException e6) {
            if (!this.f2596i) {
                throw e6;
            }
            AbstractC0126a.t("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e6);
        }
        int i8 = i7 + i5;
        this.d = i8;
        if (i8 == this.f2593e) {
            this.d = 0;
            this.f2593e = 0;
        }
    }

    public final void h(int i4) {
        int length = this.f2594f.length;
        int i5 = this.f2593e;
        if (length - i5 >= i4) {
            return;
        }
        int i6 = i5 - this.d;
        int iMax = Math.max(i6 * 2, i4 + i6);
        byte[] bArr = this.f2594f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.d, bArr2, 0, i6);
        this.d = 0;
        this.f2593e = i6;
        this.f2594f = bArr2;
    }
}
