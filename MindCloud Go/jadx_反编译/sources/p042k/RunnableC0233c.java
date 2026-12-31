package p042k;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: k.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0233c implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f7027l;

    public /* synthetic */ RunnableC0233c(ActionBarOverlayLayout actionBarOverlayLayout, int i4) {
        this.f7026k = i4;
        this.f7027l = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7026k) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f7027l;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f3428D = actionBarOverlayLayout.f3435m.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f3429E);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f7027l;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f3428D = actionBarOverlayLayout2.f3435m.animate().translationY(-actionBarOverlayLayout2.f3435m.getHeight()).setListener(actionBarOverlayLayout2.f3429E);
                break;
        }
    }
}
