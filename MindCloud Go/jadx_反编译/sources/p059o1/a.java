package p059o1;

import K3.i;
import android.os.Bundle;
import androidx.lifecycle.B;
import androidx.lifecycle.g;
import androidx.lifecycle.j;
import androidx.lifecycle.o;
import androidx.lifecycle.q;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7751k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f7752l;

    public /* synthetic */ a(int i4, Object obj) {
        this.f7751k = i4;
        this.f7752l = obj;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, o1.d] */
    @Override // androidx.lifecycle.o
    public final void a(q qVar, j jVar) {
        switch (this.f7751k) {
            case 0:
                if (jVar != j.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                qVar.b().b(this);
                Bundle bundleA = this.f7752l.a().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                Iterator<String> it = stringArrayList.iterator();
                if (it.hasNext()) {
                    String next = it.next();
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(next, false, a.class.getClassLoader()).asSubclass(c.class);
                        i.d(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                i.d(declaredConstructor.newInstance(null), "{\n                constr…wInstance()\n            }");
                                throw new ClassCastException();
                            } catch (Exception e5) {
                                throw new RuntimeException(A2.j.k("Failed to instantiate ", next), e5);
                            }
                        } catch (NoSuchMethodException e6) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e6);
                        }
                    } catch (ClassNotFoundException e7) {
                        throw new RuntimeException(p066q.a.d("Class ", next, " wasn't found"), e7);
                    }
                }
                return;
            case 1:
                new HashMap();
                g[] gVarArr = (g[]) this.f7752l;
                if (gVarArr.length > 0) {
                    g gVar = gVarArr[0];
                    throw null;
                }
                if (gVarArr.length <= 0) {
                    return;
                }
                g gVar2 = gVarArr[0];
                throw null;
            default:
                if (jVar != j.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + jVar).toString());
                }
                qVar.b().b(this);
                B b5 = (B) this.f7752l;
                if (b5.f3784b) {
                    return;
                }
                Bundle bundleA2 = b5.f3783a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundle = new Bundle();
                Bundle bundle2 = b5.f3785c;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                if (bundleA2 != null) {
                    bundle.putAll(bundleA2);
                }
                b5.f3785c = bundle;
                b5.f3784b = true;
                return;
        }
    }
}
