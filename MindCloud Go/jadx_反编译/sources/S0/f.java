package S0;

import U.E;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class f implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f1790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f1791c;

    public f(float f3, e eVar, e eVar2) {
        this.f1789a = f3;
        this.f1790b = eVar;
        this.f1791c = eVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f1789a, fVar.f1789a) == 0 && Objects.equals(this.f1790b, fVar.f1790b) && Objects.equals(this.f1791c, fVar.f1791c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f1789a) * 31;
        e eVar = this.f1790b;
        int iHashCode2 = (iHashCode + (eVar != null ? eVar.hashCode() : 0)) * 31;
        e eVar2 = this.f1791c;
        return iHashCode2 + (eVar2 != null ? eVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.f1789a + ", field 1=" + this.f1790b + ", field 2=" + this.f1791c;
    }
}
