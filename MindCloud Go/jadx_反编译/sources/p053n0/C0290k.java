package p053n0;

import U.C0091p;
import p091v2.f0;
import p091v2.r;

/* JADX INFO: renamed from: n0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0290k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0091p f7434c;
    public final f0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7435e;

    public C0290k(C0091p c0091p, int i4, int i5, f0 f0Var, String str) {
        this.f7432a = i4;
        this.f7433b = i5;
        this.f7434c = c0091p;
        this.d = f0.a(f0Var);
        this.f7435e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0290k.class == obj.getClass()) {
            C0290k c0290k = (C0290k) obj;
            if (this.f7432a == c0290k.f7432a && this.f7433b == c0290k.f7433b && this.f7434c.equals(c0290k.f7434c)) {
                f0 f0Var = c0290k.d;
                f0 f0Var2 = this.d;
                f0Var2.getClass();
                if (r.f(f0Var2, f0Var) && this.f7435e.equals(c0290k.f7435e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7435e.hashCode() + ((this.d.hashCode() + ((this.f7434c.hashCode() + ((((217 + this.f7432a) * 31) + this.f7433b) * 31)) * 31)) * 31);
    }
}
