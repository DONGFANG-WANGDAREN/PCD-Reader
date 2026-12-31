package p072r0;

import C1.i;
import G3.c;
import U.A;
import U.C0093s;
import U.C0095u;
import U.C0096v;
import U.C0097w;
import U.C0099y;
import U.D;
import U.T;
import Z.z;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p054n1.k;
import p091v2.C0381v;
import p091v2.G;
import p091v2.I;
import p091v2.V;
import p091v2.W;
import p091v2.a0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class L extends AbstractC0325l {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final A f8087C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long[][] f8088A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public c f8089B;
    public final AbstractC0314a[] u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f8090v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final T[] f8091w;
    public final ArrayList x;
    public final k y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f8092z;

    static {
        C0093s c0093s = new C0093s();
        G g = I.f8912l;
        a0 a0Var = a0.f8942o;
        List list = Collections.EMPTY_LIST;
        a0 a0Var2 = a0.f8942o;
        C0096v c0096v = new C0096v();
        f8087C = new A("MergingMediaSource", new C0095u(c0093s), null, new C0097w(c0096v), D.f2052B, C0099y.f2292a);
    }

    public L(AbstractC0314a... abstractC0314aArr) {
        k kVar = new k();
        this.u = abstractC0314aArr;
        this.y = kVar;
        this.x = new ArrayList(Arrays.asList(abstractC0314aArr));
        this.f8092z = -1;
        this.f8090v = new ArrayList(abstractC0314aArr.length);
        for (int i4 = 0; i4 < abstractC0314aArr.length; i4++) {
            this.f8090v.add(new ArrayList());
        }
        this.f8091w = new T[abstractC0314aArr.length];
        this.f8088A = new long[0][];
        new HashMap();
        r.d(8, "expectedKeys");
        r.d(2, "expectedValuesPerKey");
        new W(C0381v.b(8)).f8934p = new V();
    }

    @Override // p072r0.AbstractC0325l
    public final void A(Object obj, AbstractC0314a abstractC0314a, T t4) {
        Integer num = (Integer) obj;
        if (this.f8089B != null) {
            return;
        }
        if (this.f8092z == -1) {
            this.f8092z = t4.h();
        } else if (t4.h() != this.f8092z) {
            this.f8089B = new c();
            return;
        }
        int length = this.f8088A.length;
        T[] tArr = this.f8091w;
        if (length == 0) {
            this.f8088A = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f8092z, tArr.length);
        }
        ArrayList arrayList = this.x;
        arrayList.remove(abstractC0314a);
        tArr[num.intValue()] = t4;
        if (arrayList.isEmpty()) {
            p(tArr[0]);
        }
    }

    @Override // p072r0.AbstractC0314a
    public final InterfaceC0338z b(B b5, i iVar, long j4) {
        AbstractC0314a[] abstractC0314aArr = this.u;
        int length = abstractC0314aArr.length;
        InterfaceC0338z[] interfaceC0338zArr = new InterfaceC0338z[length];
        T[] tArr = this.f8091w;
        int iB = tArr[0].b(b5.f8058a);
        for (int i4 = 0; i4 < length; i4++) {
            B bA = b5.a(tArr[i4].l(iB));
            interfaceC0338zArr[i4] = abstractC0314aArr[i4].b(bA, iVar, j4 - this.f8088A[iB][i4]);
            ((List) this.f8090v.get(i4)).add(new K(bA, interfaceC0338zArr[i4]));
        }
        return new J(this.y, this.f8088A[iB], interfaceC0338zArr);
    }

    @Override // p072r0.AbstractC0314a
    public final A k() {
        AbstractC0314a[] abstractC0314aArr = this.u;
        return abstractC0314aArr.length > 0 ? abstractC0314aArr[0].k() : f8087C;
    }

    @Override // p072r0.AbstractC0325l, p072r0.AbstractC0314a
    public final void m() throws c {
        c cVar = this.f8089B;
        if (cVar != null) {
            throw cVar;
        }
        super.m();
    }

    @Override // p072r0.AbstractC0314a
    public final void o(z zVar) {
        this.f8265t = zVar;
        this.f8264s = X.G.o(null);
        int i4 = 0;
        while (true) {
            AbstractC0314a[] abstractC0314aArr = this.u;
            if (i4 >= abstractC0314aArr.length) {
                return;
            }
            B(Integer.valueOf(i4), abstractC0314aArr[i4]);
            i4++;
        }
    }

    @Override // p072r0.AbstractC0314a
    public final void q(InterfaceC0338z interfaceC0338z) {
        J j4 = (J) interfaceC0338z;
        int i4 = 0;
        while (true) {
            AbstractC0314a[] abstractC0314aArr = this.u;
            if (i4 >= abstractC0314aArr.length) {
                return;
            }
            List list = (List) this.f8090v.get(i4);
            InterfaceC0338z[] interfaceC0338zArr = j4.f8076k;
            boolean[] zArr = j4.f8077l;
            InterfaceC0338z interfaceC0338z2 = zArr[i4] ? ((i0) interfaceC0338zArr[i4]).f8250k : interfaceC0338zArr[i4];
            for (int i5 = 0; i5 < list.size(); i5++) {
                if (((K) list.get(i5)).f8086b.equals(interfaceC0338z2)) {
                    list.remove(i5);
                    break;
                }
            }
            AbstractC0314a abstractC0314a = abstractC0314aArr[i4];
            InterfaceC0338z[] interfaceC0338zArr2 = j4.f8076k;
            abstractC0314a.q(zArr[i4] ? ((i0) interfaceC0338zArr2[i4]).f8250k : interfaceC0338zArr2[i4]);
            i4++;
        }
    }

    @Override // p072r0.AbstractC0325l, p072r0.AbstractC0314a
    public final void s() {
        super.s();
        Arrays.fill(this.f8091w, (Object) null);
        this.f8092z = -1;
        this.f8089B = null;
        ArrayList arrayList = this.x;
        arrayList.clear();
        Collections.addAll(arrayList, this.u);
    }

    @Override // p072r0.AbstractC0314a
    public final void v(A a4) {
        this.u[0].v(a4);
    }

    @Override // p072r0.AbstractC0325l
    public final B x(Object obj, B b5) {
        int iIntValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.f8090v;
        List list = (List) arrayList.get(iIntValue);
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (((K) list.get(i4)).f8085a.equals(b5)) {
                return ((K) ((List) arrayList.get(0)).get(i4)).f8085a;
            }
        }
        return null;
    }
}
