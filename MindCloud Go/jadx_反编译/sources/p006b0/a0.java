package p006b0;

import android.util.Pair;
import java.io.IOException;
import p027g0.f;
import p058o0.g;
import p072r0.B;
import p072r0.C0332t;
import p072r0.H;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements H, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f4151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f4152b;

    public a0(d0 d0Var, c0 c0Var) {
        this.f4152b = d0Var;
        this.f4151a = c0Var;
    }

    @Override // p072r0.H
    public final void C(int i4, B b5, g gVar) {
        Pair pairA = a(i4, b5);
        if (pairA != null) {
            this.f4152b.f4182i.c(new X(this, pairA, gVar, 1));
        }
    }

    public final Pair a(int i4, B b5) {
        B bA;
        c0 c0Var = this.f4151a;
        B b6 = null;
        if (b5 != null) {
            int i5 = 0;
            while (true) {
                if (i5 >= c0Var.f4170c.size()) {
                    bA = null;
                    break;
                }
                if (((B) c0Var.f4170c.get(i5)).d == b5.d) {
                    Object obj = b5.f8058a;
                    Object obj2 = c0Var.f4169b;
                    int i6 = k0.f4253k;
                    bA = b5.a(Pair.create(obj2, obj));
                    break;
                }
                i5++;
            }
            if (bA == null) {
                return null;
            }
            b6 = bA;
        }
        return Pair.create(Integer.valueOf(i4 + c0Var.d), b6);
    }

    @Override // p072r0.H
    public final void e(int i4, B b5, final C0332t c0332t, final g gVar, final IOException iOException, final boolean z4) {
        final Pair pairA = a(i4, b5);
        if (pairA != null) {
            this.f4152b.f4182i.c(new Runnable() { // from class: b0.Z
                @Override // java.lang.Runnable
                public final void run() {
                    p011c0.f fVar = this.f4132k.f4152b.f4181h;
                    Pair pair = pairA;
                    fVar.e(((Integer) pair.first).intValue(), (B) pair.second, c0332t, gVar, iOException, z4);
                }
            });
        }
    }

    @Override // p072r0.H
    public final void f(int i4, B b5, C0332t c0332t, g gVar) {
        Pair pairA = a(i4, b5);
        if (pairA != null) {
            this.f4152b.f4182i.c(new Y(this, pairA, c0332t, gVar, 1));
        }
    }

    @Override // p072r0.H
    public final void h(int i4, B b5, g gVar) {
        Pair pairA = a(i4, b5);
        if (pairA != null) {
            this.f4152b.f4182i.c(new X(this, pairA, gVar, 0));
        }
    }

    @Override // p072r0.H
    public final void o(int i4, B b5, C0332t c0332t, g gVar) {
        Pair pairA = a(i4, b5);
        if (pairA != null) {
            this.f4152b.f4182i.c(new Y(this, pairA, c0332t, gVar, 0));
        }
    }

    @Override // p072r0.H
    public final void y(int i4, B b5, C0332t c0332t, g gVar, int i5) {
        Pair pairA = a(i4, b5);
        if (pairA != null) {
            this.f4152b.f4182i.c(new L2.B(this, pairA, c0332t, gVar, i5));
        }
    }
}
