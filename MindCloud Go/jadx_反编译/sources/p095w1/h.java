package p095w1;

import A2.j;
import K3.i;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9060c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f9061e;

    public h(Object obj, int i4, a aVar) {
        i.e(obj, "value");
        j.n(i4, "verificationMode");
        this.f9060c = obj;
        this.d = i4;
        this.f9061e = aVar;
    }

    @Override // p095w1.g
    public final Object d() {
        return this.f9060c;
    }

    @Override // p095w1.g
    public final g l(String str, Function1 function1) {
        Object obj = this.f9060c;
        return ((Boolean) function1.invoke(obj)).booleanValue() ? this : new f(obj, str, this.f9061e, this.d);
    }
}
