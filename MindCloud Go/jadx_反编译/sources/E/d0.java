package E;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f290b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f291a;

    static {
        T m4;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 36) {
            m4 = new S();
        } else if (i4 >= 35) {
            m4 = new Q();
        } else if (i4 >= 34) {
            m4 = new P();
        } else if (i4 >= 31) {
            m4 = new O();
        } else if (i4 >= 30) {
            m4 = new N();
        } else {
            m4 = i4 >= 29 ? new M() : new K();
        }
        f290b = m4.b().f298a.a().f298a.b().f298a.c();
    }

    public d0(h0 h0Var) {
        this.f291a = h0Var;
    }

    public h0 a() {
        return this.f291a;
    }

    public h0 b() {
        return this.f291a;
    }

    public h0 c() {
        return this.f291a;
    }

    public List<Rect> e(int i4) {
        return Collections.EMPTY_LIST;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return r() == d0Var.r() && q() == d0Var.q() && Objects.equals(l(), d0Var.l()) && Objects.equals(j(), d0Var.j()) && Objects.equals(g(), d0Var.g());
    }

    public List<Rect> f(int i4) {
        return Collections.EMPTY_LIST;
    }

    public C0005f g() {
        return null;
    }

    public p093w.b h(int i4) {
        return p093w.b.f9021e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(r()), Boolean.valueOf(q()), l(), j(), g());
    }

    public p093w.b i() {
        return l();
    }

    public p093w.b j() {
        return p093w.b.f9021e;
    }

    public p093w.b k() {
        return l();
    }

    public p093w.b l() {
        return p093w.b.f9021e;
    }

    public p093w.b m() {
        return l();
    }

    public h0 p(int i4, int i5, int i6, int i7) {
        return f290b;
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return false;
    }

    public boolean s(int i4) {
        return true;
    }

    public void o() {
    }

    public void d(View view) {
    }

    public void n(View view) {
    }

    public void t(C0007h c0007h) {
    }

    public void u(p093w.b[] bVarArr) {
    }

    public void v(h0 h0Var) {
    }

    public void w(p093w.b bVar) {
    }

    public void x(int i4) {
    }

    public void y(Rect[][] rectArr) {
    }

    public void z(Rect[][] rectArr) {
    }
}
