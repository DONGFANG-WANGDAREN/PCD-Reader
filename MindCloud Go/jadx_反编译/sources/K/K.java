package K;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class K extends K3.j implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O f718k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(O o4) {
        super(1);
        this.f718k = o4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        O o4 = this.f718k;
        p097w3.f fVar = o4.f738j;
        if (th != null) {
            o4.f736h.p(new a0(th));
        }
        if (fVar.a()) {
            ((X) fVar.getValue()).close();
        }
        return p097w3.h.f9088a;
    }
}
