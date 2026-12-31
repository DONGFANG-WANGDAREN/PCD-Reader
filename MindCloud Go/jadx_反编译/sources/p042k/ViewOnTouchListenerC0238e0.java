package p042k;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: k.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC0238e0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AbstractC0240f0 f7031k;

    public ViewOnTouchListenerC0238e0(AbstractC0240f0 abstractC0240f0) {
        this.f7031k = abstractC0240f0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        r rVar;
        AbstractC0240f0 abstractC0240f0 = this.f7031k;
        RunnableC0234c0 runnableC0234c0 = abstractC0240f0.x;
        Handler handler = abstractC0240f0.f7037B;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && (rVar = abstractC0240f0.f7041F) != null && rVar.isShowing() && x >= 0 && x < abstractC0240f0.f7041F.getWidth() && y >= 0 && y < abstractC0240f0.f7041F.getHeight()) {
            handler.postDelayed(runnableC0234c0, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(runnableC0234c0);
        return false;
    }
}
