package p035i0;

import D.b;
import X.G;
import android.net.Uri;
import android.os.SystemClock;
import h1.e;
import java.util.HashMap;
import java.util.List;
import p053n0.K;
import v0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a implements t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f6024k;

    public a(c cVar) {
        this.f6024k = cVar;
    }

    @Override // p035i0.t
    public final void a() {
        this.f6024k.f6038o.remove(this);
    }

    @Override // p035i0.t
    public final boolean d(Uri uri, b bVar, boolean z4) {
        b bVar2;
        c cVar = this.f6024k;
        HashMap map = cVar.n;
        if (cVar.f6044v == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            o oVar = cVar.f6043t;
            String str = G.f2730a;
            List list = oVar.f6128e;
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                b bVar3 = (b) map.get(((n) list.get(i5)).f6122a);
                if (bVar3 != null && jElapsedRealtime < bVar3.f6031r) {
                    i4++;
                }
            }
            h hVar = new h(1, 0, cVar.f6043t.f6128e.size(), i4);
            cVar.f6037m.getClass();
            e eVarI = K.i(hVar, bVar);
            if (eVarI != null && eVarI.f5957a == 2 && (bVar2 = (b) map.get(uri)) != null) {
                return b.a(bVar2, eVarI.f5958b);
            }
        }
        return false;
    }
}
