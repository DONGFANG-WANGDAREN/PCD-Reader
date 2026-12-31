package p056n3;

import k2.a;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f7641a;

    public s(r rVar) {
        this.f7641a = rVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(s.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.k(this.f7641a, ((s) obj).f7641a);
    }

    public final int hashCode() {
        return a.l(this.f7641a) + (s.class.hashCode() * 31);
    }

    public final String toString() {
        return "MediaSelectionOptions(imageSelectionOptions=" + this.f7641a + ")";
    }
}
