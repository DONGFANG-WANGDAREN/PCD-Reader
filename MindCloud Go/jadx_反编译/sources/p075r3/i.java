package p075r3;

import F0.e;
import T2.d;
import U.A;
import U.C0093s;
import U.C0095u;
import U.C0096v;
import U.C0097w;
import U.C0098x;
import U.C0099y;
import U.D;
import U.b0;
import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p017d2.o;
import p072r0.C0329p;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8335c;
    public final HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8336e;

    public i(String str, int i4, HashMap map, String str2) {
        super(str);
        this.f8335c = i4;
        this.d = map;
        this.f8336e = str2;
    }

    @Override // F0.e
    public final A e() {
        String str;
        C0093s c0093s = new C0093s();
        new b0();
        List list = Collections.EMPTY_LIST;
        a0 a0Var = a0.f8942o;
        C0096v c0096v = new C0096v();
        C0099y c0099y = C0099y.f2292a;
        Uri uri = Uri.parse((String) this.f381b);
        int iA = M.i.a(this.f8335c);
        if (iA == 1) {
            str = "application/vnd.ms-sstr+xml";
        } else if (iA != 2) {
            str = iA != 3 ? null : "application/x-mpegURL";
        } else {
            str = "application/dash+xml";
        }
        return new A("", new C0095u(c0093s), uri != null ? new C0098x(uri, str != null ? str : null, null, list, a0Var, -9223372036854775807L) : null, new C0097w(c0096v), D.f2052B, c0099y);
    }

    @Override // F0.e
    public final p072r0.A f(Context context) {
        U0.e eVar = new U0.e(1);
        HashMap map = this.d;
        eVar.f2311o = this.f8336e;
        eVar.f2310m = true;
        if (!map.isEmpty()) {
            d dVar = (d) eVar.n;
            synchronized (dVar) {
                dVar.f2006m = null;
                ((HashMap) dVar.f2005l).clear();
                ((HashMap) dVar.f2005l).putAll(map);
            }
        }
        d dVar2 = new d(context, eVar);
        C0329p c0329p = new C0329p(context);
        c0329p.f8275b = dVar2;
        o oVar = c0329p.f8274a;
        if (dVar2 != ((d) oVar.f4983e)) {
            oVar.f4983e = dVar2;
            ((HashMap) oVar.f4982c).clear();
            ((HashMap) oVar.d).clear();
        }
        return c0329p;
    }
}
