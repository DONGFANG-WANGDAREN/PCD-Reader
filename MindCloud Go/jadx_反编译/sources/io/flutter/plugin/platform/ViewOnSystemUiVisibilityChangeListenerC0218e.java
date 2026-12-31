package io.flutter.plugin.platform;

import L2.RunnableC0052c;
import android.view.View;

/* JADX INFO: renamed from: io.flutter.plugin.platform.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnSystemUiVisibilityChangeListenerC0218e implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f6326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f6327b;

    public ViewOnSystemUiVisibilityChangeListenerC0218e(f fVar, View view) {
        this.f6327b = fVar;
        this.f6326a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i4) {
        this.f6326a.post(new RunnableC0052c(i4, 4, this));
    }
}
