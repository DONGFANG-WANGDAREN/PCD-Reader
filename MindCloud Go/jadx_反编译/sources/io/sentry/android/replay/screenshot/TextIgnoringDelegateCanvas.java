package io.sentry.android.replay.screenshot;

import K3.i;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Mesh;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import android.os.Build;
import io.sentry.rrweb.RRWebInteractionMoveEvent;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UseKtx"})
final class TextIgnoringDelegateCanvas extends Canvas {
    private final WeakHashMap<Bitmap, p097w3.c> bitmapColorCache;
    public Canvas delegate;
    private final Bitmap singlePixelBitmap;
    private final Rect singlePixelBitmapBounds;
    private final Canvas singlePixelCanvas;
    private final Paint solidPaint = new Paint();
    private final Paint textPaint = new Paint();
    private final Rect tmpRect = new Rect();

    public TextIgnoringDelegateCanvas() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        this.singlePixelBitmap = bitmapCreateBitmap;
        this.singlePixelCanvas = new Canvas(bitmapCreateBitmap);
        this.singlePixelBitmapBounds = new Rect(0, 0, 1, 1);
        this.bitmapColorCache = new WeakHashMap<>();
    }

    private final void drawMaskedText(Paint paint, float f3, float f5) {
        this.textPaint.setColorFilter(paint.getColorFilter());
        int color = paint.getColor();
        this.textPaint.setColor(Color.argb(100, Color.red(color), Color.green(color), Color.blue(color)));
        Rect rect = this.tmpRect;
        drawRoundRect(rect.left + f3, rect.top + f5, rect.right + f3, rect.bottom + f5, 10.0f, 10.0f, this.textPaint);
    }

    private final BitmapShader removeBitmapShader(Paint paint) {
        if (paint == null) {
            return null;
        }
        Shader shader = paint.getShader();
        if (!(shader instanceof BitmapShader)) {
            return null;
        }
        paint.setShader(null);
        return (BitmapShader) shader;
    }

    private final int sampleBitmapColor(Bitmap bitmap, Paint paint, Rect rect) {
        int pixel = -16777216;
        if (bitmap.isRecycled()) {
            return -16777216;
        }
        p097w3.c cVar = this.bitmapColorCache.get(bitmap);
        if (cVar != null && ((Number) cVar.f9080k).intValue() == bitmap.getGenerationId()) {
            return ((Number) cVar.f9081l).intValue();
        }
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE && Build.VERSION.SDK_INT >= 31) {
            BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
            this.singlePixelCanvas.drawBitmap(bitmap.asShared(), rect, this.singlePixelBitmapBounds, paint);
            if (bitmapShaderRemoveBitmapShader != null && paint != null) {
                paint.setShader(bitmapShaderRemoveBitmapShader);
            }
            pixel = this.singlePixelBitmap.getPixel(0, 0);
        } else if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
            BitmapShader bitmapShaderRemoveBitmapShader2 = removeBitmapShader(paint);
            this.singlePixelCanvas.drawBitmap(bitmap, rect, this.singlePixelBitmapBounds, paint);
            if (bitmapShaderRemoveBitmapShader2 != null && paint != null) {
                paint.setShader(bitmapShaderRemoveBitmapShader2);
            }
            pixel = this.singlePixelBitmap.getPixel(0, 0);
        }
        this.bitmapColorCache.put(bitmap, new p097w3.c(Integer.valueOf(bitmap.getGenerationId()), Integer.valueOf(pixel)));
        return pixel;
    }

    @Override // android.graphics.Canvas
    public boolean clipOutPath(Path path) {
        i.e(path, "path");
        return getDelegate().clipOutPath(path);
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(RectF rectF) {
        i.e(rectF, "rect");
        return getDelegate().clipOutRect(rectF);
    }

    @Override // android.graphics.Canvas
    public boolean clipPath(Path path, Region.Op op) {
        i.e(path, "path");
        i.e(op, "op");
        return getDelegate().clipPath(path, op);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(RectF rectF, Region.Op op) {
        i.e(rectF, "rect");
        i.e(op, "op");
        return getDelegate().clipRect(rectF, op);
    }

    @Override // android.graphics.Canvas
    public void concat(Matrix matrix) {
        getDelegate().concat(matrix);
    }

    @Override // android.graphics.Canvas
    public void disableZ() {
        getDelegate().disableZ();
    }

    @Override // android.graphics.Canvas
    public void drawARGB(int i4, int i5, int i6, int i7) {
        getDelegate().drawARGB(i4, i5, i6, i7);
    }

    @Override // android.graphics.Canvas
    public void drawArc(RectF rectF, float f3, float f5, boolean z4, Paint paint) {
        i.e(rectF, "oval");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawArc(rectF, f3, f5, z4, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(int[] iArr, int i4, int i5, float f3, float f5, int i6, int i7, boolean z4, Paint paint) {
        i.e(iArr, "colors");
    }

    @Override // android.graphics.Canvas
    public void drawBitmapMesh(Bitmap bitmap, int i4, int i5, float[] fArr, int i6, int[] iArr, int i7, Paint paint) {
        i.e(bitmap, "bitmap");
        i.e(fArr, "verts");
    }

    @Override // android.graphics.Canvas
    public void drawCircle(float f3, float f5, float f6, Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawCircle(f3, f5, f6, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i4) {
        getDelegate().drawColor(i4);
    }

    @Override // android.graphics.Canvas
    public void drawDoubleRoundRect(RectF rectF, float f3, float f5, RectF rectF2, float f6, float f7, Paint paint) {
        i.e(rectF, "outer");
        i.e(rectF2, "inner");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawDoubleRoundRect(rectF, f3, f5, rectF2, f6, f7, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawGlyphs(int[] iArr, int i4, float[] fArr, int i5, int i6, Font font, Paint paint) {
        i.e(iArr, "glyphIds");
        i.e(fArr, RRWebInteractionMoveEvent.JsonKeys.POSITIONS);
        i.e(font, "font");
        i.e(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public void drawLine(float f3, float f5, float f6, float f7, Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawLine(f3, f5, f6, f7, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawLines(float[] fArr, int i4, int i5, Paint paint) {
        i.e(fArr, "pts");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawLines(fArr, i4, i5, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawMesh(Mesh mesh, BlendMode blendMode, Paint paint) {
        i.e(mesh, "mesh");
        i.e(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public void drawOval(RectF rectF, Paint paint) {
        i.e(rectF, "oval");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawOval(rectF, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawPaint(Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawPaint(paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        i.e(ninePatch, "patch");
        i.e(rect, "dst");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawPatch(ninePatch, rect, paint);
        if (paint == null) {
            return;
        }
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawPath(Path path, Paint paint) {
        i.e(path, "path");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawPath(path, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(Picture picture) {
        i.e(picture, "picture");
        this.solidPaint.setColorFilter(null);
        this.solidPaint.setColor(-16777216);
        getDelegate().drawRect(0.0f, 0.0f, picture.getWidth(), picture.getHeight(), this.solidPaint);
    }

    @Override // android.graphics.Canvas
    public void drawPoint(float f3, float f5, Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawPoint(f3, f5, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawPoints(float[] fArr, int i4, int i5, Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawPoints(fArr, i4, i5, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawPosText(String str, float[] fArr, Paint paint) {
        i.e(str, "text");
        i.e(fArr, "pos");
        i.e(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public void drawRGB(int i4, int i5, int i6) {
        getDelegate().drawRGB(i4, i5, i6);
    }

    @Override // android.graphics.Canvas
    public void drawRect(RectF rectF, Paint paint) {
        i.e(rectF, "rect");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawRect(rectF, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawRenderNode(RenderNode renderNode) {
        i.e(renderNode, "renderNode");
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(RectF rectF, float f3, float f5, Paint paint) {
        i.e(rectF, "rect");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawRoundRect(rectF, f3, f5, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawText(char[] cArr, int i4, int i5, float f3, float f5, Paint paint) {
        i.e(cArr, "text");
        i.e(paint, "paint");
        paint.getTextBounds(cArr, i4, i5, this.tmpRect);
        drawMaskedText(paint, f3, f5);
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(String str, Path path, float f3, float f5, Paint paint) {
        i.e(str, "text");
        i.e(path, "path");
        i.e(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(char[] cArr, int i4, int i5, int i6, int i7, float f3, float f5, boolean z4, Paint paint) {
        i.e(cArr, "text");
        i.e(paint, "paint");
        paint.getTextBounds(cArr, 0, i4 + i5, this.tmpRect);
        drawMaskedText(paint, f3, f5);
    }

    @Override // android.graphics.Canvas
    public void drawVertices(Canvas.VertexMode vertexMode, int i4, float[] fArr, int i5, float[] fArr2, int i6, int[] iArr, int i7, short[] sArr, int i8, int i9, Paint paint) {
        i.e(vertexMode, "mode");
        i.e(fArr, "verts");
        i.e(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public void enableZ() {
        getDelegate().enableZ();
    }

    @Override // android.graphics.Canvas
    public boolean getClipBounds(Rect rect) {
        i.e(rect, "bounds");
        return getDelegate().getClipBounds(rect);
    }

    public final Canvas getDelegate() {
        Canvas canvas = this.delegate;
        if (canvas != null) {
            return canvas;
        }
        i.g("delegate");
        throw null;
    }

    @Override // android.graphics.Canvas
    public int getDensity() {
        return getDelegate().getDensity();
    }

    @Override // android.graphics.Canvas
    public DrawFilter getDrawFilter() {
        return getDelegate().getDrawFilter();
    }

    @Override // android.graphics.Canvas
    public int getHeight() {
        return getDelegate().getHeight();
    }

    @Override // android.graphics.Canvas
    public void getMatrix(Matrix matrix) {
        i.e(matrix, "ctm");
        getDelegate().getMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapHeight() {
        return getDelegate().getMaximumBitmapHeight();
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapWidth() {
        return getDelegate().getMaximumBitmapWidth();
    }

    @Override // android.graphics.Canvas
    public int getSaveCount() {
        return getDelegate().getSaveCount();
    }

    public final Bitmap getSinglePixelBitmap() {
        return this.singlePixelBitmap;
    }

    public final Rect getSinglePixelBitmapBounds() {
        return this.singlePixelBitmapBounds;
    }

    public final Canvas getSinglePixelCanvas() {
        return this.singlePixelCanvas;
    }

    @Override // android.graphics.Canvas
    public int getWidth() {
        return getDelegate().getWidth();
    }

    @Override // android.graphics.Canvas
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // android.graphics.Canvas
    public boolean isOpaque() {
        return getDelegate().isOpaque();
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        i.e(rectF, "rect");
        i.e(edgeType, "type");
        return getDelegate().quickReject(rectF, edgeType);
    }

    @Override // android.graphics.Canvas
    public void restore() {
        getDelegate().restore();
    }

    @Override // android.graphics.Canvas
    public void restoreToCount(int i4) {
        getDelegate().restoreToCount(i4);
    }

    @Override // android.graphics.Canvas
    public void rotate(float f3) {
        getDelegate().rotate(f3);
    }

    @Override // android.graphics.Canvas
    public int save() {
        return getDelegate().save();
    }

    @Override // android.graphics.Canvas
    public int saveLayer(RectF rectF, Paint paint, int i4) {
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        int iSaveLayer = getDelegate().saveLayer(rectF, paint, i4);
        if (paint == null) {
            return iSaveLayer;
        }
        paint.setShader(bitmapShaderRemoveBitmapShader);
        return iSaveLayer;
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(RectF rectF, int i4, int i5) {
        return getDelegate().saveLayerAlpha(rectF, i4, i5);
    }

    @Override // android.graphics.Canvas
    public void scale(float f3, float f5) {
        getDelegate().scale(f3, f5);
    }

    @Override // android.graphics.Canvas
    public void setBitmap(Bitmap bitmap) {
        getDelegate().setBitmap(bitmap);
    }

    public final void setDelegate(Canvas canvas) {
        i.e(canvas, "<set-?>");
        this.delegate = canvas;
    }

    @Override // android.graphics.Canvas
    public void setDensity(int i4) {
        getDelegate().setDensity(i4);
    }

    @Override // android.graphics.Canvas
    public void setDrawFilter(DrawFilter drawFilter) {
        getDelegate().setDrawFilter(drawFilter);
    }

    @Override // android.graphics.Canvas
    public void setMatrix(Matrix matrix) {
        getDelegate().setMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public void skew(float f3, float f5) {
        getDelegate().skew(f3, f5);
    }

    @Override // android.graphics.Canvas
    public void translate(float f3, float f5) {
        getDelegate().translate(f3, f5);
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(Rect rect) {
        i.e(rect, "rect");
        return getDelegate().clipOutRect(rect);
    }

    @Override // android.graphics.Canvas
    public boolean clipPath(Path path) {
        i.e(path, "path");
        return getDelegate().clipPath(path);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(Rect rect, Region.Op op) {
        i.e(rect, "rect");
        i.e(op, "op");
        return getDelegate().clipRect(rect, op);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(int[] iArr, int i4, int i5, int i6, int i7, int i8, int i9, boolean z4, Paint paint) {
        i.e(iArr, "colors");
    }

    @Override // android.graphics.Canvas
    public void drawColor(long j4) {
        getDelegate().drawColor(j4);
    }

    @Override // android.graphics.Canvas
    public void drawPosText(char[] cArr, int i4, int i5, float[] fArr, Paint paint) {
        i.e(cArr, "text");
        i.e(fArr, "pos");
        i.e(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(char[] cArr, int i4, int i5, Path path, float f3, float f5, Paint paint) {
        i.e(cArr, "text");
        i.e(path, "path");
        i.e(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(RectF rectF) {
        i.e(rectF, "rect");
        return getDelegate().quickReject(rectF);
    }

    public final int save(int i4) {
        return save();
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(RectF rectF, int i4) {
        return getDelegate().saveLayerAlpha(rectF, i4);
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(float f3, float f5, float f6, float f7) {
        return getDelegate().clipOutRect(f3, f5, f6, f7);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(RectF rectF) {
        i.e(rectF, "rect");
        return getDelegate().clipRect(rectF);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(Bitmap bitmap, float f3, float f5, Paint paint) {
        i.e(bitmap, "bitmap");
        this.solidPaint.setColor(sampleBitmapColor(bitmap, paint, null));
        this.solidPaint.setColorFilter(null);
        getDelegate().drawRect(f3, f5, f3 + bitmap.getWidth(), f5 + bitmap.getHeight(), this.solidPaint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i4, PorterDuff.Mode mode) {
        i.e(mode, "mode");
        getDelegate().drawColor(i4, mode);
    }

    @Override // android.graphics.Canvas
    public void drawText(String str, float f3, float f5, Paint paint) {
        i.e(str, "text");
        i.e(paint, "paint");
        paint.getTextBounds(str, 0, str.length(), this.tmpRect);
        drawMaskedText(paint, f3, f5);
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(CharSequence charSequence, int i4, int i5, int i6, int i7, float f3, float f5, boolean z4, Paint paint) {
        i.e(charSequence, "text");
        i.e(paint, "paint");
        paint.getTextBounds(charSequence.toString(), i4, i5, this.tmpRect);
        drawMaskedText(paint, f3, f5);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        i.e(path, "path");
        i.e(edgeType, "type");
        return getDelegate().quickReject(path, edgeType);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(float f3, float f5, float f6, float f7, int i4, int i5) {
        return getDelegate().saveLayerAlpha(f3, f5, f6, f7, i4, i5);
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(int i4, int i5, int i6, int i7) {
        return getDelegate().clipOutRect(i4, i5, i6, i7);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(Rect rect) {
        i.e(rect, "rect");
        return getDelegate().clipRect(rect);
    }

    @Override // android.graphics.Canvas
    public void drawArc(float f3, float f5, float f6, float f7, float f8, float f9, boolean z4, Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawArc(f3, f5, f6, f7, f8, f9, z4, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i4, BlendMode blendMode) {
        i.e(blendMode, "mode");
        getDelegate().drawColor(i4, blendMode);
    }

    @Override // android.graphics.Canvas
    public void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        i.e(rectF, "outer");
        i.e(fArr, "outerRadii");
        i.e(rectF2, "inner");
        i.e(fArr2, "innerRadii");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawLines(float[] fArr, Paint paint) {
        i.e(fArr, "pts");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawLines(fArr, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawOval(float f3, float f5, float f6, float f7, Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawOval(f3, f5, f6, f7, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        i.e(ninePatch, "patch");
        i.e(rectF, "dst");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawPatch(ninePatch, rectF, paint);
        if (paint == null) {
            return;
        }
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(Picture picture, RectF rectF) {
        i.e(picture, "picture");
        i.e(rectF, "dst");
        this.solidPaint.setColorFilter(null);
        this.solidPaint.setColor(-16777216);
        getDelegate().drawRect(rectF, this.solidPaint);
    }

    @Override // android.graphics.Canvas
    public void drawPoints(float[] fArr, Paint paint) {
        i.e(fArr, "pts");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawPoints(fArr, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawRect(Rect rect, Paint paint) {
        i.e(rect, "r");
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawRect(rect, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(float f3, float f5, float f6, float f7, float f8, float f9, Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawRoundRect(f3, f5, f6, f7, f8, f9, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(Path path) {
        i.e(path, "path");
        return getDelegate().quickReject(path);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(RectF rectF, Paint paint) {
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        int iSaveLayer = getDelegate().saveLayer(rectF, paint);
        if (paint == null) {
            return iSaveLayer;
        }
        paint.setShader(bitmapShaderRemoveBitmapShader);
        return iSaveLayer;
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(float f3, float f5, float f6, float f7, int i4) {
        return getDelegate().saveLayerAlpha(f3, f5, f6, f7, i4);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(float f3, float f5, float f6, float f7, Region.Op op) {
        i.e(op, "op");
        return getDelegate().clipRect(f3, f5, f6, f7, op);
    }

    @Override // android.graphics.Canvas
    public void drawColor(long j4, BlendMode blendMode) {
        i.e(blendMode, "mode");
        getDelegate().drawColor(j4, blendMode);
    }

    @Override // android.graphics.Canvas
    public void drawText(String str, int i4, int i5, float f3, float f5, Paint paint) {
        i.e(str, "text");
        i.e(paint, "paint");
        paint.getTextBounds(str, i4, i5, this.tmpRect);
        drawMaskedText(paint, f3, f5);
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(MeasuredText measuredText, int i4, int i5, int i6, int i7, float f3, float f5, boolean z4, Paint paint) {
        i.e(measuredText, "text");
        i.e(paint, "paint");
        paint.getTextBounds(measuredText.toString(), i4, i5, this.tmpRect);
        drawMaskedText(paint, f3, f5);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(float f3, float f5, float f6, float f7, Canvas.EdgeType edgeType) {
        i.e(edgeType, "type");
        return getDelegate().quickReject(f3, f5, f6, f7, edgeType);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(float f3, float f5, float f6, float f7) {
        return getDelegate().clipRect(f3, f5, f6, f7);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(float f3, float f5, float f6, float f7) {
        return getDelegate().quickReject(f3, f5, f6, f7);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(int i4, int i5, int i6, int i7) {
        return getDelegate().clipRect(i4, i5, i6, i7);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        i.e(bitmap, "bitmap");
        i.e(rectF, "dst");
        this.solidPaint.setColor(sampleBitmapColor(bitmap, paint, rect));
        this.solidPaint.setColorFilter(null);
        getDelegate().drawRect(rectF, this.solidPaint);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(Picture picture, Rect rect) {
        i.e(picture, "picture");
        i.e(rect, "dst");
        this.solidPaint.setColorFilter(null);
        this.solidPaint.setColor(-16777216);
        getDelegate().drawRect(rect, this.solidPaint);
    }

    @Override // android.graphics.Canvas
    public void drawRect(float f3, float f5, float f6, float f7, Paint paint) {
        i.e(paint, "paint");
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        getDelegate().drawRect(f3, f5, f6, f7, paint);
        paint.setShader(bitmapShaderRemoveBitmapShader);
    }

    @Override // android.graphics.Canvas
    public void drawText(CharSequence charSequence, int i4, int i5, float f3, float f5, Paint paint) {
        i.e(charSequence, "text");
        i.e(paint, "paint");
        paint.getTextBounds(charSequence.toString(), 0, charSequence.length(), this.tmpRect);
        drawMaskedText(paint, f3, f5);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(float f3, float f5, float f6, float f7, Paint paint, int i4) {
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        int iSaveLayer = getDelegate().saveLayer(f3, f5, f6, f7, paint, i4);
        if (paint == null) {
            return iSaveLayer;
        }
        paint.setShader(bitmapShaderRemoveBitmapShader);
        return iSaveLayer;
    }

    @Override // android.graphics.Canvas
    public int saveLayer(float f3, float f5, float f6, float f7, Paint paint) {
        BitmapShader bitmapShaderRemoveBitmapShader = removeBitmapShader(paint);
        int iSaveLayer = getDelegate().saveLayer(f3, f5, f6, f7, paint);
        if (paint == null) {
            return iSaveLayer;
        }
        paint.setShader(bitmapShaderRemoveBitmapShader);
        return iSaveLayer;
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        i.e(bitmap, "bitmap");
        i.e(rect2, "dst");
        this.solidPaint.setColor(sampleBitmapColor(bitmap, paint, rect));
        this.solidPaint.setColorFilter(null);
        getDelegate().drawRect(rect2, this.solidPaint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        i.e(bitmap, "bitmap");
        i.e(matrix, "matrix");
        this.solidPaint.setColor(sampleBitmapColor(bitmap, paint, null));
        this.solidPaint.setColorFilter(null);
        int iSave = getDelegate().save();
        getDelegate().setMatrix(matrix);
        getDelegate().drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.solidPaint);
        getDelegate().restoreToCount(iSave);
    }
}
