package p075r3;

import F0.e;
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
import java.util.List;
import javax.net.SocketFactory;
import k2.a;
import p053n0.I;
import p053n0.K;
import p053n0.v;
import p072r0.AbstractC0314a;
import p072r0.C0329p;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8341c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(String str, int i4) {
        super(str);
        this.f8341c = i4;
    }

    @Override // F0.e
    public final A e() {
        switch (this.f8341c) {
            case 0:
                C0093s c0093s = new C0093s();
                new b0();
                List list = Collections.EMPTY_LIST;
                a0 a0Var = a0.f8942o;
                C0096v c0096v = new C0096v();
                C0099y c0099y = C0099y.f2292a;
                Uri uri = Uri.parse((String) this.f381b);
                return new A("", new C0095u(c0093s), uri != null ? new C0098x(uri, null, null, list, a0Var, -9223372036854775807L) : null, new C0097w(c0096v), D.f2052B, c0099y);
            default:
                C0093s c0093s2 = new C0093s();
                new b0();
                List list2 = Collections.EMPTY_LIST;
                a0 a0Var2 = a0.f8942o;
                C0096v c0096v2 = new C0096v();
                C0099y c0099y2 = C0099y.f2292a;
                Uri uri2 = Uri.parse((String) this.f381b);
                return new A("", new C0095u(c0093s2), uri2 != null ? new C0098x(uri2, null, null, list2, a0Var2, -9223372036854775807L) : null, new C0097w(c0096v2), D.f2052B, c0099y2);
        }
    }

    @Override // F0.e
    public final p072r0.A f(Context context) {
        switch (this.f8341c) {
            case 0:
                return new C0329p(context);
            default:
                return new p072r0.A() { // from class: androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final SocketFactory f3842a = SocketFactory.getDefault();

                    @Override // p072r0.A
                    public final AbstractC0314a d(A a4) {
                        a4.f2026b.getClass();
                        C0098x c0098x = a4.f2026b;
                        c0098x.getClass();
                        String scheme = c0098x.f2288a.getScheme();
                        return new v(a4, (scheme == null || !a.p("rtspt", scheme)) ? new K() : new I(), this.f3842a);
                    }
                };
        }
    }
}
