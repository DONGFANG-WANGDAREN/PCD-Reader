package p042k;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import p038j.a;

/* JADX INFO: loaded from: classes.dex */
public final class W implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a f7002l;

    public /* synthetic */ W(a aVar, int i4) {
        this.f7001k = i4;
        this.f7002l = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7001k) {
            case 0:
                ViewParent parent = this.f7002l.n.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                a aVar = this.f7002l;
                aVar.a();
                View view = aVar.n;
                if (view.isEnabled() && !view.isLongClickable() && aVar.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    aVar.f6757q = true;
                    break;
                }
                break;
        }
    }
}
