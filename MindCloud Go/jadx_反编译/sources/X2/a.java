package X2;

import android.util.SparseArray;
import io.flutter.plugin.platform.r;
import io.flutter.plugin.platform.s;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f2908a;

    public a(c cVar) {
        this.f2908a = cVar;
    }

    @Override // X2.b
    public final void b() {
        c cVar = this.f2908a;
        Iterator it = cVar.f2927v.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
        s sVar = cVar.f2925s;
        SparseArray sparseArray = sVar.f6385v;
        while (sparseArray.size() > 0) {
            sVar.f6375G.T(sparseArray.keyAt(0));
        }
        r rVar = cVar.f2926t;
        SparseArray sparseArray2 = rVar.f6363s;
        while (sparseArray2.size() > 0) {
            rVar.f6355A.T(sparseArray2.keyAt(0));
        }
        cVar.f2918k.f5697b = null;
    }

    @Override // X2.b
    public final void a() {
    }
}
