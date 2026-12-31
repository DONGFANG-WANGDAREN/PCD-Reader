package B3;

import K3.i;
import K3.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends c implements K3.g {
    public final int n;

    public h(int i4, p106z3.c cVar) {
        super(cVar);
        this.n = i4;
    }

    @Override // K3.g
    public final int getArity() {
        return this.n;
    }

    @Override // B3.a
    public final String toString() {
        if (this.f182k != null) {
            return super.toString();
        }
        s.f901a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        i.d(string, "renderLambdaToString(...)");
        return string;
    }
}
