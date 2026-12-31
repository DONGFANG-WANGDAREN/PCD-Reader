package V3;

import K3.i;
import U3.B;
import U3.C0118s;
import U3.InterfaceC0124y;
import U3.O;
import U3.r;
import Z3.n;
import android.os.Handler;
import android.os.Looper;
import b4.e;
import java.util.concurrent.CancellationException;
import p106z3.h;

/* JADX INFO: loaded from: classes.dex */
public final class c extends r implements InterfaceC0124y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f2499m;
    public final boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f2500o;

    public c(Handler handler, boolean z4) {
        this.f2499m = handler;
        this.n = z4;
        this.f2500o = z4 ? this : new c(handler, true);
    }

    @Override // U3.r
    public final void d(h hVar, Runnable runnable) {
        if (this.f2499m.post(runnable)) {
            return;
        }
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        O o4 = (O) hVar.c(C0118s.f2397l);
        if (o4 != null) {
            o4.b(cancellationException);
        }
        e eVar = B.f2342a;
        b4.d.f4387m.d(hVar, runnable);
    }

    @Override // U3.r
    public final boolean e(h hVar) {
        return (this.n && i.a(Looper.myLooper(), this.f2499m.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f2499m == this.f2499m && cVar.n == this.n;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2499m) ^ (this.n ? 1231 : 1237);
    }

    @Override // U3.r
    public final String toString() {
        c cVar;
        String str;
        e eVar = B.f2342a;
        c cVar2 = n.f3308a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f2500o;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f2499m.toString();
        return this.n ? p066q.a.c(string, ".immediate") : string;
    }
}
