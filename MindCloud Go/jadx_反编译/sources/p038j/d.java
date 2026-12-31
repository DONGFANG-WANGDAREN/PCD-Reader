package p038j;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class d implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f6764l;

    public /* synthetic */ d(k kVar, int i4) {
        this.f6763k = i4;
        this.f6764l = kVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i4 = this.f6763k;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f6763k) {
            case 0:
                f fVar = (f) this.f6764l;
                ViewTreeObserver viewTreeObserver = fVar.f6775H;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        fVar.f6775H = view.getViewTreeObserver();
                    }
                    fVar.f6775H.removeGlobalOnLayoutListener(fVar.f6784s);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                s sVar = (s) this.f6764l;
                ViewTreeObserver viewTreeObserver2 = sVar.y;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        sVar.y = view.getViewTreeObserver();
                    }
                    sVar.y.removeGlobalOnLayoutListener(sVar.f6855s);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
