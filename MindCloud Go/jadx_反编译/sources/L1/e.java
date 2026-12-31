package L1;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p006b0.f0;
import p017d2.t;
import p017d2.u;
import p017d2.x;
import p021e2.s;
import p053n0.K;

/* JADX INFO: loaded from: classes.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p060o2.a f925c;
    public final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f927f;
    public K1.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f928h;

    public e(Context context, j jVar) {
        int iNextInt;
        this.f923a = context;
        int i4 = p069q2.b.f8025a;
        this.f925c = new p060o2.a(context, p060o2.a.f7754i, p013c2.b.f4522a, p013c2.e.f4524b);
        this.f927f = jVar;
        this.d = new n(context, jVar);
        synchronized (this) {
            iNextInt = new SecureRandom().nextInt(65536);
        }
        this.f926e = iNextInt;
        this.f924b = new d(this, jVar, context);
    }

    public static LocationRequest g(j jVar) {
        long j4;
        float f3;
        int i4;
        long j5;
        long jMin;
        long j6;
        int i5 = 104;
        if (Build.VERSION.SDK_INT >= 33) {
            s.a("intervalMillis must be greater than or equal to 0", 0 >= 0);
            if (jVar != null) {
                long j7 = jVar.f942c;
                j4 = -1;
                int iA = M.i.a(jVar.f940a);
                if (iA == 0) {
                    i5 = 105;
                } else if (iA != 1) {
                    i5 = iA != 2 ? 100 : 102;
                }
                p069q2.j.a(i5);
                s.a("intervalMillis must be greater than or equal to 0", j7 >= 0);
                s.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", j7 == -1 || j7 >= 0);
                float f5 = jVar.f941b;
                s.a("minUpdateDistanceMeters must be greater than or equal to 0", f5 >= 0.0f);
                f3 = f5;
                j5 = j7;
                i4 = i5;
                jMin = j5;
            } else {
                j4 = -1;
                f3 = 0.0f;
                i4 = 102;
                j5 = 0;
                jMin = -1;
            }
            if (jMin == j4) {
                j6 = j5;
            } else {
                if (i4 != 105) {
                    jMin = Math.min(jMin, j5);
                }
                j6 = jMin;
            }
            return new LocationRequest(i4, j5, j6, Math.max(0L, j5), Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, f3, true, j4 == j4 ? j5 : j4, 0, 0, false, new WorkSource(null), null);
        }
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
        if (jVar == null) {
            return locationRequest;
        }
        long j8 = jVar.f942c;
        int iA2 = M.i.a(jVar.f940a);
        if (iA2 == 0) {
            i5 = 105;
        } else if (iA2 != 1) {
            i5 = iA2 != 2 ? 100 : 102;
        }
        p069q2.j.a(i5);
        locationRequest.f4610k = i5;
        s.a("intervalMillis must be greater than or equal to 0", j8 >= 0);
        long j9 = locationRequest.f4612m;
        long j10 = locationRequest.f4611l;
        if (j9 == j10 / 6) {
            locationRequest.f4612m = j8 / 6;
        }
        if (locationRequest.f4617s == j10) {
            locationRequest.f4617s = j8;
        }
        locationRequest.f4611l = j8;
        long j11 = j8 / 2;
        Object[] objArr = {Long.valueOf(j11)};
        if (!(j11 >= 0)) {
            throw new IllegalArgumentException(String.format("illegal fastest interval: %d", objArr));
        }
        locationRequest.f4612m = j11;
        float f6 = jVar.f941b;
        if (f6 >= 0.0f) {
            locationRequest.f4615q = f6;
            return locationRequest;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(f6).length() + 22);
        sb.append("invalid displacement: ");
        sb.append(f6);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // L1.h
    public final boolean a(int i4, int i5) {
        if (i4 == this.f926e) {
            if (i5 == -1) {
                j jVar = this.f927f;
                if (jVar != null && this.f928h != null && this.g != null) {
                    h(jVar);
                    return true;
                }
            } else {
                K1.a aVar = this.g;
                if (aVar != null) {
                    aVar.onError(3);
                }
            }
        }
        return false;
    }

    @Override // L1.h
    public final void c(J1.f fVar, J1.f fVar2) {
        p060o2.a aVar = this.f925c;
        aVar.getClass();
        F2.e eVar = new F2.e();
        eVar.f424b = true;
        eVar.d = K.f7380k;
        eVar.f425c = 2414;
        p084t2.i iVarC = aVar.c(0, eVar.h());
        E0.a aVar2 = new E0.a(3, fVar);
        iVarC.getClass();
        p040j2.a aVar3 = p084t2.e.f8526a;
        p084t2.g gVar = new p084t2.g((Executor) aVar3, aVar2);
        p032h0.f fVar3 = iVarC.f8532b;
        fVar3.f(gVar);
        iVarC.f();
        fVar3.f(new p084t2.g((Executor) aVar3, (p084t2.b) new E0.a(4, fVar2)));
        iVarC.f();
    }

    @Override // L1.h
    public final void d() {
        n nVar = this.d;
        LocationManager locationManager = nVar.f948b;
        if (nVar.f949c != null && locationManager != null) {
            locationManager.removeNmeaListener(nVar.d);
            locationManager.unregisterGnssStatusCallback(nVar.f950e);
            nVar.f954j = false;
        }
        this.f925c.d(this.f924b);
    }

    @Override // L1.h
    public final void e(C1.l lVar) {
        int i4 = p069q2.b.f8025a;
        p060o2.a aVar = new p060o2.a(this.f923a, p060o2.a.f7754i, p013c2.b.f4522a, p013c2.e.f4524b);
        p069q2.c cVar = new p069q2.c(new ArrayList(), false, false);
        F2.e eVar = new F2.e();
        eVar.f424b = true;
        eVar.d = new p030g3.n(20, cVar);
        eVar.f425c = 2426;
        p084t2.i iVarC = aVar.c(0, eVar.h());
        E0.a aVar2 = new E0.a(1, lVar);
        iVarC.getClass();
        iVarC.f8532b.f(new p084t2.g((Executor) p084t2.e.f8526a, (p084t2.a) aVar2));
        iVarC.f();
    }

    @Override // L1.h
    public final void f(Activity activity, o oVar, K1.a aVar) {
        this.f928h = oVar;
        this.g = aVar;
        LocationRequest locationRequestG = g(this.f927f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(locationRequestG);
        p069q2.c cVar = new p069q2.c(arrayList, false, false);
        int i4 = p069q2.b.f8025a;
        p060o2.a aVar2 = new p060o2.a(this.f923a, p060o2.a.f7754i, p013c2.b.f4522a, p013c2.e.f4524b);
        F2.e eVar = new F2.e();
        eVar.f424b = true;
        eVar.d = new p030g3.n(20, cVar);
        eVar.f425c = 2426;
        p084t2.i iVarC = aVar2.c(0, eVar.h());
        E0.a aVar3 = new E0.a(2, this);
        iVarC.getClass();
        p040j2.a aVar4 = p084t2.e.f8526a;
        p084t2.g gVar = new p084t2.g((Executor) aVar4, aVar3);
        p032h0.f fVar = iVarC.f8532b;
        fVar.f(gVar);
        iVarC.f();
        fVar.f(new p084t2.g(aVar4, new c(this, activity, aVar)));
        iVarC.f();
    }

    public final void h(j jVar) {
        LocationRequest locationRequestG = g(jVar);
        this.d.b();
        p060o2.a aVar = this.f925c;
        d dVar = this.f924b;
        Looper mainLooper = Looper.getMainLooper();
        aVar.getClass();
        if (mainLooper == null) {
            mainLooper = Looper.myLooper();
            s.e(mainLooper, "invalid null looper");
        }
        String simpleName = d.class.getSimpleName();
        s.e(dVar, "Listener must not be null");
        O.f fVar = new O.f(mainLooper, dVar, simpleName);
        p032h0.f fVar2 = new p032h0.f();
        fVar2.f5787m = aVar;
        fVar2.f5785k = true;
        fVar2.f5786l = fVar;
        p053n0.n nVar = new p053n0.n(fVar2, locationRequestG);
        f0 f0Var = new f0();
        f0Var.f4220b = nVar;
        f0Var.f4221c = fVar2;
        f0Var.d = fVar;
        f0Var.f4219a = 2436;
        p017d2.g gVar = (p017d2.g) fVar.f1313c;
        s.e(gVar, "Key must not be null");
        O.f fVar3 = (O.f) f0Var.d;
        int i4 = f0Var.f4219a;
        p017d2.j jVar2 = new p017d2.j(f0Var, fVar3, i4);
        p004a3.b bVar = new p004a3.b(f0Var, gVar);
        s.e((p017d2.g) fVar3.f1313c, "Listener has already been released.");
        p017d2.d dVar2 = aVar.f4531h;
        dVar2.getClass();
        p084t2.d dVar3 = new p084t2.d();
        dVar2.e(dVar3, i4, aVar);
        t tVar = new t(new x(new u(jVar2, bVar), dVar3), dVar2.f4958s.get(), aVar);
        p052m2.f fVar4 = dVar2.f4961w;
        fVar4.sendMessage(fVar4.obtainMessage(8, tVar));
    }
}
