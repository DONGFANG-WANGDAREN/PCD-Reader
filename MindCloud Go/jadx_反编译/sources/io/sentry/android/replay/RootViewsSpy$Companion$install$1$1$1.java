package io.sentry.android.replay;

import K3.i;
import K3.j;
import android.view.View;
import io.sentry.ISentryLifecycleToken;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class RootViewsSpy$Companion$install$1$1$1 extends j implements Function1 {
    final /* synthetic */ RootViewsSpy $this_apply;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootViewsSpy$Companion$install$1$1$1(RootViewsSpy rootViewsSpy) {
        super(1);
        this.$this_apply = rootViewsSpy;
    }

    @Override // kotlin.jvm.functions.Function1
    public final ArrayList<View> invoke(ArrayList<View> arrayList) throws Exception {
        i.e(arrayList, "mViews");
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.$this_apply.viewListLock.acquire();
        try {
            ArrayList<View> arrayList2 = this.$this_apply.delegatingViewList;
            arrayList2.addAll(arrayList);
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
            return arrayList2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }
}
