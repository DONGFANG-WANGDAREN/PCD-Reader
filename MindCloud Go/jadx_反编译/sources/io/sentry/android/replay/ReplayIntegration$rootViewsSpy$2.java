package io.sentry.android.replay;

import K3.j;

/* JADX INFO: loaded from: classes.dex */
public final class ReplayIntegration$rootViewsSpy$2 extends j implements J3.a {
    public static final ReplayIntegration$rootViewsSpy$2 INSTANCE = new ReplayIntegration$rootViewsSpy$2();

    public ReplayIntegration$rootViewsSpy$2() {
        super(0);
    }

    @Override // J3.a
    public final RootViewsSpy invoke() {
        return RootViewsSpy.Companion.install();
    }
}
