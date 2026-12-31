package K;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0031g extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Iterator f795o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f796p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f797q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ List f799s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ ArrayList f800t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0031g(List list, ArrayList arrayList, p106z3.c cVar) {
        super(2, cVar);
        this.f799s = list;
        this.f800t = arrayList;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        C0031g c0031g = new C0031g(this.f799s, this.f800t, cVar);
        c0031g.f798r = obj;
        return c0031g;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        Iterator it;
        List list;
        A3.a aVar = A3.a.f67k;
        int i4 = this.f797q;
        if (i4 == 0) {
            p095w1.g.n(obj);
            obj = this.f798r;
            it = this.f799s.iterator();
            list = this.f800t;
        } else if (i4 == 1) {
            Object obj2 = this.f796p;
            Iterator it2 = this.f795o;
            List list2 = (List) this.f798r;
            p095w1.g.n(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C0030f(1, null));
                this.f798r = list2;
                this.f795o = it2;
                this.f796p = null;
                this.f797q = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f795o;
            list = (List) this.f798r;
            p095w1.g.n(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        this.f798r = list;
        this.f795o = it;
        this.f796p = obj;
        this.f797q = 1;
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0031g) c(obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
