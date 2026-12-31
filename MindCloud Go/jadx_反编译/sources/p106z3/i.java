package p106z3;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f9439k = new i();

    @Override // p106z3.h
    public final f c(g gVar) {
        K3.i.e(gVar, "key");
        return null;
    }

    @Override // p106z3.h
    public final h f(g gVar) {
        K3.i.e(gVar, "key");
        return this;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p106z3.h
    public final h l(h hVar) {
        K3.i.e(hVar, "context");
        return hVar;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // p106z3.h
    public final Object i(Object obj, Function2 function2) {
        return obj;
    }
}
