package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class A extends Fragment {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f3781l = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p004a3.b f3782k;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final z Companion = new z();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            K3.i.e(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            K3.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            K3.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            K3.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            K3.i.e(activity, "activity");
            int i4 = A.f3781l;
            y.a(activity, j.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            K3.i.e(activity, "activity");
            int i4 = A.f3781l;
            y.a(activity, j.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            K3.i.e(activity, "activity");
            int i4 = A.f3781l;
            y.a(activity, j.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            K3.i.e(activity, "activity");
            int i4 = A.f3781l;
            y.a(activity, j.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            K3.i.e(activity, "activity");
            int i4 = A.f3781l;
            y.a(activity, j.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            K3.i.e(activity, "activity");
            int i4 = A.f3781l;
            y.a(activity, j.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            K3.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            K3.i.e(activity, "activity");
            K3.i.e(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            K3.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            K3.i.e(activity, "activity");
        }
    }

    public final void a(j jVar) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            K3.i.d(activity, "activity");
            y.a(activity, jVar);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(j.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(j.ON_DESTROY);
        this.f3782k = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(j.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        p004a3.b bVar = this.f3782k;
        if (bVar != null) {
            ((ProcessLifecycleOwner) bVar.f3376l).c();
        }
        a(j.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        p004a3.b bVar = this.f3782k;
        if (bVar != null) {
            ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) bVar.f3376l;
            int i4 = processLifecycleOwner.f3788k + 1;
            processLifecycleOwner.f3788k = i4;
            if (i4 == 1 && processLifecycleOwner.n) {
                processLifecycleOwner.f3792p.e(j.ON_START);
                processLifecycleOwner.n = false;
            }
        }
        a(j.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(j.ON_STOP);
    }
}
