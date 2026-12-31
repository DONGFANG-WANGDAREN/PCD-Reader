package p056n3;

import k2.a;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f7606c;

    public e(boolean z4, boolean z5, Long l3) {
        this.f7604a = z4;
        this.f7605b = z5;
        this.f7606c = l3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(e.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        e eVar = (e) obj;
        return a.k(Boolean.valueOf(this.f7604a), Boolean.valueOf(eVar.f7604a)) && a.k(Boolean.valueOf(this.f7605b), Boolean.valueOf(eVar.f7605b)) && a.k(this.f7606c, eVar.f7606c);
    }

    public final int hashCode() {
        return a.l(this.f7606c) + ((a.l(Boolean.valueOf(this.f7605b)) + ((a.l(Boolean.valueOf(this.f7604a)) + (e.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GeneralOptions(allowMultiple=" + this.f7604a + ", usePhotoPicker=" + this.f7605b + ", limit=" + this.f7606c + ")";
    }
}
