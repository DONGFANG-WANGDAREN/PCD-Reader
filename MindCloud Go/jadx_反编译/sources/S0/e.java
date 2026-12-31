package S0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1788c;

    public e(float f3, int i4, int i5) {
        this.f1786a = i4;
        this.f1787b = i5;
        this.f1788c = f3;
    }

    public static e a(int i4) {
        int i5 = (i4 >> 13) & 7;
        if (i5 == 0) {
            return null;
        }
        return new e(((i4 & 511) * ((i4 & 512) != 0 ? -1 : 1)) / 10.0f, i5, (i4 >> 10) & 7);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1786a == eVar.f1786a && this.f1787b == eVar.f1787b && Float.compare(this.f1788c, eVar.f1788c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1788c) + (((this.f1786a * 31) + this.f1787b) * 31);
    }

    public final String toString() {
        return "GainField{name=" + this.f1786a + ", originator=" + this.f1787b + ", gain=" + this.f1788c + '}';
    }
}
