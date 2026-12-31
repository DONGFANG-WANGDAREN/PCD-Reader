package D0;

import U.C0093s;
import p104z0.A;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f231b;

    public a(int i4, byte b5) {
        this.f230a = i4;
        switch (i4) {
            case 1:
                this.f231b = new A(35152, 2, "image/png");
                break;
            default:
                this.f231b = new A(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        switch (this.f230a) {
            case 0:
                ((A) this.f231b).a(j4, j5);
                break;
            case 1:
                ((A) this.f231b).a(j4, j5);
                break;
            default:
                this.f231b.a(j4, j5);
                break;
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        switch (this.f230a) {
            case 0:
                return ((A) this.f231b).c(pVar);
            case 1:
                return ((A) this.f231b).c(pVar);
            default:
                return this.f231b.c(pVar);
        }
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) {
        switch (this.f230a) {
            case 0:
                return ((A) this.f231b).d(pVar, c0093s);
            case 1:
                return ((A) this.f231b).d(pVar, c0093s);
            default:
                return this.f231b.d(pVar, c0093s);
        }
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        switch (this.f230a) {
            case 0:
                ((A) this.f231b).e(qVar);
                break;
            case 1:
                ((A) this.f231b).e(qVar);
                break;
            default:
                this.f231b.e(qVar);
                break;
        }
    }

    @Override // p104z0.o
    public final void release() {
        switch (this.f230a) {
            case 0:
            case 1:
                break;
            default:
                this.f231b.release();
                break;
        }
    }

    public a(int i4) {
        this.f230a = 2;
        if ((i4 & 1) != 0) {
            this.f231b = new A(65496, 2, "image/jpeg");
        } else {
            this.f231b = new H0.a();
        }
    }

    private final void f() {
    }

    private final void g() {
    }
}
