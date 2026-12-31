package io.sentry.android.replay.util;

import K3.f;
import K3.i;
import K3.j;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p092v3.d;
import p093w.k;
import p097w3.a;
import p097w3.b;
import p097w3.c;
import p100x3.o;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"UseKtx"})
public final class MaskRenderer implements Closeable {
    private static final float MASK_CORNER_RADIUS = 10.0f;
    private final a lazySinglePixelBitmap;
    private final a maskingPaint$delegate;
    private final a singlePixelBitmapCanvas$delegate;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.util.MaskRenderer$renderMasks$2, reason: invalid class name */
    public static final class AnonymousClass2 extends j implements Function1 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Canvas $canvas;
        final /* synthetic */ List<Rect> $maskedRects;
        final /* synthetic */ Matrix $scaleMatrix;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Bitmap bitmap, Matrix matrix, List<Rect> list, Canvas canvas) {
            super(1);
            this.$bitmap = bitmap;
            this.$scaleMatrix = matrix;
            this.$maskedRects = list;
            this.$canvas = canvas;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(ViewHierarchyNode viewHierarchyNode) {
            c cVar;
            Integer dominantColor;
            i.e(viewHierarchyNode, "node");
            if (viewHierarchyNode.getShouldMask() && viewHierarchyNode.getWidth() > 0 && viewHierarchyNode.getHeight() > 0) {
                if (viewHierarchyNode.getVisibleRect() == null) {
                    return Boolean.FALSE;
                }
                if (viewHierarchyNode instanceof ViewHierarchyNode.ImageViewHierarchyNode) {
                    cVar = new c(d.h(viewHierarchyNode.getVisibleRect()), Integer.valueOf(MaskRenderer.this.dominantColorForRect(this.$bitmap, viewHierarchyNode.getVisibleRect(), this.$scaleMatrix)));
                } else {
                    if (viewHierarchyNode instanceof ViewHierarchyNode.TextViewHierarchyNode) {
                        ViewHierarchyNode.TextViewHierarchyNode textViewHierarchyNode = (ViewHierarchyNode.TextViewHierarchyNode) viewHierarchyNode;
                        TextLayout layout = textViewHierarchyNode.getLayout();
                        cVar = new c(ViewsKt.getVisibleRects(textViewHierarchyNode.getLayout(), viewHierarchyNode.getVisibleRect(), textViewHierarchyNode.getPaddingLeft(), textViewHierarchyNode.getPaddingTop()), Integer.valueOf(((layout == null || (dominantColor = layout.getDominantTextColor()) == null) && (dominantColor = textViewHierarchyNode.getDominantColor()) == null) ? -16777216 : dominantColor.intValue()));
                    } else {
                        cVar = new c(d.h(viewHierarchyNode.getVisibleRect()), -16777216);
                    }
                }
                List list = (List) cVar.f9080k;
                MaskRenderer.this.getMaskingPaint().setColor(((Number) cVar.f9081l).intValue());
                Canvas canvas = this.$canvas;
                MaskRenderer maskRenderer = MaskRenderer.this;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    canvas.drawRoundRect(new RectF((Rect) it.next()), MaskRenderer.MASK_CORNER_RADIUS, MaskRenderer.MASK_CORNER_RADIUS, maskRenderer.getMaskingPaint());
                }
                this.$maskedRects.addAll(list);
            }
            return Boolean.TRUE;
        }
    }

    public MaskRenderer() {
        b[] bVarArr = b.f9079k;
        this.lazySinglePixelBitmap = k.g(MaskRenderer$lazySinglePixelBitmap$1.INSTANCE);
        this.singlePixelBitmapCanvas$delegate = k.g(new MaskRenderer$singlePixelBitmapCanvas$2(this));
        this.maskingPaint$delegate = k.g(MaskRenderer$maskingPaint$2.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dominantColorForRect(Bitmap bitmap, Rect rect, Matrix matrix) {
        if (bitmap.isRecycled() || getSinglePixelBitmap$sentry_android_replay_release().isRecycled()) {
            return -16777216;
        }
        Rect rect2 = new Rect(rect);
        RectF rectF = new RectF(rect2);
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        rectF.round(rect2);
        getSinglePixelBitmapCanvas().drawBitmap(bitmap, rect2, new Rect(0, 0, 1, 1), (Paint) null);
        return getSinglePixelBitmap$sentry_android_replay_release().getPixel(0, 0);
    }

    public static /* synthetic */ int dominantColorForRect$default(MaskRenderer maskRenderer, Bitmap bitmap, Rect rect, Matrix matrix, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            matrix = null;
        }
        return maskRenderer.dominantColorForRect(bitmap, rect, matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Paint getMaskingPaint() {
        return (Paint) this.maskingPaint$delegate.getValue();
    }

    private final Canvas getSinglePixelBitmapCanvas() {
        return (Canvas) this.singlePixelBitmapCanvas$delegate.getValue();
    }

    public static /* synthetic */ List renderMasks$default(MaskRenderer maskRenderer, Bitmap bitmap, ViewHierarchyNode viewHierarchyNode, Matrix matrix, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            matrix = null;
        }
        return maskRenderer.renderMasks(bitmap, viewHierarchyNode, matrix);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.lazySinglePixelBitmap.a() || getSinglePixelBitmap$sentry_android_replay_release().isRecycled()) {
            return;
        }
        getSinglePixelBitmap$sentry_android_replay_release().recycle();
    }

    public final Bitmap getSinglePixelBitmap$sentry_android_replay_release() {
        return (Bitmap) this.lazySinglePixelBitmap.getValue();
    }

    public final List<Rect> renderMasks(Bitmap bitmap, ViewHierarchyNode viewHierarchyNode, Matrix matrix) {
        i.e(bitmap, "bitmap");
        i.e(viewHierarchyNode, "viewHierarchy");
        if (bitmap.isRecycled()) {
            return o.f9257k;
        }
        ArrayList arrayList = new ArrayList();
        Canvas canvas = new Canvas(bitmap);
        if (matrix != null) {
            canvas.setMatrix(matrix);
        }
        viewHierarchyNode.traverse(new AnonymousClass2(bitmap, matrix, arrayList, canvas));
        return arrayList;
    }
}
