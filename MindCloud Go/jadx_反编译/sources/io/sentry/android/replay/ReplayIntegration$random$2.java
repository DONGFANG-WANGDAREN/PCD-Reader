package io.sentry.android.replay;

import K3.j;
import io.sentry.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class ReplayIntegration$random$2 extends j implements J3.a {
    public static final ReplayIntegration$random$2 INSTANCE = new ReplayIntegration$random$2();

    public ReplayIntegration$random$2() {
        super(0);
    }

    @Override // J3.a
    public final Random invoke() {
        return new Random();
    }
}
