package U;

import android.net.Uri;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: U.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0098x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f2288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f2290c;
    public final p091v2.I d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2291e;

    static {
        A2.j.m(0, 1, 2, 3, 4);
        X.G.G(5);
        X.G.G(6);
        X.G.G(7);
    }

    public C0098x(Uri uri, String str, d4.a aVar, List list, p091v2.I i4, long j4) {
        this.f2288a = uri;
        this.f2289b = G.n(str);
        this.f2290c = list;
        this.d = i4;
        p091v2.F fI = p091v2.I.i();
        for (int i5 = 0; i5 < i4.size(); i5++) {
            ((C0100z) i4.get(i5)).getClass();
            fI.b(new C0100z());
        }
        fI.f();
        this.f2291e = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0098x)) {
            return false;
        }
        C0098x c0098x = (C0098x) obj;
        return this.f2288a.equals(c0098x.f2288a) && Objects.equals(this.f2289b, c0098x.f2289b) && Objects.equals(null, null) && this.f2290c.equals(c0098x.f2290c) && this.d.equals(c0098x.d) && this.f2291e == c0098x.f2291e;
    }

    public final int hashCode() {
        int iHashCode = this.f2288a.hashCode() * 31;
        String str = this.f2289b;
        return (int) ((((long) ((this.d.hashCode() + ((this.f2290c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 961)) * 31)) * 31) + this.f2291e);
    }
}
