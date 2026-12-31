package C0;

import U.C0093s;
import X.s;
import p104z0.A;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f196c;

    public a(int i4) {
        this.f194a = i4;
        switch (i4) {
            case 1:
                this.f195b = new s(4);
                this.f196c = new A(-1, -1, "image/webp");
                break;
            default:
                this.f195b = new s(4);
                this.f196c = new A(-1, -1, "image/avif");
                break;
        }
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        switch (this.f194a) {
            case 0:
                this.f196c.a(j4, j5);
                break;
            default:
                this.f196c.a(j4, j5);
                break;
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        switch (this.f194a) {
            case 0:
                l lVar = (l) pVar;
                lVar.a(4, false);
                s sVar = this.f195b;
                sVar.J(4);
                lVar.y(sVar.f2798a, 0, 4, false);
                if (sVar.B() != 1718909296) {
                    return false;
                }
                sVar.J(4);
                lVar.y(sVar.f2798a, 0, 4, false);
                return sVar.B() == ((long) 1635150182);
            default:
                s sVar2 = this.f195b;
                sVar2.J(4);
                l lVar2 = (l) pVar;
                lVar2.y(sVar2.f2798a, 0, 4, false);
                if (sVar2.B() != 1380533830) {
                    return false;
                }
                lVar2.a(4, false);
                sVar2.J(4);
                lVar2.y(sVar2.f2798a, 0, 4, false);
                return sVar2.B() == 1464156752;
        }
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) {
        switch (this.f194a) {
            case 0:
                break;
        }
        return this.f196c.d(pVar, c0093s);
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        switch (this.f194a) {
            case 0:
                this.f196c.e(qVar);
                break;
            default:
                this.f196c.e(qVar);
                break;
        }
    }

    @Override // p104z0.o
    public final void release() {
        int i4 = this.f194a;
    }

    private final void f() {
    }

    private final void g() {
    }
}
