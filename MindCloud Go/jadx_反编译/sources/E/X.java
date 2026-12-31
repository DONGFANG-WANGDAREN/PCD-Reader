package E;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class X extends W {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p093w.b f276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p093w.b f277t;
    public p093w.b u;

    public X(h0 h0Var, WindowInsets windowInsets) {
        super(h0Var, windowInsets);
        this.f276s = null;
        this.f277t = null;
        this.u = null;
    }

    @Override // E.d0
    public p093w.b i() {
        if (this.f277t == null) {
            this.f277t = p093w.b.c(this.f267c.getMandatorySystemGestureInsets());
        }
        return this.f277t;
    }

    @Override // E.d0
    public p093w.b k() {
        if (this.f276s == null) {
            this.f276s = p093w.b.c(this.f267c.getSystemGestureInsets());
        }
        return this.f276s;
    }

    @Override // E.d0
    public p093w.b m() {
        if (this.u == null) {
            this.u = p093w.b.c(this.f267c.getTappableElementInsets());
        }
        return this.u;
    }

    @Override // E.U, E.d0
    public h0 p(int i4, int i5, int i6, int i7) {
        return h0.c(this.f267c.inset(i4, i5, i6, i7), null);
    }

    @Override // E.V, E.d0
    public void w(p093w.b bVar) {
    }
}
