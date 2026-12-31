package W2;

import E.AbstractC0004e;
import E.C0013n;
import E.f0;
import U3.AbstractC0121v;
import U3.B;
import U3.C0118s;
import U3.J;
import U3.O;
import android.app.Activity;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.provider.Settings;
import android.text.Selection;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textservice.SpellCheckerInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class n extends FrameLayout implements p041j3.a, v {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C1.l f2636A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.i f2637B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C1.l f2638C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final I.a f2639D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final l f2640E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final e f2641F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public k f2642G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f2643H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f2644I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public o f2645J;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f2647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f2648m;
    public View n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashSet f2649o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2650p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public X2.c f2651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final HashSet f2652r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p017d2.j f2653s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public io.flutter.plugin.editing.k f2654t;
    public io.flutter.plugin.editing.g u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p037i3.a f2655v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C1.i f2656w;
    public a x;
    public io.flutter.view.o y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextServicesManager f2657z;

    public n(d dVar, j jVar) {
        super(dVar, null);
        this.f2646k = false;
        this.f2649o = new HashSet();
        this.f2652r = new HashSet();
        this.f2637B = new io.flutter.embedding.engine.renderer.i();
        this.f2638C = new C1.l(21, this);
        this.f2639D = new I.a(this, new Handler(Looper.getMainLooper()));
        this.f2640E = new l(this);
        this.f2641F = new e(1, this);
        this.f2645J = new o();
        this.f2648m = jVar;
        addView(jVar);
        this.f2646k = p000a.a.V(getContext());
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final void a() {
        UiModeManager uiModeManager;
        Objects.toString(this.f2651q);
        if (b()) {
            Iterator it = this.f2652r.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            getContext().getContentResolver().unregisterContentObserver(this.f2639D);
            io.flutter.plugin.platform.s sVar = this.f2651q.f2925s;
            SparseArray sparseArray = sVar.f6385v;
            SparseArray sparseArray2 = sVar.f6386w;
            SparseArray sparseArray3 = sVar.y;
            for (int i4 = 0; i4 < sparseArray3.size(); i4++) {
                sVar.n.removeView((io.flutter.plugin.platform.j) sparseArray3.valueAt(i4));
            }
            for (int i5 = 0; i5 < sparseArray2.size(); i5++) {
                sVar.n.removeView((p014c3.b) sparseArray2.valueAt(i5));
            }
            sVar.c();
            SparseArray sparseArray4 = sVar.x;
            if (sVar.n == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                for (int i6 = 0; i6 < sparseArray4.size(); i6++) {
                    sVar.n.removeView((View) sparseArray4.valueAt(i6));
                }
                sparseArray4.clear();
            }
            sVar.n = null;
            sVar.f6369A = false;
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                ((io.flutter.plugin.platform.g) sparseArray.valueAt(i7)).getClass();
            }
            io.flutter.plugin.platform.r rVar = this.f2651q.f2926t;
            SparseArray sparseArray5 = rVar.f6363s;
            SparseArray sparseArray6 = rVar.f6364t;
            for (int i8 = 0; i8 < sparseArray6.size(); i8++) {
                rVar.n.removeView((p014c3.b) sparseArray6.valueAt(i8));
            }
            Surface surface = rVar.x;
            if (surface != null) {
                surface.release();
                rVar.x = null;
                rVar.y = null;
            }
            rVar.n = null;
            for (int i9 = 0; i9 < sparseArray5.size(); i9++) {
                ((io.flutter.plugin.platform.g) sparseArray5.valueAt(i9)).getClass();
            }
            this.f2651q.f2925s.H();
            this.f2651q.f2926t.H();
            io.flutter.view.o oVar = this.y;
            oVar.u = true;
            oVar.f6512e.H();
            oVar.f6524s = null;
            AccessibilityManager accessibilityManager = oVar.f6511c;
            accessibilityManager.removeAccessibilityStateChangeListener(oVar.f6526v);
            accessibilityManager.removeTouchExplorationStateChangeListener(oVar.f6527w);
            ContentResolver contentResolver = oVar.f6513f;
            contentResolver.unregisterContentObserver(oVar.f6528z);
            contentResolver.unregisterContentObserver(oVar.y);
            if (Build.VERSION.SDK_INT >= 34 && (uiModeManager = (UiModeManager) oVar.f6509a.getContext().getSystemService("uimode")) != null) {
                uiModeManager.removeContrastChangeListener(f0.i(oVar.x));
            }
            C1.i iVar = oVar.f6510b;
            iVar.n = null;
            ((FlutterJNI) iVar.f206m).setAccessibilityDelegate(null);
            this.y = null;
            this.f2654t.f6298b.restartInput(this);
            this.f2654t.c();
            int size = ((HashSet) this.f2656w.f206m).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + size + " unhandled redispatch event(s).");
            }
            io.flutter.plugin.editing.g gVar = this.u;
            if (gVar != null) {
                gVar.f6287a.f3376l = null;
                SpellCheckerSession spellCheckerSession = gVar.f6289c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            p017d2.j jVar = this.f2653s;
            if (jVar != null) {
                ((p004a3.b) jVar.f4966m).f3376l = null;
            }
            io.flutter.embedding.engine.renderer.j jVar2 = this.f2651q.f2911b;
            this.f2650p = false;
            jVar2.g(this.f2641F);
            FlutterJNI flutterJNI = jVar2.f6252a;
            if (this.f2646k) {
                flutterJNI.removeResizingFlutterUiListener(this.f2640E);
            }
            jVar2.j();
            flutterJNI.setSemanticsEnabled(false);
            View view = this.n;
            if (view != null && this.f2648m == this.f2647l) {
                this.f2648m = view;
            }
            this.f2648m.a();
            h hVar = this.f2647l;
            if (hVar != null) {
                hVar.f2619k.close();
                removeView(this.f2647l);
                this.f2647l = null;
            }
            this.n = null;
            this.f2651q = null;
        }
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        p030g3.o oVar;
        B2.b bVar;
        B2.b bVar2;
        io.flutter.plugin.editing.k kVar = this.f2654t;
        if (kVar == null || Build.VERSION.SDK_INT < 26 || (oVar = kVar.f6301f) == null || kVar.g == null || (bVar = oVar.f5715j) == null) {
            return;
        }
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            p030g3.o oVar2 = (p030g3.o) kVar.g.get(sparseArray.keyAt(i4));
            if (oVar2 != null && (bVar2 = oVar2.f5715j) != null) {
                String str = (String) bVar2.f162l;
                String string = io.flutter.plugin.editing.i.h(sparseArray.valueAt(i4)).getTextValue().toString();
                p030g3.q qVar = new p030g3.q(string, string.length(), string.length(), -1, -1);
                if (str.equals((String) bVar.f162l)) {
                    kVar.f6302h.f(qVar);
                } else {
                    map.put(str, qVar);
                }
            }
        }
        p017d2.j jVar = kVar.d;
        int i5 = kVar.f6300e.f309c;
        jVar.getClass();
        map.size();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            p030g3.q qVar2 = (p030g3.q) entry.getValue();
            map2.put((String) entry.getKey(), p017d2.j.g0(qVar2.f5722a, qVar2.f5723b, qVar2.f5724c, -1, -1));
        }
        ((h3.p) jVar.f4965l).a("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i5), map2), null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final boolean b() {
        X2.c cVar = this.f2651q;
        return cVar != null && cVar.f2911b == this.f2648m.getAttachedRenderer();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    public final void c() {
        boolean z4;
        String str;
        boolean z5;
        char c5 = (getResources().getConfiguration().uiMode & 48) == 32 ? (char) 2 : (char) 1;
        TextServicesManager textServicesManager = this.f2657z;
        if (textServicesManager == null) {
            z4 = false;
        } else {
            if (Build.VERSION.SDK_INT >= 31) {
                Iterator it = textServicesManager.getEnabledSpellCheckerInfos().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z5 = false;
                        break;
                    } else if (((SpellCheckerInfo) it.next()).getPackageName().equals("com.google.android.inputmethod.latin")) {
                        z5 = true;
                        break;
                    }
                }
                if (!this.f2657z.isSpellCheckerEnabled() || !z5) {
                    z4 = false;
                }
            }
            z4 = true;
        }
        p030g3.m mVar = this.f2651q.f2921o;
        mVar.getClass();
        B2.b bVar = mVar.f5705b;
        HashMap map = new HashMap();
        map.put("textScaleFactor", Float.valueOf(getResources().getConfiguration().fontScale));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        map.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z4));
        map.put("brieflyShowPassword", Boolean.valueOf(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1));
        map.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
        if (c5 == 1) {
            str = "light";
        } else {
            if (c5 != 2) {
                throw null;
            }
            str = "dark";
        }
        map.put("platformBrightness", str);
        Objects.toString(map.get("textScaleFactor"));
        Objects.toString(map.get("alwaysUse24HourFormat"));
        Objects.toString(map.get("platformBrightness"));
        if (Build.VERSION.SDK_INT < 34 || displayMetrics == null) {
            bVar.n(map, null);
            return;
        }
        p030g3.l lVar = new p030g3.l(displayMetrics);
        C1.i iVar = mVar.f5704a;
        ((ConcurrentLinkedQueue) iVar.f205l).add(lVar);
        p030g3.l lVar2 = (p030g3.l) iVar.n;
        iVar.n = lVar;
        p017d2.j jVar = lVar2 != null ? new p017d2.j(15, iVar, lVar2) : null;
        map.put("configurationId", Integer.valueOf(lVar.f5702a));
        bVar.n(map, jVar);
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        X2.c cVar = this.f2651q;
        if (cVar == null) {
            return super.checkInputConnectionProxy(view);
        }
        HashMap map = cVar.f2925s.u;
        if (view == null || !map.containsKey(view.getContext())) {
            return false;
        }
        View view2 = (View) map.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    public final void d() {
        if (!b()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f3 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.i iVar = this.f2637B;
        iVar.f6232a = f3;
        iVar.f6248t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.j jVar = this.f2651q.f2911b;
        jVar.getClass();
        int i4 = iVar.f6233b;
        ArrayList arrayList = iVar.f6251z;
        ArrayList arrayList2 = iVar.y;
        if (i4 == 0) {
            int i5 = iVar.d;
            int i6 = iVar.f6235e;
            if (i5 <= 0 && i6 <= 0) {
                return;
            }
        } else {
            int i7 = iVar.f6234c;
            if (i7 == 0) {
                int i8 = iVar.f6236f;
                int i9 = iVar.g;
                if (i8 <= 0 && i9 <= 0) {
                    return;
                }
            } else if (i4 <= 0 || i7 <= 0 || iVar.f6232a <= 0.0f) {
                return;
            }
        }
        arrayList2.size();
        arrayList.size();
        int size = arrayList.size() + arrayList2.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            io.flutter.embedding.engine.renderer.a aVar = (io.flutter.embedding.engine.renderer.a) arrayList2.get(i10);
            int i11 = i10 * 4;
            Rect rect = aVar.f6214a;
            iArr[i11] = rect.left;
            iArr[i11 + 1] = rect.top;
            iArr[i11 + 2] = rect.right;
            iArr[i11 + 3] = rect.bottom;
            iArr2[i10] = M.i.a(aVar.f6215b);
            iArr3[i10] = M.i.a(aVar.f6216c);
        }
        int size2 = arrayList2.size() * 4;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            io.flutter.embedding.engine.renderer.a aVar2 = (io.flutter.embedding.engine.renderer.a) arrayList.get(i12);
            int i13 = (i12 * 4) + size2;
            Rect rect2 = aVar2.f6214a;
            iArr[i13] = rect2.left;
            iArr[i13 + 1] = rect2.top;
            iArr[i13 + 2] = rect2.right;
            iArr[i13 + 3] = rect2.bottom;
            iArr2[arrayList2.size() + i12] = M.i.a(aVar2.f6215b);
            iArr3[arrayList2.size() + i12] = M.i.a(aVar2.f6216c);
        }
        jVar.f6252a.setViewportMetrics(iVar.f6232a, iVar.f6233b, iVar.f6234c, iVar.f6237h, iVar.f6238i, iVar.f6239j, iVar.f6240k, iVar.f6241l, iVar.f6242m, iVar.n, iVar.f6243o, iVar.f6244p, iVar.f6245q, iVar.f6246r, iVar.f6247s, iVar.f6248t, iArr, iArr2, iArr3, iVar.d, iVar.f6235e, iVar.f6236f, iVar.g, iVar.u, iVar.f6249v, iVar.f6250w, iVar.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (b() && this.f2656w.L(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.o oVar = this.y;
        if (oVar == null || !oVar.f6511c.isEnabled()) {
            return null;
        }
        return this.y;
    }

    public X2.c getAttachedFlutterEngine() {
        return this.f2651q;
    }

    public h3.f getBinaryMessenger() {
        return this.f2651q.f2912c;
    }

    public h getCurrentImageSurface() {
        return this.f2647l;
    }

    public io.flutter.embedding.engine.renderer.i getViewportMetrics() {
        return this.f2637B;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x0187  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a4  */
    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        char c5;
        double d;
        int systemWindowInsetLeft;
        int systemWindowInsetBottom;
        int i4;
        Window window;
        DisplayCutout displayCutout;
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i5 = Build.VERSION.SDK_INT;
        io.flutter.embedding.engine.renderer.i iVar = this.f2637B;
        if (i5 == 29) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            iVar.f6244p = systemGestureInsets.top;
            iVar.f6245q = systemGestureInsets.right;
            iVar.f6246r = systemGestureInsets.bottom;
            iVar.f6247s = systemGestureInsets.left;
        }
        boolean z4 = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z5 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i5 >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            iVar.f6237h = insets.top;
            iVar.f6238i = insets.right;
            iVar.f6239j = insets.bottom;
            iVar.f6240k = insets.left;
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
            iVar.f6241l = insets2.top;
            iVar.f6242m = insets2.right;
            iVar.n = insets2.bottom;
            iVar.f6243o = insets2.left;
            Insets insets3 = windowInsets.getInsets(WindowInsets.Type.systemGestures());
            iVar.f6244p = insets3.top;
            iVar.f6245q = insets3.right;
            iVar.f6246r = insets3.bottom;
            iVar.f6247s = insets3.left;
            DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
            if (displayCutout2 != null) {
                Insets waterfallInsets = displayCutout2.getWaterfallInsets();
                iVar.f6237h = Math.max(Math.max(iVar.f6237h, waterfallInsets.top), displayCutout2.getSafeInsetTop());
                iVar.f6238i = Math.max(Math.max(iVar.f6238i, waterfallInsets.right), displayCutout2.getSafeInsetRight());
                iVar.f6239j = Math.max(Math.max(iVar.f6239j, waterfallInsets.bottom), displayCutout2.getSafeInsetBottom());
                iVar.f6240k = Math.max(Math.max(iVar.f6240k, waterfallInsets.left), displayCutout2.getSafeInsetLeft());
            }
            i4 = 0;
        } else {
            if (z5) {
                c5 = 1;
            } else {
                Context context = getContext();
                if (context.getResources().getConfiguration().orientation != 2) {
                    c5 = 1;
                } else {
                    int rotation = ((DisplayManager) context.getSystemService("display")).getDisplay(0).getRotation();
                    if (rotation == 1) {
                        c5 = 3;
                    } else if (rotation == 3) {
                        c5 = 2;
                    } else if (rotation == 0 || rotation == 2) {
                        c5 = 4;
                    } else {
                        c5 = 1;
                    }
                }
            }
            iVar.f6237h = z4 ? windowInsets.getSystemWindowInsetTop() : 0;
            iVar.f6238i = (c5 == 3 || c5 == 4) ? 0 : windowInsets.getSystemWindowInsetRight();
            if (z5) {
                d = 0.18d;
                int systemWindowInsetBottom2 = ((((double) windowInsets.getSystemWindowInsetBottom()) > (((double) getRootView().getHeight()) * 0.18d) ? 1 : (((double) windowInsets.getSystemWindowInsetBottom()) == (((double) getRootView().getHeight()) * 0.18d) ? 0 : -1)) < 0 ? 0 : windowInsets.getSystemWindowInsetBottom()) == 0 ? windowInsets.getSystemWindowInsetBottom() : 0;
                iVar.f6239j = systemWindowInsetBottom2;
                if (c5 != 2 || c5 == 4) {
                    systemWindowInsetLeft = 0;
                } else {
                    systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
                }
                iVar.f6240k = systemWindowInsetLeft;
                iVar.f6241l = 0;
                iVar.f6242m = 0;
                if (windowInsets.getSystemWindowInsetBottom() < ((double) getRootView().getHeight()) * d) {
                    systemWindowInsetBottom = 0;
                } else {
                    systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                }
                iVar.n = systemWindowInsetBottom;
                i4 = 0;
                iVar.f6243o = 0;
            } else {
                d = 0.18d;
            }
            iVar.f6239j = systemWindowInsetBottom2;
            if (c5 != 2) {
                systemWindowInsetLeft = 0;
            } else {
                systemWindowInsetLeft = 0;
            }
            iVar.f6240k = systemWindowInsetLeft;
            iVar.f6241l = 0;
            iVar.f6242m = 0;
            if (windowInsets.getSystemWindowInsetBottom() < ((double) getRootView().getHeight()) * d) {
                systemWindowInsetBottom = 0;
            } else {
                systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
            }
            iVar.n = systemWindowInsetBottom;
            i4 = 0;
            iVar.f6243o = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (i5 >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
            for (Rect rect : displayCutout.getBoundingRects()) {
                rect.toString();
                arrayList.add(new io.flutter.embedding.engine.renderer.a(rect, 4, 1));
            }
        }
        ArrayList arrayList2 = iVar.f6251z;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (Build.VERSION.SDK_INT >= 35) {
            o oVar = this.f2645J;
            Context context2 = getContext();
            oVar.getClass();
            Activity activityF = p092v3.d.f(context2);
            WindowInsets rootWindowInsets = null;
            if (activityF != null && (window = activityF.getWindow()) != null) {
                rootWindowInsets = window.getDecorView().getRootWindowInsets();
            }
            List boundingRects = rootWindowInsets == null ? Collections.EMPTY_LIST : rootWindowInsets.getBoundingRects(WindowInsets.Type.captionBar());
            int iMax = iVar.f6237h;
            Iterator it = boundingRects.iterator();
            while (it.hasNext()) {
                iMax = Math.max(iMax, ((Rect) it.next()).bottom);
            }
            iVar.f6237h = iMax;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            RoundedCorner roundedCorner = windowInsets.getRoundedCorner(0);
            RoundedCorner roundedCorner2 = windowInsets.getRoundedCorner(1);
            RoundedCorner roundedCorner3 = windowInsets.getRoundedCorner(2);
            RoundedCorner roundedCorner4 = windowInsets.getRoundedCorner(3);
            iVar.u = roundedCorner != null ? roundedCorner.getRadius() : i4;
            iVar.f6249v = roundedCorner2 != null ? roundedCorner2.getRadius() : i4;
            iVar.f6250w = roundedCorner3 != null ? roundedCorner3.getRadius() : i4;
            iVar.x = roundedCorner4 != null ? roundedCorner4.getRadius() : i4;
        }
        d();
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C1.l lVar;
        super.onAttachedToWindow();
        try {
            z1.g gVar = z1.h.f9421j;
            Context context = getContext();
            gVar.getClass();
            z1.b bVarA = z1.g.a(context);
            p053n0.n nVar = new p053n0.n(8);
            p053n0.n nVar2 = new p053n0.n();
            nVar2.f7454k = bVarA;
            nVar2.f7455l = nVar;
            lVar = new C1.l(22, nVar2);
        } catch (NoClassDefFoundError unused) {
            lVar = null;
        }
        this.f2636A = lVar;
        Activity activityF = p092v3.d.f(getContext());
        C1.l lVar2 = this.f2636A;
        if (lVar2 == null || activityF == null) {
            return;
        }
        this.f2642G = new k(0, this);
        Context context2 = getContext();
        Executor executorC = Build.VERSION.SDK_INT >= 28 ? AbstractC0004e.c(context2) : new A.d(new Handler(context2.getMainLooper()), 0);
        k kVar = this.f2642G;
        p053n0.n nVar3 = (p053n0.n) lVar2.f215l;
        K3.i.e(executorC, "executor");
        K3.i.e(kVar, "consumer");
        p053n0.n nVar4 = (p053n0.n) nVar3.f7455l;
        z1.b bVar = (z1.b) nVar3.f7454k;
        bVar.getClass();
        z1.j jVar = new z1.j(bVar, activityF, null);
        W3.a aVar = W3.a.f2678k;
        p106z3.i iVar = p106z3.i.f9439k;
        X3.c cVar = new X3.c(jVar, iVar, -2, aVar);
        b4.e eVar = B.f2342a;
        V3.c cVar2 = Z3.n.f3308a;
        if (cVar2.c(C0118s.f2397l) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + cVar2).toString());
        }
        X3.d dVarA = cVar;
        if (!cVar2.equals(iVar)) {
            dVarA = Y3.k.a(cVar, cVar2, 0, null, 6);
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) nVar4.f7455l;
        ReentrantLock reentrantLock = (ReentrantLock) nVar4.f7454k;
        reentrantLock.lock();
        try {
            if (linkedHashMap.get(kVar) == null) {
                linkedHashMap.put(kVar, AbstractC0121v.g(AbstractC0121v.a(new J(executorC)), null, new x1.a(dVarA, kVar, null), 3));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f2651q != null) {
            this.f2655v.b(configuration);
            c();
            p092v3.d.a(getContext(), this.f2651q);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0060 A[PHI: r8
      0x0060: PHI (r8v15 int) = (r8v8 int), (r8v18 int) binds: [B:73:0x00bb, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c0  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i4;
        int i5;
        if (!b()) {
            return super.onCreateInputConnection(editorInfo);
        }
        io.flutter.plugin.editing.k kVar = this.f2654t;
        C1.i iVar = this.f2656w;
        C0013n c0013n = kVar.f6300e;
        int i6 = c0013n.f308b;
        if (i6 == 1) {
            kVar.f6304j = null;
            return null;
        }
        int i7 = 4;
        if (i6 == 4) {
            return null;
        }
        if (i6 == 3) {
            if (kVar.f6309p) {
                return kVar.f6304j;
            }
            InputConnection inputConnectionOnCreateInputConnection = kVar.f6305k.A(c0013n.f309c).onCreateInputConnection(editorInfo);
            kVar.f6304j = inputConnectionOnCreateInputConnection;
            return inputConnectionOnCreateInputConnection;
        }
        p030g3.o oVar = kVar.f6301f;
        p030g3.p pVar = oVar.g;
        boolean z4 = oVar.f5708a;
        boolean z5 = oVar.f5709b;
        boolean z6 = oVar.f5710c;
        boolean z7 = oVar.d;
        int i8 = oVar.f5712f;
        int i9 = pVar.f5719a;
        if (i9 != 2) {
            if (i9 == 5) {
                i7 = pVar.f5720b ? 4098 : 2;
                if (pVar.f5721c) {
                    i7 |= 8192;
                }
            } else if (i9 == 6) {
                i7 = 3;
            } else if (i9 == 11) {
                i7 = 0;
            } else {
                if (i9 == 7) {
                    i4 = 131073;
                } else if (i9 == 8 || i9 == 13) {
                    i4 = 33;
                } else if (i9 == 9 || i9 == 12) {
                    i4 = 17;
                } else if (i9 == 10) {
                    i4 = 145;
                } else if (i9 == 3) {
                    i4 = 97;
                } else {
                    i4 = i9 == 4 ? 113 : 1;
                }
                if (z4) {
                    i5 = 524416;
                } else {
                    if (z5) {
                        i4 |= 32768;
                    }
                    if (z6) {
                        i7 = i4;
                        if (i8 == 1) {
                            i7 |= 4096;
                        } else if (i8 == 2) {
                            i7 |= 8192;
                        } else if (i8 == 3) {
                            i7 |= 16384;
                        }
                    } else {
                        i5 = 524432;
                    }
                }
                i4 |= i5;
                i7 = i4;
                if (i8 == 1) {
                    i7 |= 4096;
                } else if (i8 == 2) {
                    i7 |= 8192;
                } else if (i8 == 3) {
                    i7 |= 16384;
                }
            }
        }
        editorInfo.inputType = i7;
        editorInfo.imeOptions = 33554432;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26 && !z7) {
            editorInfo.imeOptions = 50331648;
        }
        int iIntValue = oVar.f5713h.intValue();
        p030g3.o oVar2 = kVar.f6301f;
        String str = oVar2.f5714i;
        if (str != null) {
            editorInfo.actionLabel = str;
            editorInfo.actionId = iIntValue;
        }
        editorInfo.imeOptions = iIntValue | editorInfo.imeOptions;
        if (oVar2.f5718m != null) {
            editorInfo.hintLocales = new LocaleList(kVar.f6301f.f5718m);
        }
        String[] strArr = kVar.f6301f.f5716k;
        if (strArr != null) {
            if (i10 >= 25) {
                editorInfo.contentMimeTypes = strArr;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
            }
        }
        if (i10 >= 34) {
            if (i10 >= 35) {
                G.b.b(editorInfo);
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        }
        io.flutter.plugin.editing.c cVar = new io.flutter.plugin.editing.c(this, kVar.f6300e.f309c, kVar.d, iVar, kVar.f6302h, editorInfo);
        io.flutter.plugin.editing.f fVar = kVar.f6302h;
        fVar.getClass();
        editorInfo.initialSelStart = Selection.getSelectionStart(fVar);
        io.flutter.plugin.editing.f fVar2 = kVar.f6302h;
        fVar2.getClass();
        editorInfo.initialSelEnd = Selection.getSelectionEnd(fVar2);
        kVar.f6304j = cVar;
        return cVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        k kVar;
        C1.l lVar = this.f2636A;
        if (lVar != null && (kVar = this.f2642G) != null) {
            p053n0.n nVar = (p053n0.n) ((p053n0.n) lVar.f215l).f7455l;
            LinkedHashMap linkedHashMap = (LinkedHashMap) nVar.f7455l;
            ReentrantLock reentrantLock = (ReentrantLock) nVar.f7454k;
            reentrantLock.lock();
            try {
                O o4 = (O) linkedHashMap.get(kVar);
                if (o4 != null) {
                    o4.b(null);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        this.f2642G = null;
        this.f2636A = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (b()) {
            a aVar = this.x;
            Context context = getContext();
            aVar.getClass();
            boolean zIsFromSource = motionEvent.isFromSource(2);
            boolean z4 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
            if (zIsFromSource && z4) {
                int iB = a.b(motionEvent.getActionMasked());
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                aVar.a(motionEvent, motionEvent.getActionIndex(), iB, 0, a.f2597f, byteBufferAllocateDirect, context);
                if (byteBufferAllocateDirect.position() % 288 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                aVar.f2598a.f6252a.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !b() ? super.onHoverEvent(motionEvent) : this.y.f(motionEvent, false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        this.f2643H = View.MeasureSpec.getMode(i4);
        this.f2644I = View.MeasureSpec.getMode(i5);
        super.onMeasure(i4, i5);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i4) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i4);
        io.flutter.plugin.editing.k kVar = this.f2654t;
        if (kVar == null || Build.VERSION.SDK_INT < 26 || kVar.g == null) {
            return;
        }
        String str = (String) kVar.f6301f.f5715j.f162l;
        AutofillId autofillId = viewStructure.getAutofillId();
        for (int i5 = 0; i5 < kVar.g.size(); i5++) {
            int iKeyAt = kVar.g.keyAt(i5);
            B2.b bVar = ((p030g3.o) kVar.g.valueAt(i5)).f5715j;
            if (bVar != null) {
                viewStructure.addChildCount(1);
                ViewStructure viewStructureNewChild = viewStructure.newChild(i5);
                viewStructureNewChild.setAutofillId(autofillId, iKeyAt);
                String[] strArr = (String[]) bVar.f163m;
                if (strArr.length > 0) {
                    viewStructureNewChild.setAutofillHints(strArr);
                }
                viewStructureNewChild.setAutofillType(1);
                viewStructureNewChild.setVisibility(0);
                String str2 = (String) bVar.f164o;
                if (str2 != null) {
                    viewStructureNewChild.setHint(str2);
                }
                if (str.hashCode() != iKeyAt || (rect = kVar.f6307m) == null) {
                    viewStructureNewChild.setDimens(0, 0, 0, 0, 1, 1);
                    viewStructureNewChild.setAutofillValue(AutofillValue.forText(((p030g3.q) bVar.n).f5722a));
                } else {
                    viewStructureNewChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), kVar.f6307m.height());
                    viewStructureNewChild.setAutofillValue(AutofillValue.forText(kVar.f6302h));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        io.flutter.embedding.engine.renderer.i iVar = this.f2637B;
        iVar.f6233b = i4;
        iVar.f6234c = i5;
        boolean z4 = this.f2646k;
        if (z4 && this.f2644I == 0) {
            iVar.f6236f = 0;
            iVar.g = 8192;
        } else {
            iVar.f6236f = i5;
            iVar.g = i5;
        }
        if (z4 && this.f2643H == 0) {
            iVar.d = 0;
            iVar.f6235e = 8192;
        } else {
            iVar.d = i4;
            iVar.f6235e = i4;
        }
        d();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!b()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.x.d(motionEvent, a.f2597f);
        return true;
    }

    public void setDelegate(o oVar) {
        this.f2645J = oVar;
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    public void setWindowInfoListenerDisplayFeatures(z1.k kVar) {
        z1.b bVar = z1.b.n;
        ?? r9 = kVar.f9428a;
        ArrayList arrayList = new ArrayList();
        for (z1.c cVar : r9) {
            cVar.f9409a.a().toString();
            p095w1.b bVar2 = cVar.f9409a;
            int i4 = 2;
            int i5 = ((bVar2.f9049c - bVar2.f9047a == 0 || bVar2.d - bVar2.f9048b == 0) ? z1.b.f9402m : bVar) == bVar ? 3 : 2;
            z1.b bVar3 = cVar.f9411c;
            if (bVar3 != z1.b.f9403o) {
                i4 = bVar3 == z1.b.f9404p ? 3 : 1;
            }
            arrayList.add(new io.flutter.embedding.engine.renderer.a(bVar2.a(), i5, i4));
        }
        ArrayList arrayList2 = this.f2637B.y;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        d();
    }
}
