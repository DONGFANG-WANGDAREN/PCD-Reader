package p042k;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f6901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f6902c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6904f;

    public B0(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f6903e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f6901b = rect3;
        Rect rect4 = new Rect();
        this.d = rect4;
        Rect rect5 = new Rect();
        this.f6902c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i4 = -scaledTouchSlop;
        rect4.inset(i4, i4);
        rect5.set(rect2);
        this.f6900a = view;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean z5;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z6 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z5 = this.f6904f;
                if (z5 && !this.d.contains(x, y)) {
                    z6 = z5;
                    z4 = false;
                }
            } else if (action != 3) {
                z4 = true;
                z6 = false;
            } else {
                z5 = this.f6904f;
                this.f6904f = false;
            }
            z6 = z5;
            z4 = true;
        } else if (this.f6901b.contains(x, y)) {
            this.f6904f = true;
            z4 = true;
        } else {
            z4 = true;
            z6 = false;
        }
        if (!z6) {
            return false;
        }
        Rect rect = this.f6902c;
        View view = this.f6900a;
        if (!z4 || rect.contains(x, y)) {
            motionEvent.setLocation(x - rect.left, y - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
