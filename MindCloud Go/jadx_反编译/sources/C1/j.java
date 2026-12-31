package C1;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import io.flutter.plugin.platform.B;
import io.flutter.plugin.platform.C;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class j implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f207k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f209m;

    public j(View view, io.flutter.plugin.platform.n nVar) {
        this.f208l = view;
        this.f209m = nVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f207k) {
            case 0:
                K3.i.e(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f209m).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((k) this.f208l).c(iBinder, activity);
                }
                break;
            default:
                View view2 = (View) this.f208l;
                view2.getViewTreeObserver().addOnDrawListener(new C(view2, new B(0, this)));
                view2.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f207k) {
            case 0:
                K3.i.e(view, "view");
                break;
        }
    }

    public j(k kVar, Activity activity) {
        K3.i.e(kVar, "sidecarCompat");
        this.f208l = kVar;
        this.f209m = new WeakReference(activity);
    }

    private final void a(View view) {
    }
}
