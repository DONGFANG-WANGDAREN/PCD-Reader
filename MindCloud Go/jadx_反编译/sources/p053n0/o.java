package p053n0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Map;
import k2.a;
import p011c0.k;
import p030g3.n;
import p091v2.B;
import p091v2.C0379t;
import p091v2.C0381v;
import p091v2.F;
import p091v2.I;
import p091v2.J;
import p091v2.a0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f7456a;

    static {
        new o(new n(16));
    }

    public o(n nVar) {
        J j4;
        C0381v c0381v = (C0381v) ((u1.n) nVar.f5707l).f8656a;
        if (c0381v == null) {
            j4 = B.f8900o;
        } else {
            Collection collectionEntrySet = c0381v.entrySet();
            if (((AbstractCollection) collectionEntrySet).isEmpty()) {
                j4 = B.f8900o;
            } else {
                C0379t<Map.Entry> c0379t = (C0379t) collectionEntrySet;
                k kVar = new k(c0379t.f9000l.size());
                int i4 = 0;
                for (Map.Entry entry : c0379t) {
                    Object key = entry.getKey();
                    a0 a0VarF = ((F) entry.getValue()).f();
                    kVar.g(key, a0VarF);
                    i4 += a0VarF.n;
                }
                j4 = new J(kVar.b(true), i4);
            }
        }
        this.f7456a = j4;
    }

    public static String a(String str) {
        if (a.p(str, "Accept")) {
            return "Accept";
        }
        if (a.p(str, "Allow")) {
            return "Allow";
        }
        if (a.p(str, "Authorization")) {
            return "Authorization";
        }
        if (a.p(str, "Bandwidth")) {
            return "Bandwidth";
        }
        if (a.p(str, "Blocksize")) {
            return "Blocksize";
        }
        if (a.p(str, "Cache-Control")) {
            return "Cache-Control";
        }
        if (a.p(str, "Connection")) {
            return "Connection";
        }
        if (a.p(str, "Content-Base")) {
            return "Content-Base";
        }
        if (a.p(str, "Content-Encoding")) {
            return "Content-Encoding";
        }
        if (a.p(str, "Content-Language")) {
            return "Content-Language";
        }
        if (a.p(str, "Content-Length")) {
            return "Content-Length";
        }
        if (a.p(str, "Content-Location")) {
            return "Content-Location";
        }
        if (a.p(str, "Content-Type")) {
            return "Content-Type";
        }
        if (a.p(str, "CSeq")) {
            return "CSeq";
        }
        if (a.p(str, "Date")) {
            return "Date";
        }
        if (a.p(str, "Expires")) {
            return "Expires";
        }
        if (a.p(str, "Location")) {
            return "Location";
        }
        if (a.p(str, "Proxy-Authenticate")) {
            return "Proxy-Authenticate";
        }
        if (a.p(str, "Proxy-Require")) {
            return "Proxy-Require";
        }
        if (a.p(str, "Public")) {
            return "Public";
        }
        if (a.p(str, "Range")) {
            return "Range";
        }
        if (a.p(str, "RTP-Info")) {
            return "RTP-Info";
        }
        if (a.p(str, "RTCP-Interval")) {
            return "RTCP-Interval";
        }
        if (a.p(str, "Scale")) {
            return "Scale";
        }
        if (a.p(str, "Session")) {
            return "Session";
        }
        if (a.p(str, "Speed")) {
            return "Speed";
        }
        if (a.p(str, "Supported")) {
            return "Supported";
        }
        if (a.p(str, "Timestamp")) {
            return "Timestamp";
        }
        if (a.p(str, "Transport")) {
            return "Transport";
        }
        if (a.p(str, "User-Agent")) {
            return "User-Agent";
        }
        if (a.p(str, "Via")) {
            return "Via";
        }
        return a.p(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    public final String b(String str) {
        I iG = this.f7456a.g(a(str));
        if (iG.isEmpty()) {
            return null;
        }
        return (String) r.j(iG);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return this.f7456a.equals(((o) obj).f7456a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7456a.hashCode();
    }
}
