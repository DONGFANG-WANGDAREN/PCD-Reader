package z1;

import K3.s;
import android.content.Context;
import io.sentry.protocol.Request;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ g f9418a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p097w3.f f9419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9420c;

    static {
        s.a(h.class).b();
        f9419b = p093w.k.h(f.f9417k);
        f9420c = a.f9400a;
    }

    public static b a(Context context) {
        K3.i.e(context, "context");
        A1.a aVar = (A1.a) f9419b.getValue();
        if (aVar == null) {
            C1.n nVar = C1.n.f219c;
            if (C1.n.f219c == null) {
                ReentrantLock reentrantLock = C1.n.d;
                reentrantLock.lock();
                try {
                    if (C1.n.f219c == null) {
                        C1.k kVar = null;
                        try {
                            p095w1.i iVarB = C1.h.b();
                            if (iVarB != null) {
                                p095w1.i iVar = p095w1.i.f9062p;
                                K3.i.e(iVar, Request.JsonKeys.OTHER);
                                Object value = iVarB.f9066o.getValue();
                                K3.i.d(value, "<get-bigInteger>(...)");
                                Object value2 = iVar.f9066o.getValue();
                                K3.i.d(value2, "<get-bigInteger>(...)");
                                if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                    C1.k kVar2 = new C1.k(context);
                                    if (kVar2.e()) {
                                        kVar = kVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        C1.n.f219c = new C1.n(kVar);
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            aVar = C1.n.f219c;
            K3.i.b(aVar);
        }
        int i4 = n.f9432b;
        b bVar = new b(aVar);
        f9420c.getClass();
        return bVar;
    }
}
