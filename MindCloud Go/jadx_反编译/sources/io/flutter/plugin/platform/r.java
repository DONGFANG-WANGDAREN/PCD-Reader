package io.flutter.plugin.platform;

import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class r implements k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o f6356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public W2.a f6357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public W2.d f6358m;
    public W2.n n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public io.flutter.plugin.editing.k f6360p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p017d2.j f6361q;
    public final T2.d u;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FlutterJNI f6359o = null;
    public Surface x = null;
    public SurfaceControl y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final HashSet f6367z = new HashSet();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final o f6355A = new o(3, this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0214a f6362r = new C0214a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseArray f6363s = new SparseArray();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SparseArray f6364t = new SparseArray();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f6365v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f6366w = new ArrayList();

    public r() {
        if (T2.d.n == null) {
            T2.d.n = new T2.d(16);
        }
        this.u = T2.d.n;
    }

    @Override // io.flutter.plugin.platform.k
    public final View A(int i4) {
        g gVar = (g) this.f6363s.get(i4);
        if (gVar == null) {
            return null;
        }
        return gVar.getView();
    }

    @Override // io.flutter.plugin.platform.k
    public final void H() {
        this.f6362r.f6323a = null;
    }

    public final boolean a(int i4) {
        g gVar = (g) this.f6363s.get(i4);
        if (gVar == null) {
            return false;
        }
        SparseArray sparseArray = this.f6364t;
        if (sparseArray.get(i4) != null) {
            return true;
        }
        View view = gVar.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        W2.d dVar = this.f6358m;
        p014c3.b bVar = new p014c3.b(dVar, dVar.getResources().getDisplayMetrics().density, this.f6357l);
        bVar.setOnDescendantFocusChangeListener(new l(this, i4, 1));
        sparseArray.put(i4, bVar);
        view.setImportantForAccessibility(4);
        bVar.addView(view);
        this.n.addView(bVar);
        return true;
    }

    @Override // io.flutter.plugin.platform.k
    public final void n(io.flutter.view.o oVar) {
        this.f6362r.f6323a = oVar;
    }

    @Override // io.flutter.plugin.platform.k
    public final boolean r(int i4) {
        return false;
    }
}
