package p032h0;

import C1.i;
import N0.m;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.E;
import U.F;
import java.util.Map;
import p027g0.e;
import p072r0.b0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends b0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Map f5871H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C0087l f5872I;

    public q(i iVar, p027g0.i iVar2, e eVar, Map map) {
        super(iVar, iVar2, eVar);
        this.f5871H = map;
    }

    @Override // p072r0.b0
    public final C0091p p(C0091p c0091p) {
        C0087l c0087l;
        C0087l c0087l2 = this.f5872I;
        if (c0087l2 == null) {
            c0087l2 = c0091p.f2269r;
        }
        if (c0087l2 != null && (c0087l = (C0087l) this.f5871H.get(c0087l2.f2203m)) != null) {
            c0087l2 = c0087l;
        }
        F f3 = c0091p.f2264l;
        F f5 = null;
        if (f3 == null) {
            f3 = f5;
        } else {
            E[] eArr = f3.f2074a;
            int length = eArr.length;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    i5 = -1;
                    break;
                }
                E e5 = eArr[i5];
                if ((e5 instanceof m) && "com.apple.streaming.transportStreamTimestamp".equals(((m) e5).f1286b)) {
                    break;
                }
                i5++;
            }
            if (i5 != -1) {
                if (length != 1) {
                    E[] eArr2 = new E[length - 1];
                    while (i4 < length) {
                        if (i4 != i5) {
                            eArr2[i4 < i5 ? i4 : i4 - 1] = eArr[i4];
                        }
                        i4++;
                    }
                    f5 = new F(eArr2);
                }
                f3 = f5;
            }
        }
        if (c0087l2 != c0091p.f2269r || f3 != c0091p.f2264l) {
            C0090o c0090oA = c0091p.a();
            c0090oA.f2233q = c0087l2;
            c0090oA.f2228k = f3;
            c0091p = new C0091p(c0090oA);
        }
        return super.p(c0091p);
    }
}
