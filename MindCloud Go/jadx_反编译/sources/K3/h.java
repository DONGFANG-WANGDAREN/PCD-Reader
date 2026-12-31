package K3;

import kotlin.Function;

/* JADX INFO: loaded from: classes.dex */
public class h extends c implements g, R3.a, Function {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f892q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f893r;

    public h(int i4, Class cls, String str, String str2, int i5) {
        this(i4, b.f884k, cls, str, str2, i5, 0);
    }

    @Override // K3.c
    public final R3.a b() {
        s.f901a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return this.n.equals(hVar.n) && this.f888o.equals(hVar.f888o) && this.f893r == hVar.f893r && this.f892q == hVar.f892q && i.a(this.f886l, hVar.f886l) && c().equals(hVar.c());
        }
        if (!(obj instanceof h)) {
            return false;
        }
        R3.a aVar = this.f885k;
        if (aVar == null) {
            b();
            this.f885k = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    @Override // K3.g
    public final int getArity() {
        return this.f892q;
    }

    public final int hashCode() {
        c();
        return this.f888o.hashCode() + ((this.n.hashCode() + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        R3.a aVar = this.f885k;
        if (aVar == null) {
            b();
            this.f885k = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.n;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : p066q.a.d("function ", str, " (Kotlin reflection is not available)");
    }

    public h(int i4, Object obj, Class cls, String str, String str2, int i5, int i6) {
        super(obj, cls, str, str2, (i5 & 1) == 1);
        this.f892q = i4;
        this.f893r = 0;
    }
}
