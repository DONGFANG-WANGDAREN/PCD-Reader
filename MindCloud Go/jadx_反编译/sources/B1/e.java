package B1;

import A2.j;
import E.K;
import E.M;
import E.N;
import E.O;
import E.P;
import E.Q;
import E.S;
import E.T;
import E.h0;
import K3.i;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import z1.k;
import z1.l;
import z1.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static z1.c a(l lVar, FoldingFeature foldingFeature) {
        z1.b bVar;
        z1.b bVar2;
        int type = foldingFeature.getType();
        if (type == 1) {
            bVar = z1.b.f9405q;
        } else {
            if (type != 2) {
                return null;
            }
            bVar = z1.b.f9406r;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            bVar2 = z1.b.f9403o;
        } else {
            if (state != 2) {
                return null;
            }
            bVar2 = z1.b.f9404p;
        }
        Rect bounds = foldingFeature.getBounds();
        i.d(bounds, "oemFeature.bounds");
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        if (i4 > i6) {
            throw new IllegalArgumentException(j.h(i4, i6, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i5 > i7) {
            throw new IllegalArgumentException(j.h(i5, i7, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
        Rect rectA = lVar.f9429a.a();
        int i8 = i7 - i5;
        if (i8 == 0 && i6 - i4 == 0) {
            return null;
        }
        int i9 = i6 - i4;
        if (i9 != rectA.width() && i8 != rectA.height()) {
            return null;
        }
        if (i9 < rectA.width() && i8 < rectA.height()) {
            return null;
        }
        if (i9 == rectA.width() && i8 == rectA.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        i.d(bounds2, "oemFeature.bounds");
        return new z1.c(new p095w1.b(bounds2), bVar, bVar2);
    }

    public static k b(Context context, WindowLayoutInfo windowLayoutInfo) throws Exception {
        boolean z4;
        T m4;
        l lVar;
        i.e(windowLayoutInfo, "info");
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            if (i4 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            int i5 = n.f9432b;
            return c(n.a((Activity) context), windowLayoutInfo);
        }
        int i6 = n.f9432b;
        if (i4 >= 30) {
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            h0 h0VarC = h0.c(windowManager.getCurrentWindowMetrics().getWindowInsets(), null);
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            i.d(bounds, "wm.currentWindowMetrics.bounds");
            lVar = new l(new p095w1.b(bounds), h0VarC);
        } else {
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    throw new IllegalArgumentException("Context " + context + " is not a UiContext");
                }
                z4 = baseContext instanceof Activity;
                if (z4 || (baseContext instanceof InputMethodService)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() == null) {
                    break;
                }
                baseContext = contextWrapper.getBaseContext();
                i.d(baseContext, "iterator.baseContext");
            }
            if (z4) {
                lVar = n.a((Activity) context);
            } else {
                if (!(baseContext instanceof InputMethodService)) {
                    throw new IllegalArgumentException(context + " is not a UiContext");
                }
                Object systemService = context.getSystemService("window");
                i.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                i.d(defaultDisplay, "wm.defaultDisplay");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Rect rect = new Rect(0, 0, point.x, point.y);
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 36) {
                    m4 = new S();
                } else if (i7 >= 35) {
                    m4 = new Q();
                } else if (i7 >= 34) {
                    m4 = new P();
                } else if (i7 >= 31) {
                    m4 = new O();
                } else if (i7 >= 30) {
                    m4 = new N();
                } else {
                    m4 = i7 >= 29 ? new M() : new K();
                }
                h0 h0VarB = m4.b();
                i.d(h0VarB, "Builder().build()");
                lVar = new l(new p095w1.b(rect), h0VarB);
            }
        }
        return c(lVar, windowLayoutInfo);
    }

    public static k c(l lVar, WindowLayoutInfo windowLayoutInfo) {
        z1.c cVarA;
        i.e(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        i.d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                i.d(foldingFeature, "feature");
                cVarA = a(lVar, foldingFeature);
            } else {
                cVarA = null;
            }
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return new k(arrayList);
    }
}
