package p075r3;

import d4.a;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8315a;

    public d(String str) {
        this.f8315a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(p092v3.d.h(this.f8315a), p092v3.d.h(((d) obj).f8315a));
    }

    public final int hashCode() {
        return p092v3.d.h(this.f8315a).hashCode();
    }

    public final String toString() {
        return p066q.a.d("AudioTrackChangedEvent(selectedTrackId=", this.f8315a, ")");
    }
}
