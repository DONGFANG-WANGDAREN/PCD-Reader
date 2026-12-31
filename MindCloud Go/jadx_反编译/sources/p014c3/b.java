package p014c3;

import W2.a;
import W2.d;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FlutterMutatorsStack f4536k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f4537l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4538m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a f4539o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f4540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f4541q;

    public b(d dVar, float f3, a aVar) {
        super(dVar, null);
        this.f4537l = f3;
        this.f4539o = aVar;
        this.f4540p = new Paint();
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f4536k.getFinalMatrix());
        float f3 = this.f4537l;
        matrix.preScale(1.0f / f3, 1.0f / f3);
        matrix.postTranslate(-this.f4538m, -this.n);
        return matrix;
    }

    public final void a() {
        a aVar;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (aVar = this.f4541q) == null) {
            return;
        }
        this.f4541q = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        Iterator<Path> it = this.f4536k.getFinalClippingPaths().iterator();
        while (it.hasNext()) {
            Path path = new Path(it.next());
            path.offset(-this.f4538m, -this.n);
            canvas.clipPath(path);
        }
        int finalOpacity = (int) (this.f4536k.getFinalOpacity() * 255.0f);
        Paint paint = this.f4540p;
        if (paint.getAlpha() != finalOpacity) {
            paint.setAlpha((int) (this.f4536k.getFinalOpacity() * 255.0f));
            setLayerType(2, paint);
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar = this.f4539o;
        if (aVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate(getLeft(), getTop());
        aVar.d(motionEvent, matrix);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getImportantForAccessibility() != 4) {
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }
        return false;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        a();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f4541q == null) {
            a aVar = new a(onFocusChangeListener, this);
            this.f4541q = aVar;
            viewTreeObserver.addOnGlobalFocusChangeListener(aVar);
        }
    }
}
