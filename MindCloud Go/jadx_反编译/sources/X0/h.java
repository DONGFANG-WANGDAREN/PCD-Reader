package X0;

import C1.l;
import W0.i;
import X.G;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements W0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f2903a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f2904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f2905c;
    public g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2907f;
    public long g;

    public h() {
        for (int i4 = 0; i4 < 10; i4++) {
            this.f2903a.add(new g(1));
        }
        this.f2904b = new ArrayDeque();
        for (int i5 = 0; i5 < 2; i5++) {
            ArrayDeque arrayDeque = this.f2904b;
            E0.a aVar = new E0.a(8, this);
            W0.c cVar = new W0.c();
            cVar.f2571r = aVar;
            arrayDeque.add(cVar);
        }
        this.f2905c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    @Override // p001a0.c
    public final void a(i iVar) {
        p000a.a.i(iVar == this.d);
        g gVar = (g) iVar;
        if (gVar.d(4)) {
            long j4 = this.f2907f;
            this.f2907f = 1 + j4;
            gVar.u = j4;
            this.f2905c.add(gVar);
        } else {
            long j5 = gVar.f3328q;
            if (j5 != Long.MIN_VALUE) {
                long j6 = this.g;
                if (j6 == -9223372036854775807L || j5 >= j6) {
                    long j7 = this.f2907f;
                    this.f2907f = 1 + j7;
                    gVar.u = j7;
                    this.f2905c.add(gVar);
                } else {
                    gVar.e();
                    this.f2903a.add(gVar);
                }
            } else {
                long j8 = this.f2907f;
                this.f2907f = 1 + j8;
                gVar.u = j8;
                this.f2905c.add(gVar);
            }
        }
        this.d = null;
    }

    @Override // p001a0.c
    public final void b(long j4) {
        this.g = j4;
    }

    @Override // W0.e
    public final void c(long j4) {
        this.f2906e = j4;
    }

    @Override // p001a0.c
    public final Object e() {
        p000a.a.u(this.d == null);
        ArrayDeque arrayDeque = this.f2903a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        g gVar = (g) arrayDeque.pollFirst();
        this.d = gVar;
        return gVar;
    }

    public abstract l f();

    @Override // p001a0.c
    public void flush() {
        ArrayDeque arrayDeque;
        this.f2907f = 0L;
        this.f2906e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.f2905c;
            boolean zIsEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.f2903a;
            if (zIsEmpty) {
                break;
            }
            g gVar = (g) arrayDeque2.poll();
            String str = G.f2730a;
            gVar.e();
            arrayDeque.add(gVar);
        }
        g gVar2 = this.d;
        if (gVar2 != null) {
            gVar2.e();
            arrayDeque.add(gVar2);
            this.d = null;
        }
    }

    public abstract void g(g gVar);

    @Override // p001a0.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public W0.c d() {
        ArrayDeque arrayDeque = this.f2904b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.f2905c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            g gVar = (g) arrayDeque2.peek();
            String str = G.f2730a;
            if (gVar.f3328q > this.f2906e) {
                return null;
            }
            g gVar2 = (g) arrayDeque2.poll();
            boolean zD = gVar2.d(4);
            ArrayDeque arrayDeque3 = this.f2903a;
            if (zD) {
                W0.c cVar = (W0.c) arrayDeque.pollFirst();
                cVar.b(4);
                gVar2.e();
                arrayDeque3.add(gVar2);
                return cVar;
            }
            g(gVar2);
            if (i()) {
                l lVarF = f();
                W0.c cVar2 = (W0.c) arrayDeque.pollFirst();
                long j4 = gVar2.f3328q;
                cVar2.f3331m = j4;
                cVar2.f2568o = lVarF;
                cVar2.f2569p = j4;
                gVar2.e();
                arrayDeque3.add(gVar2);
                return cVar2;
            }
            gVar2.e();
            arrayDeque3.add(gVar2);
        }
    }

    public abstract boolean i();

    @Override // p001a0.c
    public void release() {
    }
}
