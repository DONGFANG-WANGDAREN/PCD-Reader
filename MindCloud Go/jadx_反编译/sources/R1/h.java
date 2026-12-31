package R1;

import E.C0013n;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.HandlerThread;
import android.util.TypedValue;
import android.widget.OverScroller;
import android.widget.RelativeLayout;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import com.shockwave.pdfium.util.SizeF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class h extends RelativeLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Q2.b f1651A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Paint f1652B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Y1.a f1653C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f1654D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f1655E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f1656F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f1657G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f1658H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f1659I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f1660J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public PdfiumCore f1661K;
    public boolean L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f1662M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f1663N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f1664O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public PaintFlagsDrawFilter f1665P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f1666Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f1667R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f1668S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public ArrayList f1669T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f1670U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public g f1671V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f1672W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1673k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1674l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1675m;
    public B2.b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f1676o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f1677p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public k f1678q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1679r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1680s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1681t;
    public float u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1682v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f1683w;
    public HandlerThread x;
    public m y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public j f1684z;

    /* JADX INFO: Access modifiers changed from: private */
    public void setAutoSpacing(boolean z4) {
        this.f1667R = z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultPage(int i4) {
        this.f1655E = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitEachPage(boolean z4) {
        this.f1654D = z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageFitPolicy(Y1.a aVar) {
        this.f1653C = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpacing(int i4) {
        this.f1666Q = (int) TypedValue.applyDimension(1, i4, getContext().getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwipeVertical(boolean z4) {
        this.f1656F = z4;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i4) {
        k kVar = this.f1678q;
        if (kVar == null) {
            return true;
        }
        if (this.f1656F) {
            if (i4 < 0 && this.f1680s < 0.0f) {
                return true;
            }
            if (i4 > 0) {
                return (kVar.b().f4700a * this.u) + this.f1680s > ((float) getWidth());
            }
            return false;
        }
        if (i4 < 0 && this.f1680s < 0.0f) {
            return true;
        }
        if (i4 <= 0) {
            return false;
        }
        return (kVar.f1709p * this.u) + this.f1680s > ((float) getWidth());
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i4) {
        k kVar = this.f1678q;
        if (kVar == null) {
            return true;
        }
        if (!this.f1656F) {
            if (i4 < 0 && this.f1681t < 0.0f) {
                return true;
            }
            if (i4 > 0) {
                return (kVar.b().f4701b * this.u) + this.f1681t > ((float) getHeight());
            }
            return false;
        }
        if (i4 < 0 && this.f1681t < 0.0f) {
            return true;
        }
        if (i4 <= 0) {
            return false;
        }
        return (kVar.f1709p * this.u) + this.f1681t > ((float) getHeight());
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        if (isInEditMode()) {
            return;
        }
        c cVar = this.f1676o;
        h hVar = (h) cVar.d;
        OverScroller overScroller = (OverScroller) cVar.f1623f;
        if (overScroller.computeScrollOffset()) {
            hVar.n(overScroller.getCurrX(), overScroller.getCurrY());
            hVar.l();
        } else if (cVar.f1620b) {
            cVar.f1620b = false;
            hVar.m();
            cVar.a();
            hVar.o();
        }
    }

    public int getCurrentPage() {
        return this.f1679r;
    }

    public float getCurrentXOffset() {
        return this.f1680s;
    }

    public float getCurrentYOffset() {
        return this.f1681t;
    }

    public PdfDocument.Meta getDocumentMeta() {
        PdfDocument pdfDocument;
        k kVar = this.f1678q;
        if (kVar == null || (pdfDocument = kVar.f1697a) == null) {
            return null;
        }
        return kVar.f1698b.b(pdfDocument);
    }

    public float getMaxZoom() {
        return this.f1675m;
    }

    public float getMidZoom() {
        return this.f1674l;
    }

    public float getMinZoom() {
        return this.f1673k;
    }

    public int getPageCount() {
        k kVar = this.f1678q;
        if (kVar == null) {
            return 0;
        }
        return kVar.f1699c;
    }

    public Y1.a getPageFitPolicy() {
        return this.f1653C;
    }

    public float getPositionOffset() {
        float f3;
        float f5;
        int width;
        if (this.f1656F) {
            f3 = -this.f1681t;
            f5 = this.f1678q.f1709p * this.u;
            width = getHeight();
        } else {
            f3 = -this.f1680s;
            f5 = this.f1678q.f1709p * this.u;
            width = getWidth();
        }
        float f6 = f3 / (f5 - width);
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        return f6;
    }

    public W1.a getScrollHandle() {
        return null;
    }

    public int getSpacingPx() {
        return this.f1666Q;
    }

    public List<PdfDocument.Bookmark> getTableOfContents() {
        k kVar = this.f1678q;
        if (kVar == null) {
            return Collections.EMPTY_LIST;
        }
        PdfDocument pdfDocument = kVar.f1697a;
        return pdfDocument == null ? new ArrayList() : kVar.f1698b.f(pdfDocument);
    }

    public float getZoom() {
        return this.u;
    }

    public final void h(Canvas canvas, V1.b bVar) {
        float fE;
        float fE2;
        RectF rectF = bVar.f2496c;
        int i4 = bVar.f2494a;
        Bitmap bitmap = bVar.f2495b;
        if (bitmap.isRecycled()) {
            return;
        }
        SizeF sizeFF = this.f1678q.f(i4);
        if (this.f1656F) {
            fE2 = this.f1678q.e(this.u, i4);
            fE = ((this.f1678q.b().f4700a - sizeFF.f4700a) * this.u) / 2.0f;
        } else {
            fE = this.f1678q.e(this.u, i4);
            fE2 = ((this.f1678q.b().f4701b - sizeFF.f4701b) * this.u) / 2.0f;
        }
        canvas.translate(fE, fE2);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        float f3 = rectF.left;
        float f5 = sizeFF.f4700a;
        float f6 = sizeFF.f4701b;
        float f7 = f3 * f5;
        float f8 = this.u;
        float f9 = f7 * f8;
        float f10 = rectF.top * f6 * f8;
        RectF rectF2 = new RectF((int) f9, (int) f10, (int) (f9 + (rectF.width() * sizeFF.f4700a * this.u)), (int) (f10 + (rectF.height() * f6 * this.u)));
        float f11 = this.f1680s + fE;
        float f12 = this.f1681t + fE2;
        if (rectF2.left + f11 >= getWidth() || f11 + rectF2.right <= 0.0f || rectF2.top + f12 >= getHeight() || f12 + rectF2.bottom <= 0.0f) {
            canvas.translate(-fE, -fE2);
        } else {
            canvas.drawBitmap(bitmap, rect, rectF2, this.f1652B);
            canvas.translate(-fE, -fE2);
        }
    }

    public final int i(float f3, float f5) {
        boolean z4 = this.f1656F;
        if (z4) {
            f3 = f5;
        }
        float height = z4 ? getHeight() : getWidth();
        if (f3 > -1.0f) {
            return 0;
        }
        k kVar = this.f1678q;
        float f6 = this.u;
        return f3 < ((-(kVar.f1709p * f6)) + height) + 1.0f ? kVar.f1699c - 1 : kVar.c(-(f3 - (height / 2.0f)), f6);
    }

    public final int j(int i4) {
        if (!this.f1660J || i4 < 0) {
            return 4;
        }
        float f3 = this.f1656F ? this.f1681t : this.f1680s;
        float f5 = -this.f1678q.e(this.u, i4);
        int height = this.f1656F ? getHeight() : getWidth();
        float fD = this.f1678q.d(this.u, i4);
        float f6 = height;
        if (f6 >= fD) {
            return 2;
        }
        if (f3 >= f5) {
            return 1;
        }
        return f5 - fD > f3 - f6 ? 3 : 4;
    }

    public final void k(int i4) {
        k kVar = this.f1678q;
        if (kVar == null) {
            return;
        }
        if (i4 <= 0) {
            i4 = 0;
        } else {
            int i5 = kVar.f1699c;
            if (i4 >= i5) {
                i4 = i5 - 1;
            }
        }
        float f3 = i4 == 0 ? 0.0f : -kVar.e(this.u, i4);
        if (this.f1656F) {
            n(this.f1680s, f3);
        } else {
            n(f3, this.f1681t);
        }
        q(i4);
    }

    public final void l() {
        float f3;
        int width;
        if (this.f1678q.f1699c == 0) {
            return;
        }
        if (this.f1656F) {
            f3 = this.f1681t;
            width = getHeight();
        } else {
            f3 = this.f1680s;
            width = getWidth();
        }
        int iC = this.f1678q.c(-(f3 - (width / 2.0f)), this.u);
        if (iC < 0 || iC > this.f1678q.f1699c - 1 || iC == getCurrentPage()) {
            m();
        } else {
            q(iC);
        }
    }

    public final void m() {
        m mVar;
        int i4;
        int i5;
        int i6;
        boolean z4;
        V1.b bVar;
        V1.b bVar2;
        boolean z5;
        float f3;
        float fE;
        float f5;
        float f6;
        float f7;
        float f8;
        if (this.f1678q == null || (mVar = this.y) == null) {
            return;
        }
        mVar.removeMessages(1);
        B2.b bVar3 = this.n;
        synchronized (bVar3.f164o) {
            ((PriorityQueue) bVar3.f162l).addAll((PriorityQueue) bVar3.f163m);
            ((PriorityQueue) bVar3.f163m).clear();
        }
        j jVar = this.f1684z;
        jVar.f1689b = 1;
        float currentXOffset = jVar.f1688a.getCurrentXOffset();
        float f9 = 0.0f;
        if (currentXOffset > 0.0f) {
            currentXOffset = 0.0f;
        }
        jVar.f1690c = -currentXOffset;
        float currentYOffset = jVar.f1688a.getCurrentYOffset();
        if (currentYOffset > 0.0f) {
            currentYOffset = 0.0f;
        }
        jVar.d = -currentYOffset;
        float f10 = jVar.f1695j;
        float f11 = -jVar.f1690c;
        float f12 = f11 + f10;
        float width = (f11 - jVar.f1688a.getWidth()) - f10;
        float f13 = -jVar.d;
        float f14 = f13 + f10;
        float height = (f13 - jVar.f1688a.getHeight()) - f10;
        h hVar = jVar.f1688a;
        if (f12 > 0.0f) {
            f12 = 0.0f;
        }
        float f15 = -f12;
        if (f14 > 0.0f) {
            f14 = 0.0f;
        }
        float f16 = -f14;
        if (width > 0.0f) {
            width = 0.0f;
        }
        float f17 = -width;
        if (height > 0.0f) {
            height = 0.0f;
        }
        float f18 = -height;
        boolean z6 = hVar.f1656F;
        float f19 = z6 ? f16 : f15;
        float f20 = z6 ? f18 : f17;
        int iC = hVar.f1678q.c(f19, hVar.getZoom());
        int iC2 = hVar.f1678q.c(f20, hVar.getZoom());
        int i7 = (iC2 - iC) + 1;
        LinkedList linkedList = new LinkedList();
        int i8 = iC;
        while (i8 <= iC2) {
            float f21 = f9;
            i iVar = new i();
            C0013n c0013n = new C0013n(1);
            iVar.f1686b = c0013n;
            C0013n c0013n2 = new C0013n(2);
            iVar.f1687c = c0013n2;
            C0013n c0013n3 = new C0013n(2);
            iVar.d = c0013n3;
            iVar.f1685a = i8;
            if (i8 != iC) {
                f3 = f17;
                if (i8 == iC2) {
                    float fE2 = hVar.f1678q.e(hVar.getZoom(), i8);
                    if (hVar.f1656F) {
                        f6 = fE2;
                        fE2 = f15;
                    } else {
                        f6 = f16;
                    }
                    f5 = fE2;
                    fE = f6;
                    f18 = f18;
                } else {
                    fE = hVar.f1678q.e(hVar.getZoom(), i8);
                    SizeF sizeFG = hVar.f1678q.g(hVar.getZoom(), i8);
                    if (hVar.f1656F) {
                        f18 = fE + sizeFG.f4701b;
                        f5 = f15;
                    } else {
                        f17 = fE + sizeFG.f4700a;
                        f5 = fE;
                        fE = f16;
                    }
                }
                f17 = f3;
            } else if (i7 == 1) {
                f3 = f17;
                f5 = f15;
                fE = f16;
            } else {
                f3 = f17;
                float fE3 = hVar.f1678q.e(hVar.getZoom(), i8);
                SizeF sizeFG2 = hVar.f1678q.g(hVar.getZoom(), i8);
                if (hVar.f1656F) {
                    f8 = fE3 + sizeFG2.f4701b;
                    f7 = f3;
                } else {
                    f7 = fE3 + sizeFG2.f4700a;
                    f8 = f18;
                }
                f18 = f8;
                f5 = f15;
                fE = f16;
                f17 = f7;
            }
            float f22 = f17;
            SizeF sizeFF = hVar.f1678q.f(iVar.f1685a);
            float f23 = 1.0f / sizeFF.f4700a;
            float zoom = ((1.0f / sizeFF.f4701b) * 256.0f) / hVar.getZoom();
            float zoom2 = (f23 * 256.0f) / hVar.getZoom();
            float f24 = f15;
            c0013n.f308b = ((int) (((double) (1.0f / zoom)) + 16384.999999999996d)) - 16384;
            c0013n.f309c = ((int) (((double) (1.0f / zoom2)) + 16384.999999999996d)) - 16384;
            SizeF sizeFG3 = hVar.f1678q.g(hVar.getZoom(), iVar.f1685a);
            float f25 = sizeFG3.f4701b / c0013n.f308b;
            float f26 = sizeFG3.f4700a / c0013n.f309c;
            float fH = hVar.f1678q.h(hVar.getZoom(), i8);
            if (hVar.f1656F) {
                c0013n2.f308b = V.i.i(Math.abs(fE - hVar.f1678q.e(hVar.getZoom(), iVar.f1685a)) / f25);
                float f27 = f5 - fH;
                if (f27 < f21) {
                    f27 = f21;
                }
                c0013n2.f309c = V.i.i(f27 / f26);
                c0013n3.f308b = ((int) (((double) (Math.abs(f18 - hVar.f1678q.e(hVar.getZoom(), iVar.f1685a)) / f25)) + 16384.999999999996d)) - 16384;
                float f28 = f22 - fH;
                if (f28 < f21) {
                    f28 = f21;
                }
                c0013n3.f309c = V.i.i(f28 / f26);
            } else {
                c0013n2.f309c = V.i.i(Math.abs(f5 - hVar.f1678q.e(hVar.getZoom(), iVar.f1685a)) / f26);
                float f29 = fE - fH;
                if (f29 < f21) {
                    f29 = f21;
                }
                c0013n2.f308b = V.i.i(f29 / f25);
                c0013n3.f309c = V.i.i(Math.abs(f22 - hVar.f1678q.e(hVar.getZoom(), iVar.f1685a)) / f26);
                float f30 = f18 - fH;
                if (f30 < f21) {
                    f30 = f21;
                }
                c0013n3.f308b = V.i.i(f30 / f25);
            }
            linkedList.add(iVar);
            i8++;
            f9 = f21;
            f17 = f3;
            f15 = f24;
        }
        float f31 = f9;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            int i9 = ((i) it.next()).f1685a;
            SizeF sizeFF2 = jVar.f1688a.f1678q.f(i9);
            float f32 = sizeFF2.f4700a;
            float f33 = k2.a.f7263c;
            float f34 = f32 * f33;
            float f35 = sizeFF2.f4701b * f33;
            B2.b bVar4 = jVar.f1688a.n;
            RectF rectF = jVar.f1694i;
            bVar4.getClass();
            V1.b bVar5 = new V1.b(i9, null, rectF, true, 0);
            synchronized (((ArrayList) bVar4.n)) {
                try {
                    Iterator it2 = ((ArrayList) bVar4.n).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((V1.b) it2.next()).equals(bVar5)) {
                                break;
                            }
                        } else {
                            h hVar2 = jVar.f1688a;
                            hVar2.y.a(i9, f34, f35, jVar.f1694i, true, 0, hVar2.L, hVar2.f1662M);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Iterator it3 = linkedList.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            i iVar2 = (i) it3.next();
            C0013n c0013n4 = iVar2.f1686b;
            float f36 = 1.0f / c0013n4.f309c;
            jVar.f1691e = f36;
            float f37 = 1.0f / c0013n4.f308b;
            jVar.f1692f = f37;
            jVar.g = 256.0f / f36;
            jVar.f1693h = 256.0f / f37;
            int i11 = iVar2.f1685a;
            C0013n c0013n5 = iVar2.f1687c;
            int i12 = c0013n5.f308b;
            C0013n c0013n6 = iVar2.d;
            int i13 = c0013n6.f308b;
            int i14 = c0013n5.f309c;
            int i15 = c0013n6.f309c;
            int i16 = 120 - i10;
            int i17 = i12;
            int i18 = 0;
            while (true) {
                if (i17 > i13) {
                    it3 = it3;
                    break;
                }
                int i19 = i14;
                while (true) {
                    i4 = i18;
                    if (i19 <= i15) {
                        float f38 = jVar.f1691e;
                        float f39 = jVar.f1692f;
                        float f40 = i19 * f38;
                        float f41 = i17 * f39;
                        float f42 = jVar.g;
                        float f43 = jVar.f1693h;
                        if (f40 + f38 > 1.0f) {
                            f38 = 1.0f - f40;
                        }
                        if (f41 + f39 > 1.0f) {
                            f39 = 1.0f - f41;
                        }
                        float f44 = f42 * f38;
                        float f45 = f43 * f39;
                        RectF rectF2 = new RectF(f40, f41, f38 + f40, f39 + f41);
                        if (f44 <= f31 || f45 <= f31) {
                            i16 = i16;
                            i5 = i17;
                            i6 = i19;
                            z4 = false;
                        } else {
                            B2.b bVar6 = jVar.f1688a.n;
                            int i20 = jVar.f1689b;
                            bVar6.getClass();
                            V1.b bVar7 = new V1.b(i11, null, rectF2, false, 0);
                            synchronized (bVar6.f164o) {
                                try {
                                    Iterator it4 = ((PriorityQueue) bVar6.f162l).iterator();
                                    do {
                                        bVar = null;
                                        if (!it4.hasNext()) {
                                            bVar2 = null;
                                            break;
                                        }
                                        bVar2 = (V1.b) it4.next();
                                    } while (!bVar2.equals(bVar7));
                                    if (bVar2 != null) {
                                        ((PriorityQueue) bVar6.f162l).remove(bVar2);
                                        bVar2.f2497e = i20;
                                        ((PriorityQueue) bVar6.f163m).offer(bVar2);
                                        z5 = true;
                                    } else {
                                        for (V1.b bVar8 : (PriorityQueue) bVar6.f163m) {
                                            if (bVar8.equals(bVar7)) {
                                                bVar = bVar8;
                                                break;
                                            }
                                        }
                                        z5 = bVar != null;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (z5) {
                                i5 = i17;
                                i6 = i19;
                            } else {
                                h hVar3 = jVar.f1688a;
                                m mVar2 = hVar3.y;
                                int i21 = jVar.f1689b;
                                int i22 = i17;
                                boolean z7 = hVar3.L;
                                boolean z8 = hVar3.f1662M;
                                i5 = i22;
                                i6 = i19;
                                mVar2.a(i11, f44, f45, rectF2, false, i21, z7, z8);
                            }
                            jVar.f1689b++;
                            z4 = true;
                        }
                        if (z4) {
                            i4++;
                        }
                        i18 = i4;
                        if (i18 >= i16) {
                            break;
                        }
                        i19 = i6 + 1;
                        i17 = i5;
                        i16 = i16;
                        it3 = it3;
                    }
                }
                i17++;
                i18 = i4;
                it3 = it3;
            }
            i10 += i18;
            if (i10 >= 120) {
                break;
            } else {
                it3 = it3;
            }
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    public final void n(float f3, float f5) {
        float height;
        float f6;
        float width;
        float f7;
        if (this.f1656F) {
            float f8 = this.f1678q.b().f4700a * this.u;
            if (f8 < getWidth()) {
                width = getWidth() / 2;
                f8 /= 2.0f;
            } else {
                if (f3 > 0.0f) {
                    f3 = 0.0f;
                } else if (f3 + f8 < getWidth()) {
                    width = getWidth();
                }
                f7 = this.f1678q.f1709p * this.u;
                if (f7 < getHeight()) {
                    f5 = (getHeight() - f7) / 2.0f;
                } else if (f5 > 0.0f) {
                    f5 = 0.0f;
                } else if (f5 + f7 < getHeight()) {
                    f5 = (-f7) + getHeight();
                }
            }
            f3 = width - f8;
            f7 = this.f1678q.f1709p * this.u;
            if (f7 < getHeight()) {
                f5 = (getHeight() - f7) / 2.0f;
            } else if (f5 > 0.0f) {
                f5 = 0.0f;
            } else if (f5 + f7 < getHeight()) {
                f5 = (-f7) + getHeight();
            }
        } else {
            float f9 = this.f1678q.b().f4701b * this.u;
            if (f9 < getHeight()) {
                height = getHeight() / 2;
                f9 /= 2.0f;
            } else {
                if (f5 > 0.0f) {
                    f5 = 0.0f;
                } else if (f5 + f9 < getHeight()) {
                    height = getHeight();
                }
                f6 = this.f1678q.f1709p * this.u;
                if (f6 < getWidth()) {
                    f3 = (getWidth() - f6) / 2.0f;
                } else if (f3 > 0.0f) {
                    f3 = 0.0f;
                } else if (f3 + f6 < getWidth()) {
                    f3 = (-f6) + getWidth();
                }
            }
            f5 = height - f9;
            f6 = this.f1678q.f1709p * this.u;
            if (f6 < getWidth()) {
                f3 = (getWidth() - f6) / 2.0f;
            } else if (f3 > 0.0f) {
                f3 = 0.0f;
            } else if (f3 + f6 < getWidth()) {
                f3 = (-f6) + getWidth();
            }
        }
        this.f1680s = f3;
        this.f1681t = f5;
        getPositionOffset();
        Q2.b bVar = this.f1651A;
        getCurrentPage();
        bVar.getClass();
        invalidate();
    }

    public final void o() {
        k kVar;
        int i4;
        int iJ;
        c cVar = this.f1676o;
        if (!this.f1660J || (kVar = this.f1678q) == null || kVar.f1699c == 0 || (iJ = j((i4 = i(this.f1680s, this.f1681t)))) == 4) {
            return;
        }
        float fR = r(i4, iJ);
        if (this.f1656F) {
            cVar.f(this.f1681t, -fR);
        } else {
            cVar.e(this.f1680s, -fR);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.x == null) {
            this.x = new HandlerThread("PDF renderer");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        p();
        HandlerThread handlerThread = this.x;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.x = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (isInEditMode()) {
            return;
        }
        if (this.f1664O) {
            canvas.setDrawFilter(this.f1665P);
        }
        Drawable background = getBackground();
        if (background == null) {
            canvas.drawColor(this.f1659I ? -16777216 : -1);
        } else {
            background.draw(canvas);
        }
        if (!this.f1682v && this.f1672W == 3) {
            float f3 = this.f1680s;
            float f5 = this.f1681t;
            canvas.translate(f3, f5);
            B2.b bVar = this.n;
            synchronized (((ArrayList) bVar.n)) {
                arrayList = (ArrayList) bVar.n;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h(canvas, (V1.b) it.next());
            }
            B2.b bVar2 = this.n;
            synchronized (bVar2.f164o) {
                arrayList2 = new ArrayList((PriorityQueue) bVar2.f162l);
                arrayList2.addAll((PriorityQueue) bVar2.f163m);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                h(canvas, (V1.b) it2.next());
                this.f1651A.getClass();
            }
            Iterator it3 = this.f1669T.iterator();
            while (it3.hasNext()) {
                ((Integer) it3.next()).getClass();
                this.f1651A.getClass();
            }
            this.f1669T.clear();
            this.f1651A.getClass();
            canvas.translate(-f3, -f5);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        float f3;
        float f5;
        this.f1670U = true;
        g gVar = this.f1671V;
        if (gVar != null) {
            gVar.a();
        }
        if (isInEditMode() || this.f1672W != 3) {
            return;
        }
        float f6 = (i6 * 0.5f) + (-this.f1680s);
        float f7 = (i7 * 0.5f) + (-this.f1681t);
        if (this.f1656F) {
            f3 = f6 / this.f1678q.b().f4700a;
            f5 = this.f1678q.f1709p * this.u;
        } else {
            k kVar = this.f1678q;
            f3 = f6 / (kVar.f1709p * this.u);
            f5 = kVar.b().f4701b;
        }
        float f8 = f7 / f5;
        this.f1676o.h();
        this.f1678q.i(new Size(i4, i5));
        if (this.f1656F) {
            this.f1680s = (i4 * 0.5f) + ((-f3) * this.f1678q.b().f4700a);
            this.f1681t = (i5 * 0.5f) + (this.f1678q.f1709p * this.u * (-f8));
        } else {
            k kVar2 = this.f1678q;
            this.f1680s = (i4 * 0.5f) + (kVar2.f1709p * this.u * (-f3));
            this.f1681t = (i5 * 0.5f) + ((-f8) * kVar2.b().f4701b);
        }
        n(this.f1680s, this.f1681t);
        l();
    }

    public final void p() {
        PdfDocument pdfDocument;
        this.f1671V = null;
        this.f1676o.h();
        this.f1677p.f1635q = false;
        m mVar = this.y;
        if (mVar != null) {
            mVar.f1721e = false;
            mVar.removeMessages(1);
        }
        e eVar = this.f1683w;
        if (eVar != null) {
            eVar.cancel(true);
        }
        B2.b bVar = this.n;
        synchronized (bVar.f164o) {
            try {
                Iterator it = ((PriorityQueue) bVar.f162l).iterator();
                while (it.hasNext()) {
                    ((V1.b) it.next()).f2495b.recycle();
                }
                ((PriorityQueue) bVar.f162l).clear();
                Iterator it2 = ((PriorityQueue) bVar.f163m).iterator();
                while (it2.hasNext()) {
                    ((V1.b) it2.next()).f2495b.recycle();
                }
                ((PriorityQueue) bVar.f163m).clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (((ArrayList) bVar.n)) {
            try {
                Iterator it3 = ((ArrayList) bVar.n).iterator();
                while (it3.hasNext()) {
                    ((V1.b) it3.next()).f2495b.recycle();
                }
                ((ArrayList) bVar.n).clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k kVar = this.f1678q;
        if (kVar != null) {
            PdfiumCore pdfiumCore = kVar.f1698b;
            if (pdfiumCore != null && (pdfDocument = kVar.f1697a) != null) {
                pdfiumCore.a(pdfDocument);
            }
            kVar.f1697a = null;
            this.f1678q = null;
        }
        this.y = null;
        this.f1681t = 0.0f;
        this.f1680s = 0.0f;
        this.u = 1.0f;
        this.f1682v = true;
        this.f1651A = new Q2.b();
        this.f1672W = 1;
    }

    public final void q(int i4) {
        if (this.f1682v) {
            return;
        }
        k kVar = this.f1678q;
        if (i4 <= 0) {
            kVar.getClass();
            i4 = 0;
        } else {
            int i5 = kVar.f1699c;
            if (i4 >= i5) {
                i4 = i5 - 1;
            }
        }
        this.f1679r = i4;
        m();
        Q2.b bVar = this.f1651A;
        int i6 = this.f1679r;
        int i7 = this.f1678q.f1699c;
        U2.a aVar = (U2.a) bVar.n;
        if (aVar != null) {
            HashMap map = new HashMap();
            A2.j.o(i6, map, "page", i7, "total");
            aVar.f2334a.f2336l.a("onPageChanged", map, null);
        }
    }

    public final float r(int i4, int i5) {
        float fE = this.f1678q.e(this.u, i4);
        float height = this.f1656F ? getHeight() : getWidth();
        float fD = this.f1678q.d(this.u, i4);
        if (i5 == 2) {
            return (fD / 2.0f) + (fE - (height / 2.0f));
        }
        return i5 == 3 ? (fE - height) + fD : fE;
    }

    public final void s(float f3, PointF pointF) {
        float f5 = f3 / this.u;
        this.u = f3;
        float f6 = this.f1680s * f5;
        float f7 = this.f1681t * f5;
        float f8 = pointF.x;
        float f9 = (f8 - (f8 * f5)) + f6;
        float f10 = pointF.y;
        n(f9, (f10 - (f5 * f10)) + f7);
    }

    public void setMaxZoom(float f3) {
        this.f1675m = f3;
    }

    public void setMidZoom(float f3) {
        this.f1674l = f3;
    }

    public void setMinZoom(float f3) {
        this.f1673k = f3;
    }

    public void setNightMode(boolean z4) {
        Paint paint = this.f1652B;
        this.f1659I = z4;
        if (z4) {
            paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        } else {
            paint.setColorFilter(null);
        }
    }

    public void setPageFling(boolean z4) {
        this.f1668S = z4;
    }

    public void setPageSnap(boolean z4) {
        this.f1660J = z4;
    }

    public void setPositionOffset(float f3) {
        if (this.f1656F) {
            n(this.f1680s, ((-(this.f1678q.f1709p * this.u)) + getHeight()) * f3);
        } else {
            n(((-(this.f1678q.f1709p * this.u)) + getWidth()) * f3, this.f1681t);
        }
        l();
    }

    public void setSwipeEnabled(boolean z4) {
        this.f1657G = z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollHandle(W1.a aVar) {
    }
}
