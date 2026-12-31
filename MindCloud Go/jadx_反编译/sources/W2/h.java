package W2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class h extends View implements io.flutter.embedding.engine.renderer.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageReader f2619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Image f2620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f2621m;
    public io.flutter.embedding.engine.renderer.j n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2622o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2623p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2624q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, int i4, int i5, int i6) {
        super(context, null);
        ImageReader imageReaderD = d(i4, i5);
        this.f2622o = false;
        this.f2624q = false;
        this.f2619k = imageReaderD;
        this.f2623p = i6;
        setAlpha(0.0f);
        this.f2622o = p000a.a.V(getContext());
    }

    public static ImageReader d(int i4, int i5) {
        if (i4 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i4 + ", set width=1");
            i4 = 1;
        }
        if (i5 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i5 + ", set height=1");
            i5 = 1;
        }
        return Build.VERSION.SDK_INT >= 29 ? ImageReader.newInstance(i4, i5, 1, 3, 768L) : ImageReader.newInstance(i4, i5, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        if (this.f2624q) {
            setAlpha(0.0f);
            c();
            this.f2621m = null;
            Image image = this.f2620l;
            if (image != null) {
                image.close();
                this.f2620l = null;
            }
            invalidate();
            this.f2624q = false;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b(io.flutter.embedding.engine.renderer.j jVar) {
        if (M.i.a(this.f2623p) == 0) {
            Surface surface = this.f2619k.getSurface();
            jVar.f6254c = surface;
            jVar.f6252a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.n = jVar;
        this.f2624q = true;
    }

    public final boolean c() {
        if (!this.f2624q) {
            return false;
        }
        Image imageAcquireLatestImage = this.f2619k.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            Image image = this.f2620l;
            if (image != null) {
                image.close();
                this.f2620l = null;
            }
            this.f2620l = imageAcquireLatestImage;
            invalidate();
        }
        return imageAcquireLatestImage != null;
    }

    public final void e(int i4, int i5) {
        if (this.n == null) {
            return;
        }
        if (i4 == this.f2619k.getWidth() && i5 == this.f2619k.getHeight()) {
            return;
        }
        Image image = this.f2620l;
        if (image != null) {
            image.close();
            this.f2620l = null;
        }
        this.f2619k.close();
        this.f2619k = d(i4, i5);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.n;
    }

    public ImageReader getImageReader() {
        return this.f2619k;
    }

    public Surface getSurface() {
        return this.f2619k.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Image image = this.f2620l;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
                ColorSpace.Named unused = ColorSpace.Named.SRGB;
                this.f2621m = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f2620l.getHeight();
                    Bitmap bitmap = this.f2621m;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f2621m.getHeight() != height) {
                        this.f2621m = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f2621m.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f2621m;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        if (!this.f2622o) {
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i4), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i5), View.MeasureSpec.getMode(i5) == 0 ? 1 : 0));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        if (!(i4 == this.f2619k.getWidth() && i5 == this.f2619k.getHeight()) && this.f2623p == 1 && this.f2624q) {
            e(i4, i5);
            io.flutter.embedding.engine.renderer.j jVar = this.n;
            Surface surface = this.f2619k.getSurface();
            jVar.f6254c = surface;
            jVar.f6252a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void pause() {
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void resume() {
    }
}
