package V;

import android.content.Context;
import java.util.HashMap;
import p006b0.C0173h;
import p072r0.C0329p;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p087u2.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f2420l;

    public /* synthetic */ d(Context context, int i4) {
        this.f2419k = i4;
        this.f2420l = context;
    }

    @Override // p087u2.m
    public final Object get() {
        v0.g gVar;
        switch (this.f2419k) {
            case 0:
                return i.j(this.f2420l);
            case 1:
                return new C0173h(this.f2420l);
            case 2:
                return new C0329p(new T2.d(this.f2420l, 22), new p104z0.m());
            case 3:
                return new p086u0.p(this.f2420l);
            default:
                Context context = this.f2420l;
                a0 a0Var = v0.g.f8847p;
                synchronized (v0.g.class) {
                    try {
                        if (v0.g.f8852v == null) {
                            Context applicationContext = context == null ? null : context.getApplicationContext();
                            HashMap map = new HashMap(8);
                            map.put(0, 1000000L);
                            map.put(2, -9223372036854775807L);
                            map.put(3, -9223372036854775807L);
                            map.put(4, -9223372036854775807L);
                            map.put(5, -9223372036854775807L);
                            map.put(10, -9223372036854775807L);
                            map.put(9, -9223372036854775807L);
                            map.put(7, -9223372036854775807L);
                            v0.g.f8852v = new v0.g(applicationContext, map);
                        }
                        gVar = v0.g.f8852v;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return gVar;
        }
    }
}
