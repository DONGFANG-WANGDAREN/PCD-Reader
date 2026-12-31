package p091v2;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class J extends AbstractC0376p implements Serializable {
    public final transient f0 n;

    public J(f0 f0Var, int i4) {
        this.n = f0Var;
    }

    @Override // p091v2.AbstractC0375o
    public final boolean b(Object obj) {
        return obj != null && super.b(obj);
    }

    @Override // p091v2.AbstractC0375o
    public final Map c() {
        throw new AssertionError("should never be called");
    }

    @Override // p091v2.AbstractC0375o
    public final Set d() {
        throw new AssertionError("unreachable");
    }

    @Override // p091v2.AbstractC0375o
    public final Set e() {
        return this.n.keySet();
    }

    @Override // p091v2.AbstractC0375o
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public f0 a() {
        return this.n;
    }

    public final I g(Object obj) {
        I i4 = (I) this.n.get(obj);
        if (i4 != null) {
            return i4;
        }
        G g = I.f8912l;
        return a0.f8942o;
    }
}
