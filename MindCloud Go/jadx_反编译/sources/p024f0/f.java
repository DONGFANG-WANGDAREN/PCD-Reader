package p024f0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5276c;

    public f(String str, String str2, String str3) {
        this.f5274a = str;
        this.f5275b = str2;
        this.f5276c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f5274a, fVar.f5274a) && Objects.equals(this.f5275b, fVar.f5275b) && Objects.equals(this.f5276c, fVar.f5276c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f5274a.hashCode() * 31;
        String str = this.f5275b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f5276c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
