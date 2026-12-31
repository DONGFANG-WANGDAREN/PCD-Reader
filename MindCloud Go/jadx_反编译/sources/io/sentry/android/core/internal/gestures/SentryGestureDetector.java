package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class SentryGestureDetector {
    private MotionEvent currentDownEvent;
    private float downX;
    private float downY;
    private boolean ignoreUpEvent;
    private boolean isInTapRegion;
    private float lastX;
    private float lastY;
    private final GestureDetector.OnGestureListener listener;
    private final int maximumFlingVelocity;
    private final int minimumFlingVelocity;
    private final int touchSlopSquare;
    private VelocityTracker velocityTracker;

    public SentryGestureDetector(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.listener = onGestureListener;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.touchSlopSquare = scaledTouchSlop * scaledTouchSlop;
        this.minimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.maximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void endGesture() {
        MotionEvent motionEvent = this.currentDownEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.currentDownEvent = null;
        }
    }

    public void onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        if (actionMasked == 0) {
            this.velocityTracker.clear();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.downX = motionEvent.getX();
            float y = motionEvent.getY();
            this.downY = y;
            this.lastX = this.downX;
            this.lastY = y;
            this.isInTapRegion = true;
            this.ignoreUpEvent = false;
            MotionEvent motionEvent2 = this.currentDownEvent;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            this.currentDownEvent = MotionEvent.obtain(motionEvent);
            this.listener.onDown(motionEvent);
            return;
        }
        if (actionMasked == 1) {
            if (this.ignoreUpEvent) {
                endGesture();
                return;
            }
            if (this.isInTapRegion) {
                this.listener.onSingleTapUp(motionEvent);
            } else {
                int pointerId = motionEvent.getPointerId(0);
                this.velocityTracker.computeCurrentVelocity(1000, this.maximumFlingVelocity);
                float xVelocity = this.velocityTracker.getXVelocity(pointerId);
                float yVelocity = this.velocityTracker.getYVelocity(pointerId);
                if (Math.abs(xVelocity) > this.minimumFlingVelocity || Math.abs(yVelocity) > this.minimumFlingVelocity) {
                    this.listener.onFling(this.currentDownEvent, motionEvent, xVelocity, yVelocity);
                }
            }
            endGesture();
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                endGesture();
                return;
            } else {
                if (actionMasked != 5) {
                    return;
                }
                this.isInTapRegion = false;
                this.ignoreUpEvent = true;
                return;
            }
        }
        float x = motionEvent.getX();
        float y3 = motionEvent.getY();
        float f3 = x - this.downX;
        float f5 = y3 - this.downY;
        if ((f5 * f5) + (f3 * f3) > this.touchSlopSquare) {
            this.listener.onScroll(this.currentDownEvent, motionEvent, this.lastX - x, this.lastY - y3);
            this.isInTapRegion = false;
            this.lastX = x;
            this.lastY = y3;
        }
    }

    public void release() {
        endGesture();
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }
}
