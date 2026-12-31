package U3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: U3.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0116p implements Function2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2392k;

    public /* synthetic */ C0116p(int i4) {
        this.f2392k = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        p106z3.b bVar;
        switch (this.f2392k) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                return ((p106z3.h) obj).l((p106z3.f) obj2);
            case 2:
                return ((p106z3.h) obj).l((p106z3.f) obj2);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 4:
                p106z3.f fVar = (p106z3.f) obj2;
                if (!(fVar instanceof e0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? fVar : Integer.valueOf(iIntValue + 1);
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                e0 e0Var = (e0) obj;
                p106z3.f fVar2 = (p106z3.f) obj2;
                if (e0Var != null) {
                    return e0Var;
                }
                if (fVar2 instanceof e0) {
                    return (e0) fVar2;
                }
                return null;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return (Z3.v) obj;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) obj;
                p106z3.f fVar3 = (p106z3.f) obj2;
                K3.i.e(str, "acc");
                K3.i.e(fVar3, "element");
                if (str.length() == 0) {
                    return fVar3.toString();
                }
                return str + ", " + fVar3;
            default:
                p106z3.h hVar = (p106z3.h) obj;
                p106z3.f fVar4 = (p106z3.f) obj2;
                K3.i.e(hVar, "acc");
                K3.i.e(fVar4, "element");
                p106z3.h hVarF = hVar.f(fVar4.getKey());
                p106z3.i iVar = p106z3.i.f9439k;
                if (hVarF == iVar) {
                    return fVar4;
                }
                p106z3.d dVar = p106z3.d.f9438k;
                p106z3.e eVar = (p106z3.e) hVarF.c(dVar);
                if (eVar == null) {
                    bVar = new p106z3.b(hVarF, fVar4);
                } else {
                    p106z3.h hVarF2 = hVarF.f(dVar);
                    if (hVarF2 == iVar) {
                        return new p106z3.b(fVar4, eVar);
                    }
                    bVar = new p106z3.b(new p106z3.b(hVarF2, fVar4), eVar);
                }
                return bVar;
        }
    }
}
