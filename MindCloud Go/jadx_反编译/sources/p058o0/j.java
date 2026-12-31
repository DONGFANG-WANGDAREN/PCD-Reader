package p058o0;

import U.C0090o;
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
public final class j implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0290k f7742k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public F f7743l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7744m = -9223372036854775807L;
    public int n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7745o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f7746p = -9223372036854775807L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7747q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7748r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7749s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7750t;

    public j(C0290k c0290k) {
        this.f7742k = c0290k;
    }

    @Override // p058o0.i
    public final void a(long j4, long j5) {
        this.f7744m = j4;
        this.f7745o = -1;
        this.f7747q = j5;
    }

    @Override // p058o0.i
    public final void b(q qVar, int i4) {
        F fU = qVar.u(i4, 2);
        this.f7743l = fU;
        fU.a(this.f7742k.f7434c);
    }

    @Override // p058o0.i
    public final void c(long j4) {
        a.u(this.f7744m == -9223372036854775807L);
        this.f7744m = j4;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p058o0.i
    public final void d(s sVar, long j4, int i4, boolean z4) {
        this.f7743l.getClass();
        int iZ = sVar.z();
        if ((iZ & 16) == 16 && (iZ & 7) == 0) {
            if (this.f7748r && this.f7745o > 0) {
                F f3 = this.f7743l;
                f3.getClass();
                f3.g(this.f7746p, this.f7749s ? 1 : 0, this.f7745o, 0, null);
                this.f7745o = -1;
                this.f7746p = -9223372036854775807L;
                this.f7748r = false;
            }
            this.f7748r = true;
        } else {
            if (!this.f7748r) {
                AbstractC0126a.s("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
                return;
            }
            int iA = C0288i.a(this.n);
            if (i4 < iA) {
                String str = G.f2730a;
                Locale locale = Locale.US;
                AbstractC0126a.s("RtpVP8Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i4 + ". Dropping packet.");
                return;
            }
        }
        if ((iZ & 128) != 0) {
            int iZ2 = sVar.z();
            if ((iZ2 & 128) != 0 && (sVar.z() & 128) != 0) {
                sVar.N(1);
            }
            if ((iZ2 & 64) != 0) {
                sVar.N(1);
            }
            if ((iZ2 & 32) != 0 || (iZ2 & 16) != 0) {
                sVar.N(1);
            }
        }
        if (this.f7745o == -1 && this.f7748r) {
            this.f7749s = (sVar.j() & 1) == 0;
        }
        if (!this.f7750t) {
            int i5 = sVar.f2799b;
            sVar.M(i5 + 6);
            int iS = sVar.s() & 16383;
            int iS2 = sVar.s() & 16383;
            sVar.M(i5);
            C0091p c0091p = this.f7742k.f7434c;
            if (iS != c0091p.u || iS2 != c0091p.f2272v) {
                F f5 = this.f7743l;
                C0090o c0090oA = c0091p.a();
                c0090oA.f2236t = iS;
                c0090oA.u = iS2;
                A2.j.p(c0090oA, f5);
            }
            this.f7750t = true;
        }
        int iA2 = sVar.a();
        this.f7743l.e(iA2, sVar);
        int i6 = this.f7745o;
        if (i6 == -1) {
            this.f7745o = iA2;
        } else {
            this.f7745o = i6 + iA2;
        }
        this.f7746p = a.g0(this.f7747q, 90000, j4, this.f7744m);
        if (z4) {
            F f6 = this.f7743l;
            f6.getClass();
            f6.g(this.f7746p, this.f7749s ? 1 : 0, this.f7745o, 0, null);
            this.f7745o = -1;
            this.f7746p = -9223372036854775807L;
            this.f7748r = false;
        }
        this.n = i4;
    }
}
