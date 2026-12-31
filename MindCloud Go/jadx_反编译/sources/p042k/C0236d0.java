package p042k;

import android.widget.AbsListView;

/* JADX INFO: renamed from: k.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0236d0 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0240f0 f7030a;

    public C0236d0(AbstractC0240f0 abstractC0240f0) {
        this.f7030a = abstractC0240f0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i4) {
        AbstractC0240f0 abstractC0240f0 = this.f7030a;
        RunnableC0234c0 runnableC0234c0 = abstractC0240f0.x;
        if (i4 != 1 || abstractC0240f0.f7041F.getInputMethodMode() == 2 || abstractC0240f0.f7041F.getContentView() == null) {
            return;
        }
        abstractC0240f0.f7037B.removeCallbacks(runnableC0234c0);
        runnableC0234c0.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i4, int i5, int i6) {
    }
}
