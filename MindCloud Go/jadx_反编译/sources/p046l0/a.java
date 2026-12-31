package p046l0;

import A2.j;
import J0.b;
import N0.h;
import P0.c;
import U.C0091p;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7276a = new a();

    public final d4.a a(C0091p c0091p) {
        String str = c0091p.n;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new b(0);
                case "application/x-icy":
                    return new M0.a();
                case "application/id3":
                    return new h(null);
                case "application/x-emsg":
                    return new b(1);
                case "application/x-scte35":
                    return new c();
            }
        }
        throw new IllegalArgumentException(j.k("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public final boolean b(C0091p c0091p) {
        String str = c0091p.n;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
