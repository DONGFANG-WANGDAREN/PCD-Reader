package M;

import K.C0028d;
import K.O;
import K.T;
import K.U;
import U3.InterfaceC0119t;
import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements N3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f1190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0119t f1191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1192c = new Object();
    public volatile N.d d;

    public b(Function1 function1, InterfaceC0119t interfaceC0119t) {
        this.f1190a = function1;
        this.f1191b = interfaceC0119t;
    }

    @Override // N3.a
    public final Object getValue(Object obj, R3.d dVar) {
        N.d dVar2;
        Context context = (Context) obj;
        K3.i.e(context, "thisRef");
        K3.i.e(dVar, "property");
        N.d dVar3 = this.d;
        if (dVar3 != null) {
            return dVar3;
        }
        synchronized (this.f1192c) {
            try {
                if (this.d == null) {
                    Context applicationContext = context.getApplicationContext();
                    Function1 function1 = this.f1190a;
                    K3.i.d(applicationContext, "applicationContext");
                    List list = (List) function1.invoke(applicationContext);
                    InterfaceC0119t interfaceC0119t = this.f1191b;
                    T t4 = new T(applicationContext, this);
                    K3.i.e(list, "migrations");
                    this.d = new N.d(new N.d(new O(new U(new T(2, t4)), p092v3.d.h(new C0028d(list, null)), new p008b2.g(5), interfaceC0119t)));
                }
                dVar2 = this.d;
                K3.i.b(dVar2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar2;
    }
}
