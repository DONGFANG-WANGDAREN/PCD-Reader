package io.sentry.android.replay.gestures;

import K3.i;
import K3.j;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class GestureRecorder$onRootViewsChanged$1$1 extends j implements Function1 {
    final /* synthetic */ View $root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureRecorder$onRootViewsChanged$1$1(View view) {
        super(1);
        this.$root = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(WeakReference<View> weakReference) {
        i.e(weakReference, "it");
        return Boolean.valueOf(i.a(weakReference.get(), this.$root));
    }
}
