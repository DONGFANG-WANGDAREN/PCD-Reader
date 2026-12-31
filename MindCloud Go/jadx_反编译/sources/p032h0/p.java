package p032h0;

import A2.j;
import J0.b;
import K0.a;
import U.C0090o;
import U.C0091p;
import U.G;
import U.InterfaceC0083h;
import X.AbstractC0126a;
import X.s;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Objects;
import p104z0.E;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class p implements F {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0091p f5866f;
    public static final C0091p g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f5867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0091p f5868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0091p f5869c;
    public byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5870e;

    static {
        C0090o c0090o = new C0090o();
        c0090o.f2230m = G.n("application/id3");
        f5866f = new C0091p(c0090o);
        C0090o c0090o2 = new C0090o();
        c0090o2.f2230m = G.n("application/x-emsg");
        g = new C0091p(c0090o2);
    }

    public p(F f3, int i4) {
        this.f5867a = f3;
        if (i4 == 1) {
            this.f5868b = f5866f;
        } else {
            if (i4 != 3) {
                throw new IllegalArgumentException(j.i(i4, "Unknown metadataType: "));
            }
            this.f5868b = g;
        }
        this.d = new byte[0];
        this.f5870e = 0;
    }

    @Override // p104z0.F
    public final void a(C0091p c0091p) {
        this.f5869c = c0091p;
        this.f5867a.a(this.f5868b);
    }

    @Override // p104z0.F
    public final void c(s sVar, int i4, int i5) {
        int i6 = this.f5870e + i4;
        byte[] bArr = this.d;
        if (bArr.length < i6) {
            this.d = Arrays.copyOf(bArr, (i6 / 2) + i6);
        }
        sVar.k(this.d, this.f5870e, i4);
        this.f5870e += i4;
    }

    @Override // p104z0.F
    public final int d(InterfaceC0083h interfaceC0083h, int i4, boolean z4) throws EOFException {
        int i5 = this.f5870e + i4;
        byte[] bArr = this.d;
        if (bArr.length < i5) {
            this.d = Arrays.copyOf(bArr, (i5 / 2) + i5);
        }
        int i6 = interfaceC0083h.read(this.d, this.f5870e, i4);
        if (i6 != -1) {
            this.f5870e += i6;
            return i6;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p104z0.F
    public final void g(long j4, int i4, int i5, int i6, E e5) {
        this.f5869c.getClass();
        int i7 = this.f5870e - i6;
        s sVar = new s(Arrays.copyOfRange(this.d, i7 - i5, i7));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i7, bArr, 0, i6);
        this.f5870e = i6;
        String str = this.f5869c.n;
        C0091p c0091p = this.f5868b;
        String str2 = c0091p.n;
        String str3 = c0091p.n;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.f5869c.n)) {
                AbstractC0126a.s("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f5869c.n);
                return;
            }
            a aVarC0 = b.c0(sVar);
            C0091p c0091pA = aVarC0.a();
            if (c0091pA == null || !Objects.equals(str3, c0091pA.n)) {
                AbstractC0126a.s("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + aVarC0.a());
                return;
            }
            byte[] bArrB = aVarC0.b();
            bArrB.getClass();
            sVar = new s(bArrB);
        }
        int iA = sVar.a();
        F f3 = this.f5867a;
        f3.e(iA, sVar);
        f3.g(j4, i4, iA, 0, e5);
    }
}
