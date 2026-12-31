package E;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p093w.b[] f261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect[][] f262c;
    public final Rect[][] d;

    public T() {
        this(new h0());
    }

    public final void a() {
        p093w.b[] bVarArr = this.f261b;
        if (bVarArr != null) {
            p093w.b bVarH = bVarArr[0];
            p093w.b bVarH2 = bVarArr[1];
            h0 h0Var = this.f260a;
            if (bVarH2 == null) {
                bVarH2 = h0Var.f298a.h(2);
            }
            if (bVarH == null) {
                bVarH = h0Var.f298a.h(1);
            }
            h(p093w.b.a(bVarH, bVarH2));
            p093w.b bVar = this.f261b[p000a.a.R(16)];
            if (bVar != null) {
                g(bVar);
            }
            p093w.b bVar2 = this.f261b[p000a.a.R(32)];
            if (bVar2 != null) {
                e(bVar2);
            }
            p093w.b bVar3 = this.f261b[p000a.a.R(64)];
            if (bVar3 != null) {
                i(bVar3);
            }
        }
    }

    public abstract h0 b();

    public void c(h0 h0Var) {
        for (int i4 = 1; i4 <= 512; i4 <<= 1) {
            List<Rect> listE = h0Var.f298a.e(i4);
            int iR = p000a.a.R(i4);
            this.f262c[iR] = (Rect[]) listE.toArray(new Rect[listE.size()]);
            if (i4 != 8) {
                List<Rect> listF = h0Var.f298a.f(i4);
                this.d[iR] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            }
        }
    }

    public void d(int i4, p093w.b bVar) {
        if (this.f261b == null) {
            this.f261b = new p093w.b[10];
        }
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            if ((i4 & i5) != 0) {
                this.f261b[p000a.a.R(i5)] = bVar;
            }
        }
    }

    public abstract void f(p093w.b bVar);

    public abstract void h(p093w.b bVar);

    public T(h0 h0Var) {
        this.f262c = new Rect[10][];
        this.d = new Rect[10][];
        this.f260a = h0Var;
        c(h0Var);
    }

    public void e(p093w.b bVar) {
    }

    public void g(p093w.b bVar) {
    }

    public void i(p093w.b bVar) {
    }
}
