package K;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class D extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Throwable f686o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f687p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ boolean f688q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ O f689r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f690s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(O o4, int i4, p106z3.c cVar) {
        super(2, cVar);
        this.f689r = o4;
        this.f690s = i4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        D d = new D(this.f689r, this.f690s, cVar);
        d.f688q = ((Boolean) obj).booleanValue();
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    @Override // B3.a
    public final Object f(Object obj) {
        Throwable th;
        int iIntValue;
        ?? r4;
        ?? r5;
        k0 k0Var;
        ?? r6;
        A3.a aVar = A3.a.f67k;
        ?? r7 = this.f687p;
        O o4 = this.f689r;
        try {
            if (r7 == 0) {
                p095w1.g.n(obj);
                boolean z4 = this.f688q;
                this.f688q = z4;
                this.f687p = 1;
                obj = O.f(o4, z4, this);
                r7 = z4;
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (r7 != 1) {
                    if (r7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z5 = this.f688q;
                    th = this.f686o;
                    p095w1.g.n(obj);
                    r5 = z5;
                    iIntValue = ((Number) obj).intValue();
                    r4 = r5;
                    c0 c0Var = new c0(th, iIntValue);
                    r6 = r4;
                    k0Var = c0Var;
                    return new p097w3.c(k0Var, Boolean.valueOf((boolean) r6));
                }
                boolean z6 = this.f688q;
                p095w1.g.n(obj);
                r7 = z6;
            }
            k0Var = (k0) obj;
            r6 = r7;
        } catch (Throwable th2) {
            if (r7 != 0) {
                j0 j0VarG = o4.g();
                this.f686o = th2;
                this.f688q = r7;
                this.f687p = 2;
                Integer numA = j0VarG.a();
                if (numA != aVar) {
                    r5 = r7;
                    th = th2;
                    obj = numA;
                }
                return aVar;
            }
            ?? r8 = r7;
            th = th2;
            iIntValue = this.f690s;
            r4 = r8 == true ? 1 : 0;
        }
        return new p097w3.c(k0Var, Boolean.valueOf((boolean) r6));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((D) c(bool, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
