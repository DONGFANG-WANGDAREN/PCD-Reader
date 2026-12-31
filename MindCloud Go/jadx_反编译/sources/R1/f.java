package R1;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.OverScroller;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.SizeF;

/* JADX INFO: loaded from: classes.dex */
public final class f implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f1630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f1631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public GestureDetector f1632m;
    public ScaleGestureDetector n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1635q;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        h hVar = this.f1630k;
        if (!hVar.f1658H) {
            return false;
        }
        if (hVar.getZoom() < hVar.getMidZoom()) {
            hVar.f1676o.g(motionEvent.getX(), motionEvent.getY(), hVar.u, hVar.getMidZoom());
            return true;
        }
        if (hVar.getZoom() >= hVar.getMaxZoom()) {
            hVar.f1676o.g(hVar.getWidth() / 2, hVar.getHeight() / 2, hVar.u, hVar.f1673k);
            return true;
        }
        hVar.f1676o.g(motionEvent.getX(), motionEvent.getY(), hVar.u, hVar.getMaxZoom());
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        c cVar = this.f1631l;
        cVar.f1620b = false;
        ((OverScroller) cVar.f1623f).forceFinished(true);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0142  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r7 < (r8 - r3.getHeight())) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r7 < (r8 - r3.getWidth())) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        r11 = (int) r3.getCurrentXOffset();
        r12 = (int) r3.getCurrentYOffset();
        r4 = r3.f1678q;
        r5 = -r4.e(r3.getZoom(), r3.getCurrentPage());
        r7 = r5 - r4.d(r3.getZoom(), r3.getCurrentPage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        if (r3.f1656F == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007b, code lost:
    
        r4 = -((r4.b().f4700a * r3.u) - r3.getWidth());
        r7 = r7 + r3.getHeight();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
    
        r7 = r7 + r3.getWidth();
        r3 = -((r4.b().f4701b * r3.u) - r3.getHeight());
        r9 = r5;
        r5 = 0.0f;
        r4 = r7;
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ad, code lost:
    
        r3 = r19.f1631l;
        r3.h();
        r3.f1620b = true;
        ((android.widget.OverScroller) r3.f1623f).fling(r11, r12, (int) r22, (int) r23, (int) r4, (int) r9, (int) r7, (int) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c8, code lost:
    
        return true;
     */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f5) {
        float f6;
        float zoom;
        int height;
        boolean z4;
        float x;
        float x4;
        c cVar;
        float f7;
        h hVar;
        h hVar2 = this.f1630k;
        if (!hVar2.f1657G) {
            return false;
        }
        if (!hVar2.f1668S) {
            int currentXOffset = (int) hVar2.getCurrentXOffset();
            int currentYOffset = (int) hVar2.getCurrentYOffset();
            k kVar = hVar2.f1678q;
            if (hVar2.f1656F) {
                f6 = -((kVar.b().f4700a * hVar2.u) - hVar2.getWidth());
                zoom = kVar.f1709p * hVar2.getZoom();
                height = hVar2.getHeight();
            } else {
                f6 = -((kVar.f1709p * hVar2.getZoom()) - hVar2.getWidth());
                zoom = kVar.b().f4701b * hVar2.u;
                height = hVar2.getHeight();
            }
            float f8 = -(zoom - height);
            c cVar2 = this.f1631l;
            cVar2.h();
            cVar2.f1620b = true;
            ((OverScroller) cVar2.f1623f).fling(currentXOffset, currentYOffset, (int) f3, (int) f5, (int) f6, 0, (int) f8, 0);
            return true;
        }
        float f9 = -hVar2.f1678q.e(hVar2.u, hVar2.f1679r);
        float fD = f9 - hVar2.f1678q.d(hVar2.u, hVar2.f1679r);
        float f10 = 0.0f;
        if (hVar2.f1656F) {
            float f11 = hVar2.f1681t;
            if (f9 > f11) {
            }
            float fAbs = Math.abs(f3);
            float fAbs2 = Math.abs(f5);
            z4 = hVar2.f1656F;
            if (z4 ? fAbs > fAbs2 : fAbs2 > fAbs) {
                int i4 = -1;
                if (z4 ? f3 <= 0.0f : f5 <= 0.0f) {
                }
                if (z4) {
                    x = motionEvent2.getY();
                    x4 = motionEvent.getY();
                } else {
                    x = motionEvent2.getX();
                    x4 = motionEvent.getX();
                }
                float f12 = x - x4;
                int iMax = Math.max(0, Math.min(hVar2.getPageCount() - 1, hVar2.i(hVar2.getCurrentXOffset() - (hVar2.getZoom() * f12), hVar2.getCurrentYOffset() - (hVar2.getZoom() * f12)) + i4));
                float fR = hVar2.r(iMax, hVar2.j(iMax));
                cVar = this.f1631l;
                f7 = -fR;
                hVar = (h) cVar.d;
                if (hVar.f1656F) {
                    cVar.f(hVar.getCurrentYOffset(), f7);
                } else {
                    cVar.e(hVar.getCurrentXOffset(), f7);
                }
                cVar.f1621c = true;
            }
            return true;
        }
        float f13 = hVar2.f1680s;
        if (f9 > f13) {
        }
        float fAbs3 = Math.abs(f3);
        float fAbs4 = Math.abs(f5);
        z4 = hVar2.f1656F;
        if (z4) {
            int i5 = -1;
            i5 = z4 ? 1 : 1;
            if (z4) {
                x = motionEvent2.getY();
                x4 = motionEvent.getY();
            } else {
                x = motionEvent2.getX();
                x4 = motionEvent.getX();
            }
            float f14 = x - x4;
            int iMax2 = Math.max(0, Math.min(hVar2.getPageCount() - 1, hVar2.i(hVar2.getCurrentXOffset() - (hVar2.getZoom() * f14), hVar2.getCurrentYOffset() - (hVar2.getZoom() * f14)) + i5));
            float fR2 = hVar2.r(iMax2, hVar2.j(iMax2));
            cVar = this.f1631l;
            f7 = -fR2;
            hVar = (h) cVar.d;
            if (hVar.f1656F) {
                cVar.f(hVar.getCurrentYOffset(), f7);
            } else {
                cVar.e(hVar.getCurrentXOffset(), f7);
            }
            cVar.f1621c = true;
        } else {
            int i6 = -1;
            if (z4) {
            }
            if (z4) {
                x = motionEvent2.getY();
                x4 = motionEvent.getY();
            } else {
                x = motionEvent2.getX();
                x4 = motionEvent.getX();
            }
            float f15 = x - x4;
            int iMax3 = Math.max(0, Math.min(hVar2.getPageCount() - 1, hVar2.i(hVar2.getCurrentXOffset() - (hVar2.getZoom() * f15), hVar2.getCurrentYOffset() - (hVar2.getZoom() * f15)) + i6));
            float fR3 = hVar2.r(iMax3, hVar2.j(iMax3));
            cVar = this.f1631l;
            f7 = -fR3;
            hVar = (h) cVar.d;
            if (hVar.f1656F) {
                cVar.f(hVar.getCurrentYOffset(), f7);
            } else {
                cVar.e(hVar.getCurrentXOffset(), f7);
            }
            cVar.f1621c = true;
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        this.f1630k.f1651A.getClass();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        h hVar = this.f1630k;
        float zoom = hVar.getZoom() * scaleFactor;
        float fMin = Math.min(1.0f, hVar.getMinZoom());
        float fMin2 = Math.min(10.0f, hVar.getMaxZoom());
        if (zoom < fMin) {
            scaleFactor = fMin / hVar.getZoom();
        } else if (zoom > fMin2) {
            scaleFactor = fMin2 / hVar.getZoom();
        }
        hVar.s(hVar.u * scaleFactor, new PointF(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY()));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.f1634p = true;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.f1630k.m();
        this.f1630k.getScrollHandle();
        this.f1634p = false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f5) {
        this.f1633o = true;
        h hVar = this.f1630k;
        if (hVar.u != hVar.f1673k || hVar.f1657G) {
            hVar.n(hVar.f1680s + (-f3), hVar.f1681t + (-f5));
        }
        if (this.f1634p && !hVar.f1663N) {
            return true;
        }
        hVar.l();
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        int iH;
        int iE;
        h hVar = this.f1630k;
        hVar.f1651A.getClass();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        k kVar = hVar.f1678q;
        if (kVar == null) {
            hVar.getScrollHandle();
        } else {
            PdfiumCore pdfiumCore = kVar.f1698b;
            float f3 = x + (-hVar.getCurrentXOffset());
            float f5 = y + (-hVar.getCurrentYOffset());
            int iC = kVar.c(hVar.f1656F ? f5 : f3, hVar.getZoom());
            SizeF sizeFG = kVar.g(hVar.getZoom(), iC);
            if (hVar.f1656F) {
                iE = (int) kVar.h(hVar.getZoom(), iC);
                iH = (int) kVar.e(hVar.getZoom(), iC);
            } else {
                iH = (int) kVar.h(hVar.getZoom(), iC);
                iE = (int) kVar.e(hVar.getZoom(), iC);
            }
            for (PdfDocument.Link link : pdfiumCore.d(kVar.f1697a, kVar.a(iC))) {
                int i4 = (int) sizeFG.f4700a;
                int i5 = (int) sizeFG.f4701b;
                RectF rectF = link.f4692a;
                SizeF sizeF = sizeFG;
                int iA = kVar.a(iC);
                int i6 = iC;
                PdfDocument pdfDocument = kVar.f1697a;
                k kVar2 = kVar;
                PdfiumCore pdfiumCore2 = pdfiumCore;
                Point pointG = pdfiumCore2.g(pdfDocument, iA, iE, iH, i4, i5, rectF.left, rectF.top);
                pdfiumCore = pdfiumCore2;
                Point pointG2 = pdfiumCore.g(pdfDocument, iA, iE, iH, i4, i5, rectF.right, rectF.bottom);
                RectF rectF2 = new RectF(pointG.x, pointG.y, pointG2.x, pointG2.y);
                rectF2.sort();
                if (rectF2.contains(f3, f5)) {
                    Q2.b bVar = hVar.f1651A;
                    V1.a aVar = new V1.a();
                    aVar.f2493a = link;
                    T1.b bVar2 = (T1.b) bVar.f1404o;
                    if (bVar2 != null) {
                        bVar2.a(aVar);
                    }
                } else {
                    kVar = kVar2;
                    iC = i6;
                    sizeFG = sizeF;
                }
            }
            hVar.getScrollHandle();
        }
        hVar.performClick();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f1635q) {
            return false;
        }
        boolean z4 = this.f1632m.onTouchEvent(motionEvent) || this.n.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 && this.f1633o) {
            this.f1633o = false;
            h hVar = this.f1630k;
            hVar.m();
            this.f1630k.getScrollHandle();
            c cVar = this.f1631l;
            if (!cVar.f1620b && !cVar.f1621c) {
                hVar.o();
            }
        }
        return z4;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
