package N;

import K.InterfaceC0032h;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC0032h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0032h f1249a;

    public d(InterfaceC0032h interfaceC0032h) {
        this.f1249a = interfaceC0032h;
    }

    @Override // K.InterfaceC0032h
    public final Object a(Function2 function2, B3.h hVar) {
        return this.f1249a.a(new c(function2, null), hVar);
    }

    @Override // K.InterfaceC0032h
    public final X3.d getData() {
        return this.f1249a.getData();
    }
}
