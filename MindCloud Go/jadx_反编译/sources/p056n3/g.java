package p056n3;

import android.util.Log;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p017d2.j;
import p088u3.C0342a;
import p092v3.d;
import p097w3.e;
import p097w3.h;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7609k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f7610l;

    public /* synthetic */ g(j jVar, int i4) {
        this.f7609k = i4;
        this.f7610l = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List listQ;
        List listQ2;
        List listQ3;
        List listQ4;
        List listQ5;
        e eVar = (e) obj;
        switch (this.f7609k) {
            case 0:
                Throwable thA = e.a(eVar.f9083k);
                j jVar = this.f7610l;
                if (thA != null) {
                    if (thA instanceof d) {
                        d dVar = (d) thA;
                        listQ = f.q(new Object[]{dVar.f7602k, dVar.f7603l, null});
                    } else {
                        listQ = f.q(new String[]{thA.getClass().getSimpleName(), thA.toString(), A2.j.l("Cause: ", thA.getCause(), ", Stacktrace: ", Log.getStackTraceString(thA))});
                    }
                    jVar.V(listQ);
                } else {
                    Object obj2 = eVar.f9083k;
                    jVar.V(d.h((List) (obj2 instanceof p097w3.d ? null : obj2)));
                }
                break;
            case 1:
                Throwable thA2 = e.a(eVar.f9083k);
                j jVar2 = this.f7610l;
                if (thA2 != null) {
                    if (thA2 instanceof d) {
                        d dVar2 = (d) thA2;
                        listQ2 = f.q(new Object[]{dVar2.f7602k, dVar2.f7603l, null});
                    } else {
                        listQ2 = f.q(new String[]{thA2.getClass().getSimpleName(), thA2.toString(), A2.j.l("Cause: ", thA2.getCause(), ", Stacktrace: ", Log.getStackTraceString(thA2))});
                    }
                    jVar2.V(listQ2);
                } else {
                    Object obj3 = eVar.f9083k;
                    jVar2.V(d.h((List) (obj3 instanceof p097w3.d ? null : obj3)));
                }
                break;
            case 2:
                Throwable thA3 = e.a(eVar.f9083k);
                j jVar3 = this.f7610l;
                if (thA3 != null) {
                    if (thA3 instanceof d) {
                        d dVar3 = (d) thA3;
                        listQ3 = f.q(new Object[]{dVar3.f7602k, dVar3.f7603l, null});
                    } else {
                        listQ3 = f.q(new String[]{thA3.getClass().getSimpleName(), thA3.toString(), A2.j.l("Cause: ", thA3.getCause(), ", Stacktrace: ", Log.getStackTraceString(thA3))});
                    }
                    jVar3.V(listQ3);
                } else {
                    Object obj4 = eVar.f9083k;
                    jVar3.V(d.h((List) (obj4 instanceof p097w3.d ? null : obj4)));
                }
                break;
            case 3:
                Throwable thA4 = e.a(eVar.f9083k);
                j jVar4 = this.f7610l;
                if (thA4 != null) {
                    if (thA4 instanceof C0342a) {
                        C0342a c0342a = (C0342a) thA4;
                        listQ4 = f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                    } else {
                        listQ4 = f.q(new String[]{thA4.getClass().getSimpleName(), thA4.toString(), A2.j.l("Cause: ", thA4.getCause(), ", Stacktrace: ", Log.getStackTraceString(thA4))});
                    }
                    jVar4.V(listQ4);
                } else {
                    Object obj5 = eVar.f9083k;
                    if (obj5 instanceof p097w3.d) {
                        obj5 = null;
                    }
                    jVar4.V(d.h((Boolean) obj5));
                }
                break;
            default:
                Throwable thA5 = e.a(eVar.f9083k);
                j jVar5 = this.f7610l;
                if (thA5 != null) {
                    if (thA5 instanceof C0342a) {
                        C0342a c0342a2 = (C0342a) thA5;
                        listQ5 = f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                    } else {
                        listQ5 = f.q(new String[]{thA5.getClass().getSimpleName(), thA5.toString(), A2.j.l("Cause: ", thA5.getCause(), ", Stacktrace: ", Log.getStackTraceString(thA5))});
                    }
                    jVar5.V(listQ5);
                } else {
                    Object obj6 = eVar.f9083k;
                    if (obj6 instanceof p097w3.d) {
                        obj6 = null;
                    }
                    jVar5.V(d.h((String) obj6));
                }
                break;
        }
        return h.f9088a;
    }
}
