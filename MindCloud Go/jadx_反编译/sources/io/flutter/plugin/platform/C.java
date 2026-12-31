package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class C implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f6313b;

    public C(View view, B b5) {
        this.f6312a = view;
        this.f6313b = b5;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        B b5 = this.f6313b;
        if (b5 == null) {
            return;
        }
        b5.run();
        this.f6313b = null;
        this.f6312a.post(new B(1, this));
    }
}
