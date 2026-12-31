package p060o2;

import L1.g;
import T2.d;
import android.text.TextUtils;
import p013c2.f;
import p021e2.s;
import p029g2.b;
import p084t2.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f7754i = new d("LocationServices.API", new b(1), new g());

    public i d(L1.d dVar) {
        String simpleName = L1.d.class.getSimpleName();
        s.e(dVar, "Listener must not be null");
        if (TextUtils.isEmpty(simpleName)) {
            throw new IllegalArgumentException("Listener type must not be empty");
        }
        i iVarB = b(new p017d2.g(dVar, simpleName), 2418);
        iVarB.getClass();
        i iVar = new i();
        iVarB.f8532b.f(new p084t2.f(iVar));
        iVarB.f();
        return iVar;
    }
}
