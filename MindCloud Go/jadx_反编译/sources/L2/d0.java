package L2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import com.mindcloudgo.go.MainActivity;
import com.mindcloudgo.go.McgNative;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends GLSurfaceView {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f1055A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Bitmap f1056B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f1057C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Object f1058D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final a0 f1059E;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1060k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1061l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f1062m;
    public volatile boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f1063o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1064p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1065q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1066r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1067s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1068t;
    public float u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Paint f1069v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f1070w;
    public final Paint x;
    public final Handler y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1071z;

    public d0(MainActivity mainActivity) {
        super(mainActivity);
        this.f1068t = 120.0f;
        this.u = 4.0f;
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        this.f1069v = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(4.0f);
        paint2.setColor(-1);
        paint2.setShadowLayer(2.0f, 0.0f, 0.0f, -16777216);
        this.f1070w = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-65536);
        paint3.setStrokeWidth(2.0f);
        this.x = paint3;
        this.y = new Handler(Looper.getMainLooper());
        this.f1058D = new Object();
        this.f1059E = new a0(this, 0);
        c0 c0Var = new c0(this, 0);
        setEGLContextClientVersion(2);
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        getHolder().setFormat(-3);
        setZOrderOnTop(false);
        setPreserveEGLContextOnPause(true);
        setRenderer(c0Var);
        setRenderMode(1);
        setWillNotDraw(false);
    }

    public static final void a(d0 d0Var) {
        synchronized (d0Var.f1058D) {
            if (!d0Var.f1065q && !d0Var.f1057C) {
                return;
            }
            try {
                int i4 = d0Var.f1060k;
                int i5 = d0Var.f1061l;
                if (i4 > 0 && i5 > 0) {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i4 * i5 * 4);
                    byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                    GLES20.glReadPixels(0, 0, i4, i5, 6408, 5121, byteBufferAllocateDirect);
                    if (GLES20.glGetError() != 0) {
                        return;
                    }
                    Bitmap bitmap = d0Var.f1056B;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    byteBufferAllocateDirect.rewind();
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                    K3.i.d(bitmapCreateBitmap, "createBitmap(...)");
                    bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                    Matrix matrix = new Matrix();
                    matrix.preScale(1.0f, -1.0f);
                    d0Var.f1056B = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i4, i5, matrix, false);
                    bitmapCreateBitmap.recycle();
                    if (!d0Var.f1065q) {
                        d0Var.f1057C = false;
                    }
                    d0Var.post(new a0(d0Var, 1));
                }
            } catch (Exception e5) {
                Log.e("MCG_SurfaceView", "Error capturing GL frame: ", e5);
                if (!d0Var.f1065q) {
                    d0Var.f1057C = false;
                }
            }
        }
    }

    public final void b() {
        if (this.f1065q) {
            this.f1065q = false;
            McgNative.nativeSetMagnifierMode(false);
            synchronized (this.f1058D) {
                try {
                    Bitmap bitmap = this.f1056B;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    this.f1056B = null;
                    this.f1057C = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            invalidate();
        }
        this.y.removeCallbacks(this.f1059E);
    }

    public final float getMagnificationFactor() {
        return this.u;
    }

    public final float getMagnifierRadius() {
        return this.f1068t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.graphics.Canvas] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Throwable {
        float width;
        float f3;
        int iSave;
        ?? r4;
        Bitmap bitmap;
        K3.i.e(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.f1065q) {
            return;
        }
        float f5 = this.f1068t + 50.0f;
        if (this.f1066r < getWidth() / 2.0f) {
            float f6 = this.f1066r;
            width = ((1.0f - (f6 / (getWidth() / 2.0f))) * f5) + f6;
            f3 = this.f1067s;
        } else {
            float f7 = this.f1066r;
            width = f7 - (((f7 - (getWidth() / 2.0f)) / (getWidth() / 2.0f)) * f5);
            f3 = this.f1067s;
        }
        float f8 = f3 - f5;
        float fMax = Math.max(this.f1068t, Math.min(getWidth() - this.f1068t, width));
        float fMax2 = Math.max(this.f1068t, Math.min(getHeight() - this.f1068t, f8));
        iSave = canvas.save();
        try {
            Path path = new Path();
            float f9 = this.f1068t;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(fMax, fMax2, f9, direction);
            canvas.clipPath(path);
            synchronized (this.f1058D) {
                try {
                    bitmap = this.f1056B;
                }
            }
            if (bitmap == null || bitmap.isRecycled()) {
                Paint paint = new Paint();
                direction = null;
                direction = null;
                paint.setColor(Color.argb(128, 0, 0, 0));
                canvas.drawCircle(fMax, fMax2, this.f1068t, paint);
                synchronized (this.f1058D) {
                    if (!this.f1057C) {
                        this.f1057C = true;
                        requestRender();
                    }
                }
            } else {
                float f10 = this.f1068t / this.u;
                Rect rect = new Rect((int) Math.max(0.0f, this.f1066r - f10), (int) Math.max(0.0f, this.f1067s - f10), (int) Math.min(bitmap.getWidth(), this.f1066r + f10), (int) Math.min(bitmap.getHeight(), this.f1067s + f10));
                float f11 = this.f1068t;
                canvas.drawBitmap(bitmap, rect, new RectF(fMax - f11, fMax2 - f11, fMax + f11, f11 + fMax2), this.f1069v);
            }
            canvas.restoreToCount(iSave);
            canvas.drawCircle(fMax, fMax2, this.f1068t, this.f1070w);
            canvas.drawLine(fMax - 20.0f, fMax2, fMax + 20.0f, fMax2, this.x);
            canvas.drawLine(fMax, fMax2 - 20.0f, fMax, fMax2 + 20.0f, this.x);
            return;
        } catch (Throwable th) {
            th = th;
            r4 = canvas;
        }
        r4.restoreToCount(iSave);
        throw th;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i4;
        K3.i.e(motionEvent, "event");
        if (this.f1062m && !this.n && this.f1063o) {
            a0 a0Var = this.f1059E;
            Handler handler = this.y;
            if (this.f1064p) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.f1071z = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.f1055A = y;
                    this.f1066r = this.f1071z;
                    this.f1067s = y;
                    handler.postDelayed(a0Var, 500L);
                } else if (actionMasked == 1) {
                    handler.removeCallbacks(a0Var);
                    b();
                } else if (actionMasked == 2) {
                    float x = motionEvent.getX();
                    float y3 = motionEvent.getY();
                    if (!this.f1065q && (Math.abs(x - this.f1071z) > 20.0f || Math.abs(y3 - this.f1055A) > 20.0f)) {
                        handler.removeCallbacks(a0Var);
                    } else if (this.f1065q) {
                        this.f1066r = x;
                        this.f1067s = y3;
                        requestRender();
                        invalidate();
                    }
                } else if (actionMasked == 3 || actionMasked == 5) {
                    handler.removeCallbacks(a0Var);
                    b();
                }
            }
            int pointerCount = motionEvent.getPointerCount();
            int[] iArr = new int[pointerCount];
            float[] fArr = new float[pointerCount];
            float[] fArr2 = new float[pointerCount];
            for (int i5 = 0; i5 < pointerCount; i5++) {
                iArr[i5] = motionEvent.getPointerId(i5);
                fArr[i5] = motionEvent.getX(i5);
                fArr2[i5] = motionEvent.getY(i5);
            }
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0) {
                i4 = 0;
            } else if (actionMasked2 == 1) {
                i4 = 1;
            } else if (actionMasked2 == 2) {
                i4 = 2;
            } else if (actionMasked2 == 3) {
                i4 = 3;
            } else if (actionMasked2 == 5) {
                i4 = 5;
            } else if (actionMasked2 == 6) {
                i4 = 6;
            }
            McgNative.nativeTouchEvent(i4, pointerCount, iArr, fArr, fArr2, Math.max(1, this.f1061l));
            return true;
        }
        return false;
    }

    public final void setHoleVisible(boolean z4) {
        this.f1063o = z4;
        if (z4) {
            requestRender();
        }
    }

    public final void setMagnificationFactor(float f3) {
        this.u = f3;
    }

    public final void setMagnifierEnabled(boolean z4) {
        this.f1064p = z4;
        if (z4) {
            return;
        }
        b();
    }

    public final void setMagnifierRadius(float f3) {
        this.f1068t = f3;
    }
}
