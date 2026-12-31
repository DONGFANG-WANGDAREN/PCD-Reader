package p014c3;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.j;
import p088u3.E;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4533k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f4534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f4535m;

    public a(View.OnFocusChangeListener onFocusChangeListener, b bVar) {
        this.f4534l = onFocusChangeListener;
        this.f4535m = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f4533k) {
            case 0:
                b bVar = (b) this.f4535m;
                this.f4534l.onFocusChange(bVar, d.k(bVar, new E(13)));
                break;
            default:
                j jVar = (j) this.f4535m;
                this.f4534l.onFocusChange(jVar, d.k(jVar, new E(13)));
                break;
        }
    }

    public a(j jVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f4535m = jVar;
        this.f4534l = onFocusChangeListener;
    }
}
