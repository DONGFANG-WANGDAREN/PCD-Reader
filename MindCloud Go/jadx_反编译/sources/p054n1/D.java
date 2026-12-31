package p054n1;

import B0.c;
import E.H;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class D implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public OverScroller f7513m;
    public Interpolator n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7514o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7515p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f7516q;

    public D(RecyclerView recyclerView) {
        this.f7516q = recyclerView;
        n nVar = RecyclerView.f3873u0;
        this.n = nVar;
        this.f7514o = false;
        this.f7515p = false;
        this.f7513m = new OverScroller(recyclerView.getContext(), nVar);
    }

    public final void a() {
        if (this.f7514o) {
            this.f7515p = true;
            return;
        }
        RecyclerView recyclerView = this.f7516q;
        recyclerView.removeCallbacks(this);
        Field field = H.f249a;
        recyclerView.postOnAnimation(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4;
        int i5;
        RecyclerView recyclerView = this.f7516q;
        if (recyclerView.f3920s == null) {
            recyclerView.removeCallbacks(this);
            this.f7513m.abortAnimation();
            return;
        }
        this.f7515p = false;
        this.f7514o = true;
        recyclerView.d();
        OverScroller overScroller = this.f7513m;
        recyclerView.f3920s.getClass();
        if (overScroller.computeScrollOffset()) {
            int[] iArr = recyclerView.f3912n0;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.f7511k;
            int i7 = currY - this.f7512l;
            this.f7511k = currX;
            this.f7512l = currY;
            if (recyclerView.f(i6, i7, 1, iArr, null)) {
                i4 = i6 - iArr[0];
                i5 = i7 - iArr[1];
            } else {
                i4 = i6;
                i5 = i7;
            }
            if (!recyclerView.f3921t.isEmpty()) {
                recyclerView.invalidate();
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.c(i4, i5);
            }
            recyclerView.g(null, 1);
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z4 = (i4 == 0 && i5 == 0) || (i4 != 0 && recyclerView.f3920s.b() && i4 == 0) || (i5 != 0 && recyclerView.f3920s.c() && i5 == 0);
            if (overScroller.isFinished() || !(z4 || recyclerView.k())) {
                recyclerView.setScrollState(0);
                c cVar = recyclerView.f3902g0;
                cVar.getClass();
                cVar.f112c = 0;
                recyclerView.s(1);
            } else {
                a();
                RunnableC0298h runnableC0298h = recyclerView.f3901f0;
                if (runnableC0298h != null) {
                    runnableC0298h.a(recyclerView, i4, i5);
                }
            }
        }
        this.f7514o = false;
        if (this.f7515p) {
            a();
        }
    }
}
