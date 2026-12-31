package S;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import androidx.lifecycle.B;
import androidx.lifecycle.q;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p042k.I0;

/* JADX INFO: loaded from: classes.dex */
public class d implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, ComponentCallbacks, View.OnCreateContextMenuListener, q, p059o1.d {
    public static final Object y = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1728k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f1729l = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f1730m = new i();
    public final boolean n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public B2.b f1731o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.lifecycle.k f1732p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public s f1733q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p032h0.f f1734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f1735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C1.l f1736t;
    public final c u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1737v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1738w;
    public boolean x;

    /* JADX WARN: Type inference failed for: r1v16, types: [androidx.lifecycle.q, java.lang.Object] */
    public d() {
        Object obj;
        B b5;
        String str;
        new a(this, 1);
        this.f1732p = androidx.lifecycle.k.f3810o;
        new u();
        new AtomicInteger();
        this.f1735s = new ArrayList();
        this.f1736t = new C1.l(16, this);
        this.f1733q = new s(this);
        p032h0.f fVar = new p032h0.f();
        fVar.f5786l = this;
        I0 i1 = new I0();
        i1.f6942c = new p049m.f();
        fVar.f5787m = i1;
        this.f1734r = fVar;
        ArrayList arrayList = this.f1735s;
        C1.l lVar = this.f1736t;
        if (!arrayList.contains(lVar)) {
            if (this.f1728k >= 0) {
                d dVar = (d) lVar.f215l;
                dVar.f1734r.d();
                androidx.lifecycle.k kVar = dVar.f1733q.f3817c;
                if (kVar != androidx.lifecycle.k.f3808l && kVar != androidx.lifecycle.k.f3809m) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                I0 i4 = (I0) dVar.f1734r.f5787m;
                i4.getClass();
                Iterator it = ((p049m.f) i4.f6942c).iterator();
                do {
                    p049m.b bVar = (p049m.b) it;
                    obj = null;
                    if (!bVar.hasNext()) {
                        b5 = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) bVar.next();
                    K3.i.d(entry, "components");
                    str = (String) entry.getKey();
                    b5 = (B) entry.getValue();
                } while (!K3.i.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
                if (b5 == null) {
                    B b6 = new B((I0) dVar.f1734r.f5787m, dVar);
                    p049m.f fVar2 = (p049m.f) ((I0) dVar.f1734r.f5787m).f6942c;
                    p049m.c cVarA = fVar2.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
                    if (cVarA != null) {
                        obj = cVarA.f7320l;
                    } else {
                        p049m.c cVar = new p049m.c("androidx.lifecycle.internal.SavedStateHandlesProvider", b6);
                        fVar2.n++;
                        p049m.c cVar2 = fVar2.f7326l;
                        if (cVar2 == null) {
                            fVar2.f7325k = cVar;
                            fVar2.f7326l = cVar;
                        } else {
                            cVar2.f7321m = cVar;
                            cVar.n = cVar2;
                            fVar2.f7326l = cVar;
                        }
                    }
                    if (((B) obj) != null) {
                        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
                    }
                    dVar.f1733q.a(new p059o1.a(2, b6));
                }
                p032h0.f fVar3 = dVar.f1734r;
                if (!fVar3.f5785k) {
                    fVar3.d();
                }
                s sVarB = fVar3.f5786l.b();
                if (sVarB.f3817c.compareTo(androidx.lifecycle.k.n) >= 0) {
                    throw new IllegalStateException(("performRestore cannot be called when owner is " + sVarB.f3817c).toString());
                }
                I0 i5 = (I0) fVar3.f5787m;
                if (!i5.f6940a) {
                    throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
                }
                if (i5.f6941b) {
                    throw new IllegalStateException("SavedStateRegistry was already restored.");
                }
                i5.d = null;
                i5.f6941b = true;
            } else {
                arrayList.add(lVar);
            }
        }
        new a(this, 0);
        new b(this);
        this.u = new c(this);
        this.f1737v = -1;
        new p008b2.g(13, this);
    }

    @Override // p059o1.d
    public final I0 a() {
        return (I0) this.f1734r.f5787m;
    }

    @Override // androidx.lifecycle.q
    public final s b() {
        return this.f1733q;
    }

    public final F0.e c() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final i d() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        String str;
        if (this.f1738w) {
            return;
        }
        if (i.h(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.x) {
            return;
        }
        this.x = true;
        this.f1738w = true;
        if (this.f1737v >= 0) {
            i iVarD = d();
            int i4 = this.f1737v;
            if (i4 < 0) {
                throw new IllegalArgumentException(A2.j.i(i4, "Bad id: "));
            }
            synchronized (((ArrayList) iVarD.f1744m)) {
            }
            this.f1737v = -1;
            return;
        }
        F2.e eVar = new F2.e(d());
        k kVar = new k();
        kVar.f1748a = 3;
        kVar.f1749b = this;
        ((ArrayList) eVar.d).add(kVar);
        kVar.f1750c = 0;
        kVar.d = 0;
        kVar.f1751e = 0;
        kVar.f1752f = 0;
        i iVar = (i) eVar.f426e;
        if (eVar.f424b) {
            throw new IllegalStateException("commit already called");
        }
        if (i.h(2)) {
            Log.v("FragmentManager", "Commit: " + eVar);
            PrintWriter printWriter = new PrintWriter(new l());
            ArrayList arrayList = (ArrayList) eVar.d;
            printWriter.print("  ");
            printWriter.print("mName=");
            printWriter.print((String) null);
            printWriter.print(" mIndex=");
            printWriter.print(eVar.f425c);
            printWriter.print(" mCommitted=");
            printWriter.println(eVar.f424b);
            if (!arrayList.isEmpty()) {
                printWriter.print("  ");
                printWriter.println("Operations:");
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    k kVar2 = (k) arrayList.get(i5);
                    switch (kVar2.f1748a) {
                        case 0:
                            str = "NULL";
                            break;
                        case 1:
                            str = "ADD";
                            break;
                        case 2:
                            str = "REPLACE";
                            break;
                        case 3:
                            str = "REMOVE";
                            break;
                        case 4:
                            str = "HIDE";
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            str = "SHOW";
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            str = "DETACH";
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            str = "ATTACH";
                            break;
                        case 8:
                            str = "SET_PRIMARY_NAV";
                            break;
                        case 9:
                            str = "UNSET_PRIMARY_NAV";
                            break;
                        case 10:
                            str = "OP_SET_MAX_LIFECYCLE";
                            break;
                        default:
                            str = "cmd=" + kVar2.f1748a;
                            break;
                    }
                    printWriter.print("  ");
                    printWriter.print("  Op #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.print(str);
                    printWriter.print(" ");
                    printWriter.println(kVar2.f1749b);
                    if (kVar2.f1750c != 0 || kVar2.d != 0) {
                        printWriter.print("  ");
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(kVar2.f1750c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(kVar2.d));
                    }
                    if (kVar2.f1751e != 0 || kVar2.f1752f != 0) {
                        printWriter.print("  ");
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(kVar2.f1751e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(kVar2.f1752f));
                    }
                }
            }
            printWriter.close();
        }
        eVar.f424b = true;
        eVar.f425c = -1;
        synchronized (((ArrayList) iVar.f1744m)) {
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f1729l);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
