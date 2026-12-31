package p001a0;

import java.util.ArrayDeque;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f3334a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f[] f3337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g[] f3338f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f3340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f3341j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3342k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3343l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3335b = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f3344m = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f3336c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public i(f[] fVarArr, g[] gVarArr) {
        this.f3337e = fVarArr;
        this.g = fVarArr.length;
        for (int i4 = 0; i4 < this.g; i4++) {
            this.f3337e[i4] = f();
        }
        this.f3338f = gVarArr;
        this.f3339h = gVarArr.length;
        for (int i5 = 0; i5 < this.f3339h; i5++) {
            this.f3338f[i5] = g();
        }
        h hVar = new h(this);
        this.f3334a = hVar;
        hVar.start();
    }

    @Override // p001a0.c
    public final void b(long j4) {
        synchronized (this.f3335b) {
            try {
                a.u(this.g == this.f3337e.length || this.f3342k);
                this.f3344m = j4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p001a0.c
    public final Object e() {
        f fVar;
        synchronized (this.f3335b) {
            try {
                d dVar = this.f3341j;
                if (dVar != null) {
                    throw dVar;
                }
                a.u(this.f3340i == null);
                int i4 = this.g;
                if (i4 == 0) {
                    fVar = null;
                } else {
                    f[] fVarArr = this.f3337e;
                    int i5 = i4 - 1;
                    this.g = i5;
                    fVar = fVarArr[i5];
                }
                this.f3340i = fVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public abstract f f();

    @Override // p001a0.c
    public final void flush() {
        synchronized (this.f3335b) {
            try {
                this.f3342k = true;
                f fVar = this.f3340i;
                if (fVar != null) {
                    fVar.e();
                    f[] fVarArr = this.f3337e;
                    int i4 = this.g;
                    this.g = i4 + 1;
                    fVarArr[i4] = fVar;
                    this.f3340i = null;
                }
                while (!this.f3336c.isEmpty()) {
                    f fVar2 = (f) this.f3336c.removeFirst();
                    fVar2.e();
                    f[] fVarArr2 = this.f3337e;
                    int i5 = this.g;
                    this.g = i5 + 1;
                    fVarArr2[i5] = fVar2;
                }
                while (!this.d.isEmpty()) {
                    ((g) this.d.removeFirst()).f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract g g();

    public abstract d h(Throwable th);

    public abstract d i(f fVar, g gVar, boolean z4);

    public final boolean j() {
        boolean z4;
        d dVarH;
        synchronized (this.f3335b) {
            while (!this.f3343l) {
                try {
                    if (!this.f3336c.isEmpty() && this.f3339h > 0) {
                        break;
                    }
                    this.f3335b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f3343l) {
                return false;
            }
            f fVar = (f) this.f3336c.removeFirst();
            g[] gVarArr = this.f3338f;
            int i4 = this.f3339h - 1;
            this.f3339h = i4;
            g gVar = gVarArr[i4];
            boolean z5 = this.f3342k;
            this.f3342k = false;
            if (fVar.d(4)) {
                gVar.b(4);
            } else {
                gVar.f3331m = fVar.f3328q;
                if (fVar.d(134217728)) {
                    gVar.b(134217728);
                }
                long j4 = fVar.f3328q;
                synchronized (this.f3335b) {
                    long j5 = this.f3344m;
                    z4 = j5 == -9223372036854775807L || j4 >= j5;
                }
                if (!z4) {
                    gVar.n = true;
                }
                try {
                    dVarH = i(fVar, gVar, z5);
                } catch (OutOfMemoryError e5) {
                    dVarH = h(e5);
                } catch (RuntimeException e6) {
                    dVarH = h(e6);
                }
                if (dVarH != null) {
                    synchronized (this.f3335b) {
                        this.f3341j = dVarH;
                    }
                    return false;
                }
            }
            synchronized (this.f3335b) {
                try {
                    if (this.f3342k || gVar.n) {
                        gVar.f();
                    } else {
                        this.d.addLast(gVar);
                    }
                    fVar.e();
                    f[] fVarArr = this.f3337e;
                    int i5 = this.g;
                    this.g = i5 + 1;
                    fVarArr[i5] = fVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Override // p001a0.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final g d() {
        synchronized (this.f3335b) {
            try {
                d dVar = this.f3341j;
                if (dVar != null) {
                    throw dVar;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (g) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p001a0.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void a(f fVar) {
        synchronized (this.f3335b) {
            try {
                d dVar = this.f3341j;
                if (dVar != null) {
                    throw dVar;
                }
                a.i(fVar == this.f3340i);
                this.f3336c.addLast(fVar);
                if (!this.f3336c.isEmpty() && this.f3339h > 0) {
                    this.f3335b.notify();
                }
                this.f3340i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(g gVar) {
        synchronized (this.f3335b) {
            gVar.e();
            g[] gVarArr = this.f3338f;
            int i4 = this.f3339h;
            this.f3339h = i4 + 1;
            gVarArr[i4] = gVar;
            if (!this.f3336c.isEmpty() && this.f3339h > 0) {
                this.f3335b.notify();
            }
        }
    }

    @Override // p001a0.c
    public final void release() {
        synchronized (this.f3335b) {
            this.f3343l = true;
            this.f3335b.notify();
        }
        try {
            this.f3334a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
