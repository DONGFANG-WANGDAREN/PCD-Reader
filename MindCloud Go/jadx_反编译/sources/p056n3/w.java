package p056n3;

import k2.a;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f7650a;

    public w(Long l3) {
        this.f7650a = l3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(w.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.k(this.f7650a, ((w) obj).f7650a);
    }

    public final int hashCode() {
        return a.l(this.f7650a) + (w.class.hashCode() * 31);
    }

    public final String toString() {
        return "VideoSelectionOptions(maxDurationSeconds=" + this.f7650a + ")";
    }
}
