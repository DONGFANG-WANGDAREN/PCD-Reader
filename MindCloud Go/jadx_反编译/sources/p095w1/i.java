package p095w1;

import A2.j;
import K.T;
import T3.o;
import io.sentry.protocol.Request;
import java.math.BigInteger;
import p066q.a;
import p093w.k;
import p097w3.f;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i f9062p;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9065m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f f9066o = k.h(new T(4, this));

    static {
        new i(0, 0, 0, "");
        f9062p = new i(0, 1, 0, "");
        new i(1, 0, 0, "");
    }

    public i(int i4, int i5, int i6, String str) {
        this.f9063k = i4;
        this.f9064l = i5;
        this.f9065m = i6;
        this.n = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i iVar = (i) obj;
        K3.i.e(iVar, Request.JsonKeys.OTHER);
        Object value = this.f9066o.getValue();
        K3.i.d(value, "<get-bigInteger>(...)");
        Object value2 = iVar.f9066o.getValue();
        K3.i.d(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f9063k == iVar.f9063k && this.f9064l == iVar.f9064l && this.f9065m == iVar.f9065m;
    }

    public final int hashCode() {
        return ((((527 + this.f9063k) * 31) + this.f9064l) * 31) + this.f9065m;
    }

    public final String toString() {
        String str = this.n;
        String strK = !o.a0(str) ? j.k("-", str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9063k);
        sb.append('.');
        sb.append(this.f9064l);
        sb.append('.');
        return a.e(sb, this.f9065m, strK);
    }
}
