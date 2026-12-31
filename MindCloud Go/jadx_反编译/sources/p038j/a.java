package p038j;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p042k.C0239f;
import p042k.C0241g;
import p042k.C0243h;
import p042k.C0245i;
import p042k.U;
import p042k.W;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f6752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6754m;
    public final View n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public W f6755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public W f6756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6757q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6758r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f6759s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f6760t;
    public final /* synthetic */ View u;

    public a(View view) {
        this.f6759s = new int[2];
        this.n = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f6752k = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f6753l = tapTimeout;
        this.f6754m = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        W w4 = this.f6756p;
        View view = this.n;
        if (w4 != null) {
            view.removeCallbacks(w4);
        }
        W w5 = this.f6755o;
        if (w5 != null) {
            view.removeCallbacks(w5);
        }
    }

    public final k b() {
        C0239f c0239f;
        switch (this.f6760t) {
            case 0:
                b bVar = ((ActionMenuItemView) this.u).f3390w;
                if (bVar == null || (c0239f = ((C0241g) bVar).f7054a.f7057C) == null) {
                    return null;
                }
                return c0239f.a();
            default:
                C0239f c0239f2 = ((C0243h) this.u).n.f7056B;
                if (c0239f2 == null) {
                    return null;
                }
                return c0239f2.a();
        }
    }

    public final boolean c() {
        k kVarB;
        switch (this.f6760t) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.u;
                h hVar = actionMenuItemView.u;
                return hVar != null && hVar.a(actionMenuItemView.f3386r) && (kVarB = b()) != null && kVarB.h();
            default:
                ((C0243h) this.u).n.h();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4;
        C0245i c0245i;
        boolean z5;
        k kVarB;
        U u;
        boolean z6 = this.f6757q;
        View view2 = this.n;
        if (z6) {
            k kVarB2 = b();
            if (kVarB2 == null || !kVarB2.h() || (u = (U) kVarB2.e()) == null || !u.isShown()) {
                switch (this.f6760t) {
                    case 1:
                        c0245i = ((C0243h) this.u).n;
                        if (c0245i.f7058D != null) {
                            c0245i.e();
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        break;
                    default:
                        kVarB = b();
                        if (kVarB != null && kVarB.h()) {
                            kVarB.dismiss();
                        }
                        z5 = true;
                        break;
                }
                if (z5) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f6759s;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                u.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = u.b(this.f6758r, motionEventObtainNoHistory);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z7 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z7) {
                    z4 = true;
                } else {
                    switch (this.f6760t) {
                        case 1:
                            c0245i = ((C0243h) this.u).n;
                            if (c0245i.f7058D != null) {
                                c0245i.e();
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            break;
                        default:
                            kVarB = b();
                            if (kVarB != null) {
                                kVarB.dismiss();
                            }
                            z5 = true;
                            break;
                    }
                    if (z5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f6758r = motionEvent.getPointerId(0);
                    if (this.f6755o == null) {
                        this.f6755o = new W(this, 0);
                    }
                    view2.postDelayed(this.f6755o, this.f6753l);
                    if (this.f6756p == null) {
                        this.f6756p = new W(this, 1);
                    }
                    view2.postDelayed(this.f6756p, this.f6754m);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f6758r);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f3 = this.f6752k;
                        float f5 = -f3;
                        if (x < f5 || y < f5 || x >= (view2.getRight() - view2.getLeft()) + f3 || y >= (view2.getBottom() - view2.getTop()) + f3) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            z4 = c();
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
            }
            if (z4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f6757q = z4;
        return z4 || z6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f6757q = false;
        this.f6758r = -1;
        W w4 = this.f6755o;
        if (w4 != null) {
            this.n.removeCallbacks(w4);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.f6760t = 0;
        this.u = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(C0243h c0243h, C0243h c0243h2) {
        this(c0243h2);
        this.f6760t = 1;
        this.u = c0243h;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
