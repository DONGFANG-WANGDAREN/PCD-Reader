package p038j;

import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class l implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ n f6835k;

    public l(n nVar) {
        this.f6835k = nVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f6835k.c();
    }
}
