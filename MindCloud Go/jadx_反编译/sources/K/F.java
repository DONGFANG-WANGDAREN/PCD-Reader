package K;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class F extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f699p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ boolean f700q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ O f701r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f702s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(O o4, int i4, p106z3.c cVar) {
        super(2, cVar);
        this.f701r = o4;
        this.f702s = i4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        F f3 = new F(this.f701r, this.f702s, cVar);
        f3.f700q = ((Boolean) obj).booleanValue();
        return f3;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    @Override // B3.a
    public final Object f(Object obj) {
        boolean z4;
        Object obj2;
        int iIntValue;
        int iHashCode;
        A3.a aVar = A3.a.f67k;
        int i4 = this.f699p;
        O o4 = this.f701r;
        if (i4 == 0) {
            p095w1.g.n(obj);
            z4 = this.f700q;
            this.f700q = z4;
            this.f699p = 1;
            obj = o4.i(this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i4 == 1) {
            z4 = this.f700q;
            p095w1.g.n(obj);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f698o;
            p095w1.g.n(obj);
        }
        iIntValue = ((Number) obj).intValue();
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C0027c(iHashCode, iIntValue, obj2);
        if (z4) {
            j0 j0VarG = o4.g();
            this.f698o = obj;
            this.f699p = 2;
            Integer numA = j0VarG.a();
            if (numA != aVar) {
                obj2 = obj;
                obj = numA;
                iIntValue = ((Number) obj).intValue();
            }
            return aVar;
        }
        obj2 = obj;
        iIntValue = this.f702s;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C0027c(iHashCode, iIntValue, obj2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((F) c(bool, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
