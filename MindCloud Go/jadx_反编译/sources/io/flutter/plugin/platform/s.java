package io.flutter.plugin.platform;

import android.content.MutableContextWrapper;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s implements k {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Class[] f6368H = {SurfaceView.class};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final T2.d f6373E;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public W2.a f6377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public W2.d f6378m;
    public W2.n n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f6380p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public io.flutter.plugin.editing.k f6381q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p017d2.j f6382r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FlutterJNI f6379o = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f6387z = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f6369A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f6370B = true;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f6374F = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final o f6375G = new o(0, this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f6376k = new o(2);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap f6384t = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0214a f6383s = new C0214a();
    public final HashMap u = new HashMap();
    public final SparseArray x = new SparseArray();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final HashSet f6371C = new HashSet();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final HashSet f6372D = new HashSet();
    public final SparseArray y = new SparseArray();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final SparseArray f6385v = new SparseArray();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final SparseArray f6386w = new SparseArray();

    public s() {
        if (T2.d.n == null) {
            T2.d.n = new T2.d(16);
        }
        this.f6373E = T2.d.n;
    }

    public static void a(s sVar, p030g3.g gVar) {
        int i4 = gVar.g;
        if (i4 == 0 || i4 == 1) {
            return;
        }
        StringBuilder sb = new StringBuilder("Trying to create a view with unknown direction value: ");
        sb.append(i4);
        sb.append("(view id: ");
        throw new IllegalStateException(p066q.a.e(sb, gVar.f5673a, ")"));
    }

    public static i g(io.flutter.embedding.engine.renderer.j jVar) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 29) {
            return i4 >= 29 ? new p015d0.D(jVar.c()) : new z(jVar.e());
        }
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducerD = jVar.d(i4 <= 34 ? 2 : 1);
        o oVar = new o(4);
        oVar.f6350l = textureRegistry$SurfaceProducerD;
        return oVar;
    }

    @Override // io.flutter.plugin.platform.k
    public final View A(int i4) {
        if (r(i4)) {
            return ((D) this.f6384t.get(Integer.valueOf(i4))).a();
        }
        g gVar = (g) this.f6385v.get(i4);
        if (gVar == null) {
            return null;
        }
        return gVar.getView();
    }

    @Override // io.flutter.plugin.platform.k
    public final void H() {
        this.f6383s.f6323a = null;
    }

    public final g b(p030g3.g gVar, boolean z4) {
        String str = gVar.f5674b;
        int i4 = gVar.f5673a;
        h hVar = (h) ((HashMap) this.f6376k.f6350l).get(str);
        if (hVar == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        ByteBuffer byteBuffer = gVar.f5679i;
        g gVarA = hVar.a(z4 ? new MutableContextWrapper(this.f6378m) : this.f6378m, i4, byteBuffer != null ? hVar.f6333a.b(byteBuffer) : null);
        View view = gVarA.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(gVar.g);
        this.f6385v.put(i4, gVarA);
        return gVarA;
    }

    public final void c() {
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.x;
            if (i4 >= sparseArray.size()) {
                return;
            }
            C0217d c0217d = (C0217d) sparseArray.valueAt(i4);
            c0217d.a();
            c0217d.f2619k.close();
            i4++;
        }
    }

    public final void d(boolean z4) {
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.x;
            if (i4 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i4);
            C0217d c0217d = (C0217d) sparseArray.valueAt(i4);
            if (this.f6371C.contains(Integer.valueOf(iKeyAt))) {
                X2.c cVar = this.n.f2651q;
                if (cVar != null) {
                    c0217d.b(cVar.f2911b);
                }
                z4 &= c0217d.c();
            } else {
                if (!this.f6369A) {
                    c0217d.a();
                }
                c0217d.setVisibility(8);
                this.n.removeView(c0217d);
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f6386w;
            if (i5 >= sparseArray2.size()) {
                return;
            }
            int iKeyAt2 = sparseArray2.keyAt(i5);
            View view = (View) sparseArray2.get(iKeyAt2);
            if (!this.f6372D.contains(Integer.valueOf(iKeyAt2)) || (!z4 && this.f6370B)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            i5++;
        }
    }

    public final float e() {
        return this.f6378m.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final void f() {
        if (!this.f6370B || this.f6369A) {
            return;
        }
        W2.n nVar = this.n;
        nVar.f2648m.pause();
        W2.h hVar = nVar.f2647l;
        if (hVar == null) {
            W2.h hVar2 = new W2.h(nVar.getContext(), nVar.getWidth(), nVar.getHeight(), 1);
            nVar.f2647l = hVar2;
            nVar.addView(hVar2);
        } else {
            hVar.e(nVar.getWidth(), nVar.getHeight());
        }
        nVar.n = nVar.f2648m;
        W2.h hVar3 = nVar.f2647l;
        nVar.f2648m = hVar3;
        X2.c cVar = nVar.f2651q;
        if (cVar != null) {
            hVar3.b(cVar.f2911b);
        }
        this.f6369A = true;
    }

    public final void h() {
        for (D d : this.f6384t.values()) {
            i iVar = d.f6319f;
            i iVar2 = d.f6319f;
            int width = iVar.getWidth();
            int height = iVar2.getHeight();
            boolean zIsFocused = d.a().isFocused();
            x xVarDetachState = d.f6315a.detachState();
            d.f6320h.setSurface(null);
            d.f6320h.release();
            d.f6320h = ((DisplayManager) d.f6316b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + d.f6318e, width, height, d.d, iVar2.getSurface(), 0, D.f6314i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(d.f6316b, d.f6320h.getDisplay(), d.f6317c, xVarDetachState, d.g, zIsFocused);
            singleViewPresentation.show();
            d.f6315a.cancel();
            d.f6315a = singleViewPresentation;
        }
    }

    public final MotionEvent i(float f3, p030g3.h hVar, boolean z4) {
        long j4 = hVar.f5692p;
        int i4 = hVar.f5683e;
        MotionEvent motionEventU = this.f6373E.u(new W2.z(j4));
        List<List> list = (List) hVar.g;
        ArrayList arrayList = new ArrayList();
        for (List list2 : list) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
            double d = f3;
            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d);
            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d);
            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d);
            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d);
            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d);
            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d);
            arrayList.add(pointerCoords);
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i4]);
        List<List> list3 = (List) hVar.f5684f;
        ArrayList arrayList2 = new ArrayList();
        for (List list4 : list3) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list4.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i4]);
        if (z4 || motionEventU == null) {
            return MotionEvent.obtain(hVar.f5681b.longValue(), hVar.f5682c.longValue(), hVar.d, hVar.f5683e, pointerPropertiesArr, pointerCoordsArr, hVar.f5685h, hVar.f5686i, hVar.f5687j, hVar.f5688k, hVar.f5689l, hVar.f5690m, hVar.n, hVar.f5691o);
        }
        if (motionEventU.getPointerCount() != i4 || motionEventU.getAction() != hVar.d) {
            return MotionEvent.obtain(motionEventU.getDownTime(), motionEventU.getEventTime(), hVar.d, hVar.f5683e, pointerPropertiesArr, pointerCoordsArr, motionEventU.getMetaState(), motionEventU.getButtonState(), motionEventU.getXPrecision(), motionEventU.getYPrecision(), motionEventU.getDeviceId(), motionEventU.getEdgeFlags(), motionEventU.getSource(), motionEventU.getFlags());
        }
        if (pointerCoordsArr.length < 1) {
            return motionEventU;
        }
        motionEventU.offsetLocation(pointerCoordsArr[0].x - motionEventU.getX(), pointerCoordsArr[0].y - motionEventU.getY());
        return motionEventU;
    }

    public final int j(double d) {
        return (int) Math.round(d * ((double) e()));
    }

    @Override // io.flutter.plugin.platform.k
    public final void n(io.flutter.view.o oVar) {
        this.f6383s.f6323a = oVar;
    }

    @Override // io.flutter.plugin.platform.k
    public final boolean r(int i4) {
        return this.f6384t.containsKey(Integer.valueOf(i4));
    }
}
