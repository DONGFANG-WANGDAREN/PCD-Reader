package Z;

import X.G;
import android.os.SystemClock;
import java.util.ArrayList;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3211l = new ArrayList(1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3212m;
    public k n;

    public c(boolean z4) {
        this.f3210k = z4;
    }

    public final void a(int i4) {
        k kVar = this.n;
        String str = G.f2730a;
        for (int i5 = 0; i5 < this.f3212m; i5++) {
            z zVar = (z) this.f3211l.get(i5);
            boolean z4 = this.f3210k;
            v0.g gVar = (v0.g) zVar;
            synchronized (gVar) {
                a0 a0Var = v0.g.f8847p;
                if (z4 && (kVar.f3234h & 8) != 8) {
                    gVar.f8859i += (long) i4;
                }
            }
        }
    }

    public final void b() {
        k kVar = this.n;
        String str = G.f2730a;
        for (int i4 = 0; i4 < this.f3212m; i4++) {
            z zVar = (z) this.f3211l.get(i4);
            boolean z4 = this.f3210k;
            v0.g gVar = (v0.g) zVar;
            synchronized (gVar) {
                try {
                    a0 a0Var = v0.g.f8847p;
                    if (z4 && (kVar.f3234h & 8) != 8) {
                        p000a.a.u(gVar.g > 0);
                        gVar.d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i5 = (int) (jElapsedRealtime - gVar.f8858h);
                        gVar.f8860j += (long) i5;
                        long j4 = gVar.f8861k;
                        long j5 = gVar.f8859i;
                        gVar.f8861k = j4 + j5;
                        if (i5 > 0) {
                            gVar.f8857f.a((j5 * 8000.0f) / i5, (int) Math.sqrt(j5));
                            if (gVar.f8860j >= 2000 || gVar.f8861k >= 524288) {
                                gVar.f8862l = (long) gVar.f8857f.b();
                            }
                            gVar.b(i5, gVar.f8859i, gVar.f8862l);
                            gVar.f8858h = jElapsedRealtime;
                            gVar.f8859i = 0L;
                        }
                        gVar.g--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.n = null;
    }

    public final void e() {
        for (int i4 = 0; i4 < this.f3212m; i4++) {
            ((z) this.f3211l.get(i4)).getClass();
        }
    }

    public final void f(k kVar) {
        this.n = kVar;
        for (int i4 = 0; i4 < this.f3212m; i4++) {
            z zVar = (z) this.f3211l.get(i4);
            boolean z4 = this.f3210k;
            v0.g gVar = (v0.g) zVar;
            synchronized (gVar) {
                try {
                    a0 a0Var = v0.g.f8847p;
                    if (z4 && (kVar.f3234h & 8) != 8) {
                        if (gVar.g == 0) {
                            gVar.d.getClass();
                            gVar.f8858h = SystemClock.elapsedRealtime();
                        }
                        gVar.g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // Z.h
    public final void r(z zVar) {
        zVar.getClass();
        ArrayList arrayList = this.f3211l;
        if (arrayList.contains(zVar)) {
            return;
        }
        arrayList.add(zVar);
        this.f3212m++;
    }
}
