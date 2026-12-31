package io.sentry.android.replay;

import K3.i;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ViewExtensionsKt {
    public static final void sentryReplayMask(View view) {
        i.e(view, "<this>");
        view.setTag(R.id.sentry_privacy, "mask");
    }

    public static final void sentryReplayUnmask(View view) {
        i.e(view, "<this>");
        view.setTag(R.id.sentry_privacy, "unmask");
    }
}
