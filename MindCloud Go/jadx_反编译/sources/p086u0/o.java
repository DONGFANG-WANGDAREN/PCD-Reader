package p086u0;

import U.C0091p;
import U.U;
import java.util.Objects;
import p006b0.AbstractC0166a;
import p091v2.AbstractC0385z;
import p091v2.I;
import p091v2.Y;
import p091v2.Z;

/* JADX INFO: loaded from: classes.dex */
public final class o extends n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f8609A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f8610B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f8611C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f8612D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f8613E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final boolean f8614F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f8615G;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f8616o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final j f8617p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f8618q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f8619r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f8620s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f8621t;
    public final int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f8622v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f8623w;
    public final int x;
    public final int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f8624z;

    /* JADX WARN: Code duplicated, block: B:124:0x0176  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:42:0x006a  */
    public o(int i4, U u, int i5, j jVar, int i6, String str, int i7, boolean z4) {
        boolean z5;
        boolean z6;
        int i8;
        int iD;
        int i9;
        int i10;
        C0091p c0091p;
        int i11;
        int i12;
        int i13;
        C0091p c0091p2;
        int i14;
        int i15;
        int i16;
        super(i4, u, i5);
        this.f8617p = jVar;
        boolean z7 = jVar.x;
        I i17 = jVar.f2148i;
        I i18 = jVar.f2150k;
        int i19 = z7 ? 24 : 16;
        int i20 = 0;
        this.f8611C = false;
        if (!z4 || (((i14 = (c0091p2 = this.n).u) != -1 && i14 > jVar.f2142a) || ((i15 = c0091p2.f2272v) != -1 && i15 > jVar.f2143b))) {
            z5 = false;
        } else {
            float f3 = c0091p2.y;
            if ((f3 == -1.0f || f3 <= jVar.f2144c) && ((i16 = c0091p2.f2262j) == -1 || i16 <= jVar.d)) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        this.f8616o = z5;
        if (!z4 || (((i11 = (c0091p = this.n).u) != -1 && i11 < 0) || ((i12 = c0091p.f2272v) != -1 && i12 < 0))) {
            z6 = false;
        } else {
            float f5 = c0091p.y;
            if ((f5 == -1.0f || f5 >= 0) && ((i13 = c0091p.f2262j) == -1 || i13 >= 0)) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        this.f8618q = z6;
        this.f8619r = AbstractC0166a.n(i6, false);
        C0091p c0091p3 = this.n;
        float f6 = c0091p3.y;
        this.f8620s = f6 != -1.0f && f6 >= 10.0f;
        this.f8621t = c0091p3.f2262j;
        int i21 = c0091p3.u;
        this.u = (i21 == -1 || (i10 = c0091p3.f2272v) == -1) ? -1 : i21 * i10;
        int i22 = 0;
        while (true) {
            i8 = Integer.MAX_VALUE;
            if (i22 >= i18.size()) {
                iD = 0;
                i22 = Integer.MAX_VALUE;
                break;
            } else {
                iD = p.d(this.n, (String) i18.get(i22), false);
                if (iD > 0) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.f8623w = i22;
        this.x = iD;
        int i23 = this.n.f2259f;
        Z z8 = p.f8625k;
        this.y = (i23 == 0 || i23 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        int i24 = this.n.f2259f;
        this.f8609A = i24 == 0 || (i24 & 1) != 0;
        this.f8610B = p.d(this.n, str, p.f(str) == null);
        for (int i25 = 0; i25 < i17.size(); i25++) {
            String str2 = this.n.n;
            if (str2 != null && str2.equals(i17.get(i25))) {
                i8 = i25;
                break;
            }
        }
        this.f8622v = i8;
        this.f8624z = p.b(this.n, jVar.f2149j);
        this.f8613E = (i6 & 384) == 128;
        this.f8614F = (i6 & 64) == 64;
        C0091p c0091p4 = this.n;
        String str3 = c0091p4.n;
        if (str3 != null) {
            i9 = 4;
            switch (str3) {
                case "video/dolby-vision":
                    i9 = 5;
                    break;
                case "video/av01":
                    break;
                case "video/hevc":
                    i9 = 3;
                    break;
                case "video/avc":
                    i9 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i9 = 2;
                    break;
                default:
                    i9 = 0;
                    break;
            }
        } else {
            i9 = 0;
        }
        this.f8615G = i9;
        boolean z9 = this.f8616o;
        j jVar2 = this.f8617p;
        if ((c0091p4.f2259f & 16384) == 0 && AbstractC0166a.n(i6, jVar2.f8591B) && (z9 || jVar2.f8595w)) {
            i20 = (AbstractC0166a.n(i6, false) && this.f8618q && z9 && c0091p4.f2262j != -1 && (i19 & i6) != 0) ? 2 : 1;
        }
        this.f8612D = i20;
    }

    public static int c(o oVar, o oVar2) {
        AbstractC0385z abstractC0385zC = AbstractC0385z.f9014a.c(oVar.f8619r, oVar2.f8619r);
        Integer numValueOf = Integer.valueOf(oVar.f8623w);
        Integer numValueOf2 = Integer.valueOf(oVar2.f8623w);
        Y y = Y.f8936m;
        AbstractC0385z abstractC0385zB = abstractC0385zC.b(numValueOf, numValueOf2, y).a(oVar.x, oVar2.x).a(oVar.y, oVar2.y).b(Integer.valueOf(oVar.f8624z), Integer.valueOf(oVar2.f8624z), y).c(oVar.f8609A, oVar2.f8609A).a(oVar.f8610B, oVar2.f8610B).c(oVar.f8620s, oVar2.f8620s).c(oVar.f8616o, oVar2.f8616o).c(oVar.f8618q, oVar2.f8618q).b(Integer.valueOf(oVar.f8622v), Integer.valueOf(oVar2.f8622v), y);
        boolean z4 = oVar.f8613E;
        AbstractC0385z abstractC0385zC2 = abstractC0385zB.c(z4, oVar2.f8613E);
        boolean z5 = oVar.f8614F;
        AbstractC0385z abstractC0385zC3 = abstractC0385zC2.c(z5, oVar2.f8614F);
        if (z4 && z5) {
            abstractC0385zC3 = abstractC0385zC3.a(oVar.f8615G, oVar2.f8615G);
        }
        return abstractC0385zC3.e();
    }

    @Override // p086u0.n
    public final int a() {
        return this.f8612D;
    }

    @Override // p086u0.n
    public final boolean b(n nVar) {
        o oVar = (o) nVar;
        if (!this.f8611C && !Objects.equals(this.n.n, oVar.n.n)) {
            return false;
        }
        this.f8617p.getClass();
        return this.f8613E == oVar.f8613E && this.f8614F == oVar.f8614F;
    }
}
