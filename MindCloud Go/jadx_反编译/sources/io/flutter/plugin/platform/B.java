package io.flutter.plugin.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6311l;

    public /* synthetic */ B(int i4, Object obj) {
        this.f6310k = i4;
        this.f6311l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6310k) {
            case 0:
                C1.j jVar = (C1.j) this.f6311l;
                ((View) jVar.f208l).postDelayed((n) jVar.f209m, 128L);
                break;
            default:
                C c5 = (C) this.f6311l;
                c5.f6312a.getViewTreeObserver().removeOnDrawListener(c5);
                break;
        }
    }
}
