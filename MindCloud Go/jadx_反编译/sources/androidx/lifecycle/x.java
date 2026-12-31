package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class x extends f {
    final /* synthetic */ ProcessLifecycleOwner this$0;

    public static final class a extends f {
        final /* synthetic */ ProcessLifecycleOwner this$0;

        public a(ProcessLifecycleOwner processLifecycleOwner) {
            this.this$0 = processLifecycleOwner;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            K3.i.e(activity, "activity");
            this.this$0.c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            K3.i.e(activity, "activity");
            ProcessLifecycleOwner processLifecycleOwner = this.this$0;
            int i4 = processLifecycleOwner.f3788k + 1;
            processLifecycleOwner.f3788k = i4;
            if (i4 == 1 && processLifecycleOwner.n) {
                processLifecycleOwner.f3792p.e(j.ON_START);
                processLifecycleOwner.n = false;
            }
        }
    }

    public x(ProcessLifecycleOwner processLifecycleOwner) {
        this.this$0 = processLifecycleOwner;
    }

    @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        K3.i.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i4 = A.f3781l;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            K3.i.c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((A) fragmentFindFragmentByTag).f3782k = this.this$0.f3794r;
        }
    }

    @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        K3.i.e(activity, "activity");
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i4 = processLifecycleOwner.f3789l - 1;
        processLifecycleOwner.f3789l = i4;
        if (i4 == 0) {
            Handler handler = processLifecycleOwner.f3791o;
            K3.i.b(handler);
            handler.postDelayed(processLifecycleOwner.f3793q, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        K3.i.e(activity, "activity");
        w.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        K3.i.e(activity, "activity");
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i4 = processLifecycleOwner.f3788k - 1;
        processLifecycleOwner.f3788k = i4;
        if (i4 == 0 && processLifecycleOwner.f3790m) {
            processLifecycleOwner.f3792p.e(j.ON_STOP);
            processLifecycleOwner.n = true;
        }
    }
}
