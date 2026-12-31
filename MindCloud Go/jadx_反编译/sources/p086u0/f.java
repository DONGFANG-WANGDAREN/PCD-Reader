package p086u0;

import U.C0091p;
import U.U;
import U.W;
import X.G;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Objects;
import p006b0.AbstractC0166a;
import p091v2.AbstractC0385z;
import p091v2.I;
import p091v2.Y;
import p091v2.Z;

/* JADX INFO: loaded from: classes.dex */
public final class f extends n implements Comparable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f8560A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f8561B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f8562C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f8563D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f8564E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int f8565F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final boolean f8566G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f8567H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean f8568I;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f8569o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f8570p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f8571q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final j f8572r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f8573s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f8574t;
    public final int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f8575v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f8576w;
    public final boolean x;
    public final boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f8577z;

    /* JADX WARN: Code duplicated, block: B:109:0x0179  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:85:0x0137  */
    /* JADX WARN: Code duplicated, block: B:86:0x0139  */
    /* JADX WARN: Code duplicated, block: B:89:0x0142  */
    /* JADX WARN: Code duplicated, block: B:90:0x0144  */
    public f(int i4, U u, int i5, j jVar, int i6, boolean z4, e eVar, int i7) {
        int i8;
        int iD;
        boolean z5;
        int iD2;
        boolean z6;
        boolean z7;
        boolean z8;
        W w4;
        super(i4, u, i5);
        this.f8572r = jVar;
        boolean z9 = jVar.f8596z;
        I i9 = jVar.f2154p;
        I i10 = jVar.f2151l;
        int i11 = z9 ? 24 : 16;
        int i12 = 0;
        this.x = false;
        this.f8571q = p.f(this.n.d);
        this.f8573s = AbstractC0166a.n(i6, false);
        int i13 = 0;
        while (true) {
            i8 = Integer.MAX_VALUE;
            if (i13 >= i10.size()) {
                iD = 0;
                i13 = Integer.MAX_VALUE;
                break;
            } else {
                iD = p.d(this.n, (String) i10.get(i13), false);
                if (iD > 0) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        this.u = i13;
        this.f8574t = iD;
        int i14 = this.n.f2259f;
        this.f8575v = (i14 == 0 || i14 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        this.f8576w = p.b(this.n, jVar.f2152m);
        C0091p c0091p = this.n;
        int i15 = c0091p.f2259f;
        this.y = i15 == 0 || (i15 & 1) != 0;
        this.f8561B = (c0091p.f2258e & 1) != 0;
        String str = c0091p.n;
        if (str != null) {
            switch (str) {
                case "audio/eac3-joc":
                case "audio/ac4":
                case "audio/iamf":
                    z5 = true;
                    break;
                default:
                    z5 = false;
                    break;
            }
        } else {
            z5 = false;
        }
        this.f8568I = z5;
        int i16 = c0091p.f2245F;
        this.f8562C = i16;
        this.f8563D = c0091p.f2246G;
        int i17 = c0091p.f2262j;
        this.f8564E = i17;
        this.f8570p = (i17 == -1 || i17 <= jVar.f2153o) && (i16 == -1 || i16 <= jVar.n) && eVar.apply(c0091p);
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i18 = 0; i18 < strArrSplit.length; i18++) {
            strArrSplit[i18] = G.N(strArrSplit[i18]);
        }
        int i19 = 0;
        while (true) {
            if (i19 < strArrSplit.length) {
                iD2 = p.d(this.n, strArrSplit[i19], false);
                if (iD2 <= 0) {
                    i19++;
                }
            } else {
                iD2 = 0;
                i19 = Integer.MAX_VALUE;
            }
        }
        this.f8577z = i19;
        this.f8560A = iD2;
        for (int i20 = 0; i20 < i9.size(); i20++) {
            String str2 = this.n.n;
            if (str2 != null && str2.equals(i9.get(i20))) {
                i8 = i20;
                this.f8565F = i8;
                if ((i6 & 384) == 128) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.f8566G = z6;
                if ((i6 & 64) == 64) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.f8567H = z7;
                boolean z10 = this.f8570p;
                j jVar2 = this.f8572r;
                z8 = jVar2.f8591B;
                w4 = jVar2.f2155q;
                if (AbstractC0166a.n(i6, z8) && (z10 || jVar2.y)) {
                    w4.getClass();
                    if (AbstractC0166a.n(i6, false) || !z10 || this.n.f2262j == -1 || ((!jVar2.f8592C && z4) || (i11 & i6) == 0)) {
                        i12 = 1;
                    } else {
                        i12 = 2;
                    }
                }
                this.f8569o = i12;
            }
        }
        this.f8565F = i8;
        if ((i6 & 384) == 128) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f8566G = z6;
        if ((i6 & 64) == 64) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f8567H = z7;
        boolean z11 = this.f8570p;
        j jVar3 = this.f8572r;
        z8 = jVar3.f8591B;
        w4 = jVar3.f2155q;
        if (AbstractC0166a.n(i6, z8)) {
            w4.getClass();
            if (AbstractC0166a.n(i6, false)) {
                i12 = 1;
            } else {
                i12 = 1;
            }
        }
        this.f8569o = i12;
    }

    @Override // p086u0.n
    public final int a() {
        return this.f8569o;
    }

    @Override // p086u0.n
    public final boolean b(n nVar) {
        int i4;
        String str;
        f fVar = (f) nVar;
        C0091p c0091p = fVar.n;
        this.f8572r.getClass();
        C0091p c0091p2 = this.n;
        int i5 = c0091p2.f2245F;
        if (i5 == -1 || i5 != c0091p.f2245F) {
            return false;
        }
        return (this.x || ((str = c0091p2.n) != null && TextUtils.equals(str, c0091p.n))) && (i4 = c0091p2.f2246G) != -1 && i4 == c0091p.f2246G && this.f8566G == fVar.f8566G && this.f8567H == fVar.f8567H;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(f fVar) {
        boolean z4 = this.f8573s;
        boolean z5 = this.f8570p;
        Z zA = (z5 && z4) ? p.f8625k : p.f8625k.a();
        boolean z6 = fVar.f8573s;
        int i4 = fVar.f8564E;
        AbstractC0385z abstractC0385zC = AbstractC0385z.f9014a.c(z4, z6);
        Integer numValueOf = Integer.valueOf(this.u);
        Integer numValueOf2 = Integer.valueOf(fVar.u);
        Y y = Y.f8936m;
        AbstractC0385z abstractC0385zB = abstractC0385zC.b(numValueOf, numValueOf2, y).a(this.f8574t, fVar.f8574t).a(this.f8575v, fVar.f8575v).b(Integer.valueOf(this.f8576w), Integer.valueOf(fVar.f8576w), y).c(this.f8561B, fVar.f8561B).c(this.y, fVar.y).b(Integer.valueOf(this.f8577z), Integer.valueOf(fVar.f8577z), y).a(this.f8560A, fVar.f8560A).c(z5, fVar.f8570p).b(Integer.valueOf(this.f8565F), Integer.valueOf(fVar.f8565F), y);
        this.f8572r.getClass();
        AbstractC0385z abstractC0385zB2 = abstractC0385zB.c(this.f8566G, fVar.f8566G).c(this.f8567H, fVar.f8567H).c(this.f8568I, fVar.f8568I).b(Integer.valueOf(this.f8562C), Integer.valueOf(fVar.f8562C), zA).b(Integer.valueOf(this.f8563D), Integer.valueOf(fVar.f8563D), zA);
        if (Objects.equals(this.f8571q, fVar.f8571q)) {
            abstractC0385zB2 = abstractC0385zB2.b(Integer.valueOf(this.f8564E), Integer.valueOf(i4), zA);
        }
        return abstractC0385zB2.e();
    }
}
