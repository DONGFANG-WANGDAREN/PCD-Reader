package h3;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f5970a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1.i f5971b;

    public g(C1.i iVar) {
        this.f5971b = iVar;
    }

    public final void a() {
        if (this.f5970a.getAndSet(true)) {
            return;
        }
        C1.i iVar = this.f5971b;
        if (((AtomicReference) iVar.f206m).get() != this) {
            return;
        }
        C1.i iVar2 = (C1.i) iVar.n;
        ((f) iVar2.f205l).d((String) iVar2.f206m, null);
    }

    public final void b(String str, String str2, Object obj) {
        if (this.f5970a.get()) {
            return;
        }
        C1.i iVar = this.f5971b;
        if (((AtomicReference) iVar.f206m).get() != this) {
            return;
        }
        C1.i iVar2 = (C1.i) iVar.n;
        ((f) iVar2.f205l).d((String) iVar2.f206m, ((q) iVar2.n).c(str, str2, obj));
    }

    public final void c(Object obj) {
        if (this.f5970a.get()) {
            return;
        }
        C1.i iVar = this.f5971b;
        if (((AtomicReference) iVar.f206m).get() != this) {
            return;
        }
        C1.i iVar2 = (C1.i) iVar.n;
        ((f) iVar2.f205l).d((String) iVar2.f206m, ((q) iVar2.n).a(obj));
    }
}
