package io.flutter.plugin.platform;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o implements p030g3.j, i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f6350l;

    public /* synthetic */ o(int i4, Object obj) {
        this.f6349k = i4;
        this.f6350l = obj;
    }

    @Override // p030g3.j
    public void D(int i4) {
        View view;
        switch (this.f6349k) {
            case 0:
                s sVar = (s) this.f6350l;
                if (sVar.r(i4)) {
                    view = ((D) sVar.f6384t.get(Integer.valueOf(i4))).a();
                } else {
                    g gVar = (g) sVar.f6385v.get(i4);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i4);
                    } else {
                        view = gVar.getView();
                    }
                }
                if (view != null) {
                    view.clearFocus();
                } else {
                    Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i4);
                }
                break;
            default:
                g gVar2 = (g) ((r) this.f6350l).f6363s.get(i4);
                if (gVar2 != null) {
                    View view2 = gVar2.getView();
                    if (view2 != null) {
                        view2.clearFocus();
                    } else {
                        Log.e("PlatformViewsController2", "Clearing focus on a null view with id: " + i4);
                    }
                } else {
                    Log.e("PlatformViewsController2", "Clearing focus on an unknown view with id: " + i4);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [io.flutter.plugin.platform.n, java.lang.Runnable] */
    @Override // p030g3.j
    public void L(p030g3.i iVar, final J1.f fVar) {
        i iVar2;
        s sVar = (s) this.f6350l;
        int iJ = sVar.j(iVar.f5694b);
        int iJ2 = sVar.j(iVar.f5695c);
        int i4 = iVar.f5693a;
        if (!sVar.r(i4)) {
            g gVar = (g) sVar.f6385v.get(i4);
            j jVar = (j) sVar.y.get(i4);
            if (gVar == null || jVar == null) {
                Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i4);
                return;
            }
            if ((iJ > jVar.getRenderTargetWidth() || iJ2 > jVar.getRenderTargetHeight()) && (iVar2 = jVar.f6338p) != null) {
                iVar2.a(iJ, iJ2);
            }
            ViewGroup.LayoutParams layoutParams = jVar.getLayoutParams();
            layoutParams.width = iJ;
            layoutParams.height = iJ2;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 51;
            }
            jVar.setLayoutParams(layoutParams);
            View view = gVar.getView();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = iJ;
                layoutParams2.height = iJ2;
                view.setLayoutParams(layoutParams2);
            }
            int iRound = (int) Math.round(((double) jVar.getRenderTargetWidth()) / ((double) sVar.e()));
            int iRound2 = (int) Math.round(((double) jVar.getRenderTargetHeight()) / ((double) sVar.e()));
            M2.f fVar2 = fVar.f652b;
            HashMap map = new HashMap();
            map.put("width", Double.valueOf(iRound));
            map.put("height", Double.valueOf(iRound2));
            fVar2.c(map);
            return;
        }
        final float fE = sVar.e();
        final D d = (D) sVar.f6384t.get(Integer.valueOf(i4));
        io.flutter.plugin.editing.k kVar = sVar.f6381q;
        if (kVar != null) {
            if (kVar.f6300e.f308b == 3) {
                kVar.f6309p = true;
            }
            SingleViewPresentation singleViewPresentation = d.f6315a;
            if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                d.f6315a.getView().getClass();
            }
        }
        ?? r4 = new Runnable() { // from class: io.flutter.plugin.platform.n
            @Override // java.lang.Runnable
            public final void run() {
                s sVar2 = (s) this.f6346k.f6350l;
                io.flutter.plugin.editing.k kVar2 = sVar2.f6381q;
                D d5 = d;
                if (kVar2 != null) {
                    if (kVar2.f6300e.f308b == 3) {
                        kVar2.f6309p = false;
                    }
                    SingleViewPresentation singleViewPresentation2 = d5.f6315a;
                    if (singleViewPresentation2 != null && singleViewPresentation2.getView() != null) {
                        d5.f6315a.getView().getClass();
                    }
                }
                double dE = sVar2.f6378m == null ? fE : sVar2.e();
                int iRound3 = (int) Math.round(((double) d5.f6319f.getWidth()) / dE);
                int iRound4 = (int) Math.round(((double) d5.f6319f.getHeight()) / dE);
                M2.f fVar3 = fVar.f652b;
                HashMap map2 = new HashMap();
                map2.put("width", Double.valueOf(iRound3));
                map2.put("height", Double.valueOf(iRound4));
                fVar3.c(map2);
            }
        };
        i iVar3 = d.f6319f;
        if (iJ == iVar3.getWidth() && iJ2 == d.f6319f.getHeight()) {
            d.a().postDelayed(r4, 0L);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            View viewA = d.a();
            iVar3.a(iJ, iJ2);
            d.f6320h.resize(iJ, iJ2, d.d);
            d.f6320h.setSurface(iVar3.getSurface());
            viewA.postDelayed(r4, 0L);
            return;
        }
        boolean zIsFocused = d.a().isFocused();
        x xVarDetachState = d.f6315a.detachState();
        d.f6320h.setSurface(null);
        d.f6320h.release();
        DisplayManager displayManager = (DisplayManager) d.f6316b.getSystemService("display");
        iVar3.a(iJ, iJ2);
        d.f6320h = displayManager.createVirtualDisplay("flutter-vd#" + d.f6318e, iJ, iJ2, d.d, iVar3.getSurface(), 0, D.f6314i, null);
        View viewA2 = d.a();
        viewA2.addOnAttachStateChangeListener(new C1.j(viewA2, (n) r4));
        SingleViewPresentation singleViewPresentation2 = new SingleViewPresentation(d.f6316b, d.f6320h.getDisplay(), d.f6317c, xVarDetachState, d.g, zIsFocused);
        singleViewPresentation2.show();
        d.f6315a.cancel();
        d.f6315a = singleViewPresentation2;
    }

    @Override // p030g3.j
    public void T(int i4) {
        p014c3.a aVar;
        switch (this.f6349k) {
            case 0:
                s sVar = (s) this.f6350l;
                SparseArray sparseArray = sVar.f6386w;
                SparseArray sparseArray2 = sVar.y;
                HashMap map = sVar.f6384t;
                SparseArray sparseArray3 = sVar.f6385v;
                g gVar = (g) sparseArray3.get(i4);
                if (gVar != null) {
                    if (gVar.getView() != null) {
                        View view = gVar.getView();
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                        }
                    }
                    sparseArray3.remove(i4);
                    try {
                        gVar.a();
                    } catch (RuntimeException e5) {
                        Log.e("PlatformViewsController", "Disposing platform view threw an exception", e5);
                    }
                    if (!sVar.r(i4)) {
                        j jVar = (j) sparseArray2.get(i4);
                        if (jVar == null) {
                            p014c3.b bVar = (p014c3.b) sparseArray.get(i4);
                            if (bVar != null) {
                                bVar.removeAllViews();
                                bVar.a();
                                ViewGroup viewGroup2 = (ViewGroup) bVar.getParent();
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(bVar);
                                }
                                sparseArray.remove(i4);
                            }
                        } else {
                            jVar.removeAllViews();
                            i iVar = jVar.f6338p;
                            if (iVar != null) {
                                iVar.release();
                                jVar.f6338p = null;
                            }
                            ViewTreeObserver viewTreeObserver = jVar.getViewTreeObserver();
                            if (viewTreeObserver.isAlive() && (aVar = jVar.f6339q) != null) {
                                jVar.f6339q = null;
                                viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) jVar.getParent();
                            if (viewGroup3 != null) {
                                viewGroup3.removeView(jVar);
                            }
                            sparseArray2.remove(i4);
                        }
                    } else {
                        D d = (D) map.get(Integer.valueOf(i4));
                        View viewA = d.a();
                        if (viewA != null) {
                            sVar.u.remove(viewA.getContext());
                        }
                        d.f6315a.cancel();
                        d.f6315a.detachState();
                        d.f6320h.release();
                        d.f6319f.release();
                        map.remove(Integer.valueOf(i4));
                    }
                } else {
                    Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i4);
                }
                break;
            default:
                r rVar = (r) this.f6350l;
                rVar.f6367z.remove(Integer.valueOf(i4));
                g gVar2 = (g) rVar.f6363s.get(i4);
                if (gVar2 != null) {
                    if (gVar2.getView() != null) {
                        View view2 = gVar2.getView();
                        ViewGroup viewGroup4 = (ViewGroup) view2.getParent();
                        if (viewGroup4 != null) {
                            viewGroup4.removeView(view2);
                        }
                    }
                    rVar.f6363s.remove(i4);
                    try {
                        gVar2.a();
                    } catch (RuntimeException e6) {
                        Log.e("PlatformViewsController2", "Disposing platform view threw an exception", e6);
                    }
                    p014c3.b bVar2 = (p014c3.b) rVar.f6364t.get(i4);
                    if (bVar2 != null) {
                        bVar2.removeAllViews();
                        bVar2.a();
                        ViewGroup viewGroup5 = (ViewGroup) bVar2.getParent();
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(bVar2);
                        }
                        rVar.f6364t.remove(i4);
                    }
                } else {
                    Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + i4);
                }
                break;
        }
    }

    @Override // p030g3.j
    public void Y(p030g3.g gVar) {
        s sVar = (s) this.f6350l;
        s.a(sVar, gVar);
        if (sVar.f6379o.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
        sVar.b(gVar, false);
        if (sVar.f6379o.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
    }

    @Override // p030g3.j
    public boolean Z() {
        return false;
    }

    @Override // io.flutter.plugin.platform.i
    public void a(int i4, int i5) {
        ((TextureRegistry$SurfaceProducer) this.f6350l).setSize(i4, i5);
    }

    public CharSequence b(p030g3.d dVar) {
        Activity activity = (Activity) ((f) this.f6350l).f6330m;
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (clipboardManager.hasPrimaryClip()) {
            try {
                try {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null) {
                        if (dVar != null) {
                            if (dVar == p030g3.d.f5663k) {
                            }
                        }
                        ClipData.Item itemAt = primaryClip.getItemAt(0);
                        CharSequence text = itemAt.getText();
                        if (text != null) {
                            return text;
                        }
                        try {
                            Uri uri = itemAt.getUri();
                            if (uri == null) {
                                Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                                return null;
                            }
                            String scheme = uri.getScheme();
                            if (!scheme.equals("content")) {
                                Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                                return null;
                            }
                            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFileDescriptor = activity.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                            CharSequence charSequenceCoerceToText = itemAt.coerceToText(activity);
                            if (assetFileDescriptorOpenTypedAssetFileDescriptor == null) {
                                return charSequenceCoerceToText;
                            }
                            try {
                                assetFileDescriptorOpenTypedAssetFileDescriptor.close();
                                return charSequenceCoerceToText;
                            } catch (IOException e5) {
                                charSequence = charSequenceCoerceToText;
                                e = e5;
                                Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
                                return charSequence;
                            }
                        } catch (IOException e6) {
                            e = e6;
                            charSequence = text;
                        }
                    }
                } catch (IOException e7) {
                    e = e7;
                }
            } catch (FileNotFoundException unused) {
                Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                return charSequence;
            } catch (SecurityException e8) {
                Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e8);
                return charSequence;
            }
        }
        return null;
    }

    public void c(String str, h hVar) {
        HashMap map = (HashMap) this.f6350l;
        if (map.containsKey(str)) {
            return;
        }
        map.put(str, hVar);
    }

    public void d(ArrayList arrayList) {
        f fVar = (f) this.f6350l;
        if (fVar.f6328k) {
            fVar.f6328k = false;
            V.i.D(((Activity) fVar.f6330m).getWindow(), true);
        }
        int i4 = arrayList.isEmpty() ? 5894 : 1798;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            int iOrdinal = ((p030g3.f) arrayList.get(i5)).ordinal();
            if (iOrdinal == 0) {
                i4 &= -5;
            } else if (iOrdinal == 1) {
                i4 &= -515;
            }
        }
        fVar.f6329l = i4;
        fVar.h();
    }

    public void e(int i4) {
        int i5;
        f fVar = (f) this.f6350l;
        Activity activity = (Activity) fVar.f6330m;
        if (i4 != 4 && fVar.f6328k) {
            fVar.f6328k = false;
            V.i.D(activity.getWindow(), true);
        }
        if (i4 == 1) {
            i5 = 1798;
        } else if (i4 == 2) {
            i5 = 3846;
        } else {
            if (i4 != 3) {
                if (i4 != 4 || Build.VERSION.SDK_INT < 29) {
                    return;
                }
                fVar.f6328k = true;
                activity.getWindow().getDecorView().setSystemUiVisibility(0);
                V.i.D(activity.getWindow(), false);
                p030g3.e eVar = (p030g3.e) fVar.f6332p;
                if (eVar != null) {
                    fVar.e(eVar);
                    return;
                }
                return;
            }
            i5 = 5894;
        }
        fVar.f6329l = i5;
        fVar.h();
    }

    public void f(int i4) {
        View decorView = ((Activity) ((f) this.f6350l).f6330m).getWindow().getDecorView();
        switch (M.i.a(i4)) {
            case 0:
                decorView.performHapticFeedback(0);
                break;
            case 1:
                decorView.performHapticFeedback(1);
                break;
            case 2:
                decorView.performHapticFeedback(3);
                break;
            case 3:
                decorView.performHapticFeedback(6);
                break;
            case 4:
                decorView.performHapticFeedback(4);
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(16);
                }
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(3);
                }
                break;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(17);
                }
                break;
        }
    }

    @Override // io.flutter.plugin.platform.i
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f6350l).getHeight();
    }

    @Override // io.flutter.plugin.platform.i
    public long getId() {
        return ((TextureRegistry$SurfaceProducer) this.f6350l).id();
    }

    @Override // io.flutter.plugin.platform.i
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f6350l).getSurface();
    }

    @Override // io.flutter.plugin.platform.i
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f6350l).getWidth();
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [io.flutter.plugin.platform.m] */
    @Override // p030g3.j
    public long k(final p030g3.g gVar) {
        j jVar;
        long j4;
        final s sVar = (s) this.f6350l;
        s.a(sVar, gVar);
        double d = gVar.d;
        double d5 = gVar.f5675c;
        int i4 = gVar.f5673a;
        SparseArray sparseArray = sVar.y;
        if (sparseArray.get(i4) != null) {
            throw new IllegalStateException(A2.j.i(i4, "Trying to create an already created platform view, view id: "));
        }
        if (sVar.f6380p == null) {
            throw new IllegalStateException(A2.j.i(i4, "Texture registry is null. This means that platform views controller was detached, view id: "));
        }
        if (sVar.n == null) {
            throw new IllegalStateException(A2.j.i(i4, "Flutter view is null. This means the platform views controller doesn't have an attached view, view id: "));
        }
        final int i5 = 1;
        g gVarB = sVar.b(gVar, true);
        View view = gVarB.getView();
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        if (p092v3.d.k(view, new p088u3.B(9, s.f6368H))) {
            if (gVar.f5678h == 2) {
                if (sVar.f6379o.IsSurfaceControlEnabled()) {
                    throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
                }
                return -2L;
            }
            if (!sVar.f6374F) {
                i iVarG = s.g(sVar.f6380p);
                int iJ = sVar.j(d5);
                int iJ2 = sVar.j(d);
                W2.d dVar = sVar.f6378m;
                C0214a c0214a = sVar.f6383s;
                int i6 = gVar.f5673a;
                ?? r6 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.m
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z4) {
                        switch (i5) {
                            case 0:
                                int i7 = gVar.f5673a;
                                s sVar2 = sVar;
                                if (!z4) {
                                    io.flutter.plugin.editing.k kVar = sVar2.f6381q;
                                    if (kVar != null) {
                                        kVar.b(i7);
                                    }
                                    break;
                                } else {
                                    h3.p pVar = (h3.p) sVar2.f6382r.f4965l;
                                    if (pVar != null) {
                                        pVar.a("viewFocused", Integer.valueOf(i7), null);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (z4) {
                                    p017d2.j jVar2 = sVar.f6382r;
                                    int i8 = gVar.f5673a;
                                    h3.p pVar2 = (h3.p) jVar2.f4965l;
                                    if (pVar2 != null) {
                                        pVar2.a("viewFocused", Integer.valueOf(i8), null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                A a4 = D.f6314i;
                D d6 = null;
                if (iJ != 0 && iJ2 != 0) {
                    DisplayManager displayManager = (DisplayManager) dVar.getSystemService("display");
                    DisplayMetrics displayMetrics = dVar.getResources().getDisplayMetrics();
                    iVarG.a(iJ, iJ2);
                    VirtualDisplay virtualDisplayCreateVirtualDisplay = displayManager.createVirtualDisplay(A2.j.i(i6, "flutter-vd#"), iJ, iJ2, displayMetrics.densityDpi, iVarG.getSurface(), 0, D.f6314i, null);
                    if (virtualDisplayCreateVirtualDisplay != null) {
                        d6 = new D(dVar, c0214a, virtualDisplayCreateVirtualDisplay, gVarB, iVarG, r6, i6);
                    }
                }
                if (d6 != null) {
                    sVar.f6384t.put(Integer.valueOf(i4), d6);
                    View view2 = gVarB.getView();
                    sVar.u.put(view2.getContext(), view2);
                    return iVarG.getId();
                }
                throw new IllegalStateException("Failed creating virtual display for a " + gVar.f5674b + " with id: " + i4);
            }
        }
        int iJ3 = sVar.j(d5);
        int iJ4 = sVar.j(d);
        if (sVar.f6374F) {
            jVar = new j(sVar.f6378m);
            j4 = -1;
        } else {
            i iVarG2 = s.g(sVar.f6380p);
            j jVar2 = new j(sVar.f6378m);
            jVar2.f6338p = iVarG2;
            Surface surface = iVarG2.getSurface();
            if (surface != null) {
                Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                try {
                    canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                } catch (Throwable th) {
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                    throw th;
                }
            }
            long id = iVarG2.getId();
            jVar = jVar2;
            j4 = id;
        }
        jVar.setTouchProcessor(sVar.f6377l);
        i iVar = jVar.f6338p;
        if (iVar != null) {
            iVar.a(iJ3, iJ4);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iJ3, iJ4, 51);
        int iJ5 = sVar.j(gVar.f5676e);
        int iJ6 = sVar.j(gVar.f5677f);
        layoutParams.topMargin = iJ5;
        layoutParams.leftMargin = iJ6;
        jVar.setLayoutParams(layoutParams);
        View view3 = gVarB.getView();
        view3.setLayoutParams(new FrameLayout.LayoutParams(iJ3, iJ4));
        view3.setImportantForAccessibility(4);
        jVar.addView(view3);
        final int i7 = 0;
        jVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view4, boolean z4) {
                switch (i7) {
                    case 0:
                        int i8 = gVar.f5673a;
                        s sVar2 = sVar;
                        if (!z4) {
                            io.flutter.plugin.editing.k kVar = sVar2.f6381q;
                            if (kVar != null) {
                                kVar.b(i8);
                            }
                            break;
                        } else {
                            h3.p pVar = (h3.p) sVar2.f6382r.f4965l;
                            if (pVar != null) {
                                pVar.a("viewFocused", Integer.valueOf(i8), null);
                                break;
                            }
                        }
                        break;
                    default:
                        if (z4) {
                            p017d2.j jVar3 = sVar.f6382r;
                            int i9 = gVar.f5673a;
                            h3.p pVar2 = (h3.p) jVar3.f4965l;
                            if (pVar2 != null) {
                                pVar2.a("viewFocused", Integer.valueOf(i9), null);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        sVar.n.addView(jVar);
        sparseArray.append(i4, jVar);
        return j4;
    }

    @Override // p030g3.j
    public void m(boolean z4) {
        ((s) this.f6350l).f6370B = z4;
    }

    @Override // p030g3.j
    public void o(int i4, int i5) {
        View view;
        switch (this.f6349k) {
            case 0:
                s sVar = (s) this.f6350l;
                if (i5 != 0 && i5 != 1) {
                    throw new IllegalStateException("Trying to set unknown direction value: " + i5 + "(view id: " + i4 + ")");
                }
                if (sVar.r(i4)) {
                    view = ((D) sVar.f6384t.get(Integer.valueOf(i4))).a();
                } else {
                    g gVar = (g) sVar.f6385v.get(i4);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i4);
                        return;
                    }
                    view = gVar.getView();
                }
                if (view != null) {
                    view.setLayoutDirection(i5);
                    return;
                }
                Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i4);
                return;
            default:
                g gVar2 = (g) ((r) this.f6350l).f6363s.get(i4);
                if (gVar2 == null) {
                    Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + i4);
                    return;
                }
                View view2 = gVar2.getView();
                if (view2 != null) {
                    view2.setLayoutDirection(i5);
                    return;
                }
                Log.e("PlatformViewsController2", "Setting direction to a null view with id: " + i4);
                return;
        }
    }

    @Override // io.flutter.plugin.platform.i
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f6350l).release();
        this.f6350l = null;
    }

    @Override // io.flutter.plugin.platform.i
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f6350l).scheduleFrame();
    }

    @Override // p030g3.j
    public void t(p030g3.h hVar) {
        switch (this.f6349k) {
            case 0:
                int i4 = hVar.f5680a;
                s sVar = (s) this.f6350l;
                float f3 = sVar.f6378m.getResources().getDisplayMetrics().density;
                if (!sVar.r(i4)) {
                    g gVar = (g) sVar.f6385v.get(i4);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i4);
                    } else {
                        View view = gVar.getView();
                        if (view == null) {
                            Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i4);
                        } else {
                            view.dispatchTouchEvent(sVar.i(f3, hVar, false));
                        }
                    }
                    break;
                } else {
                    D d = (D) sVar.f6384t.get(Integer.valueOf(i4));
                    MotionEvent motionEventI = sVar.i(f3, hVar, true);
                    SingleViewPresentation singleViewPresentation = d.f6315a;
                    if (singleViewPresentation != null) {
                        singleViewPresentation.dispatchTouchEvent(motionEventI);
                        break;
                    }
                }
                break;
            default:
                int i5 = hVar.f5680a;
                r rVar = (r) this.f6350l;
                float f5 = rVar.f6358m.getResources().getDisplayMetrics().density;
                g gVar2 = (g) rVar.f6363s.get(i5);
                if (gVar2 == null) {
                    Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + i5);
                } else {
                    View view2 = gVar2.getView();
                    if (view2 == null) {
                        Log.e("PlatformViewsController2", "Sending touch to a null view with id: " + i5);
                    } else {
                        long j4 = hVar.f5692p;
                        int i6 = hVar.f5683e;
                        MotionEvent motionEventU = rVar.u.u(new W2.z(j4));
                        List<List> list = (List) hVar.g;
                        ArrayList arrayList = new ArrayList();
                        for (List list2 : list) {
                            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
                            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
                            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
                            double d5 = f5;
                            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d5);
                            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d5);
                            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d5);
                            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d5);
                            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d5);
                            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d5);
                            arrayList.add(pointerCoords);
                        }
                        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i6]);
                        if (motionEventU == null) {
                            List<List> list3 = (List) hVar.f5684f;
                            ArrayList arrayList2 = new ArrayList();
                            for (List list4 : list3) {
                                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                                pointerProperties.id = ((Integer) list4.get(0)).intValue();
                                pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
                                arrayList2.add(pointerProperties);
                            }
                            motionEventU = MotionEvent.obtain(hVar.f5681b.longValue(), hVar.f5682c.longValue(), hVar.d, hVar.f5683e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i6]), pointerCoordsArr, hVar.f5685h, hVar.f5686i, hVar.f5687j, hVar.f5688k, hVar.f5689l, hVar.f5690m, hVar.n, hVar.f5691o);
                        } else if (pointerCoordsArr.length >= 1) {
                            motionEventU.offsetLocation(pointerCoordsArr[0].x - motionEventU.getX(), pointerCoordsArr[0].y - motionEventU.getY());
                        }
                        view2.dispatchTouchEvent(motionEventU);
                    }
                }
                break;
        }
    }

    @Override // p030g3.j
    public void w(p030g3.g gVar) {
        throw new IllegalStateException("Trying to create an HC++ platform view from within PlatformViewsController1. Request: " + gVar);
    }

    @Override // p030g3.j
    public void z(double d, double d5, int i4) {
        s sVar = (s) this.f6350l;
        if (sVar.r(i4)) {
            return;
        }
        j jVar = (j) sVar.y.get(i4);
        if (jVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i4);
            return;
        }
        int iJ = sVar.j(d);
        int iJ2 = sVar.j(d5);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jVar.getLayoutParams();
        layoutParams.topMargin = iJ;
        layoutParams.leftMargin = iJ2;
        layoutParams.gravity = 51;
        jVar.setLayoutParams(layoutParams);
    }

    public o(int i4) {
        this.f6349k = i4;
        switch (i4) {
            case 4:
                break;
            default:
                this.f6350l = new HashMap();
                break;
        }
    }
}
